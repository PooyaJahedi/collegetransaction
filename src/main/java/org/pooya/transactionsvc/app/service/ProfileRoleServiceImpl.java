package org.pooya.transactionsvc.app.service;

import java.util.ArrayList;
import java.util.List;
import org.incn.common.dao.repository.auth.ProfileRoleRepository;
import org.incn.common.model.model.dto.RoleDTO;
import org.incn.common.model.model.entity.Role;
import org.incn.common.service.api.ProfileRoleService;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ProfileRoleServiceImpl implements ProfileRoleService {
    private static final Logger log = LoggerFactory.getLogger(ProfileRoleServiceImpl.class);
    private final ProfileRoleRepository profileRoleRepository;
    private final ModelMapper modelMapper;

    public List<RoleDTO> findByProfileAndIsActive(long profile, Boolean isActive) {
        List<Role> roles = this.profileRoleRepository.findByProfileAndIsActive(profile, isActive);
        return (List<RoleDTO>)(roles.isEmpty() ? new ArrayList() : roles.stream().map((role) -> (RoleDTO)this.modelMapper.map(role, RoleDTO.class)).toList());
    }

    public ProfileRoleServiceImpl(final ProfileRoleRepository profileRoleRepository, final ModelMapper modelMapper) {
        this.profileRoleRepository = profileRoleRepository;
        this.modelMapper = modelMapper;
    }
}
