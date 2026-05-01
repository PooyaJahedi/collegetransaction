package org.pooya.authsvc.app.service;

import org.modelmapper.ModelMapper;
import org.pooya.authsvc.model.dto.RequestLoginDTO;
import org.pooya.authsvc.repository.UserRepository;
import org.pooya.authsvc.service.api.UserService;
import org.pooya.common.configs.exceptions.InvalidUsernameOrPasswordException;
import org.pooya.common.configs.exceptions.UnAuthorizeException;
import org.pooya.common.model.model.dto.UserDTO;
import org.pooya.common.model.model.entity.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Objects;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    @Value("${config.user.maxFailLogin:#{3}}")
    private Integer maxFailLogin;

    public UserDTO register(UserDTO userDTO) {
        User foundedUser = (User)this.userRepository.findByUsername(userDTO.getUsername()).orElse((Object)null);
        if (Objects.nonNull(foundedUser)) {
            throw new RuntimeException("user already exists");
        } else {
            User user = (User)this.modelMapper.map(userDTO, User.class);
            user.setIsActive(true);
            user.setId((Long)null);
            user.setCreatedDate(new Date());
            return (UserDTO)this.modelMapper.map(this.userRepository.save(user), UserDTO.class);
        }
    }

    public UserDTO findByUsernameAndPassword(RequestLoginDTO requestLoginDTO) {
        User user = (User)this.userRepository.findByUsername(requestLoginDTO.getUsername()).orElseThrow(() -> new InvalidUsernameOrPasswordException("Username or password is incorrect."));
        if (!user.getIsActive()) {
            throw new UnAuthorizeException("user is not active");
        } else if (user.getExpireDate().before(new Date())) {
            throw new UnAuthorizeException("user activity time is expired");
        } else {
            if (!user.getPassword().equals(requestLoginDTO.getPassword())) {
                this.checkFailLogin(user);
            }

            user.setFailLoginCount(0);
            return (UserDTO)this.modelMapper.map(user, UserDTO.class);
        }
    }

    public UserDTO findByUsername(String username) {
        User user = (User)this.userRepository.findByUsername(username).orElse((Object)null);
        return Objects.nonNull(user) ? (UserDTO)this.modelMapper.map(user, UserDTO.class) : null;
    }

    private void checkFailLogin(User user) {
        user.setFailLoginCount(user.getFailLoginCount() + 1);
        if (user.getFailLoginCount() >= this.maxFailLogin) {
            user.setIsActive(false);
        }

        this.userRepository.save(user);
        throw new InvalidUsernameOrPasswordException("Username or password is incorrect.");
    }

    public UserServiceImpl(final UserRepository userRepository, final ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }
}

