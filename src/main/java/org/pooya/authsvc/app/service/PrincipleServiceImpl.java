package org.pooya.authsvc.app.service;

import org.pooya.authsvc.service.api.PrincipleService;
import org.pooya.common.configs.exceptions.UnAuthorizeException;
import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.common.configs.model.ProviderDTO;
import org.pooya.common.model.model.dto.RoleDTO;
import org.pooya.common.model.model.dto.UserDTO;
import org.pooya.common.service.api.ProfileRoleService;
import org.pooya.common.service.api.ProviderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;

@Service
public class PrincipleServiceImpl implements PrincipleService {
    private static final Logger log = LoggerFactory.getLogger(PrincipleServiceImpl.class);
    private final ProfileRoleService profileRoleService;
    private final ProviderService providerService;

    public ClientPrinciple getClientPrinciple(UserDTO userDTO) {
        List<String> roleNames = Arrays.asList("ROLE_ONE");
        ProviderDTO providerDTO = this.getProvider(userDTO.getProvider());
        return new ClientPrinciple(roleNames, userDTO.getUsername(), userDTO.getId(), providerDTO, providerDTO.getCode(), (String)null, userDTO.getIsPlain(), userDTO.getChannelType());
    }

    private ProviderDTO getProvider(Long provider) {
        ProviderDTO providerDTO = this.providerService.findById(provider);
        if (Objects.isNull(providerDTO)) {
            throw new UnAuthorizeException("provider not found.");
        } else if (!providerDTO.getIsActive()) {
            throw new UnAuthorizeException("provider is not active.");
        } else if (providerDTO.getActiveFrom().before(new Date()) && providerDTO.getActiveTO().after(new Date())) {
            return providerDTO;
        } else {
            throw new UnAuthorizeException("provider activity time is expired.");
        }
    }

    private List<RoleDTO> getRolesNames(Long profileId) {
        return this.profileRoleService.findByProfileAndIsActive(profileId, true);
    }

    public PrincipleServiceImpl(final ProfileRoleService profileRoleService, final ProviderService providerService) {
        this.profileRoleService = profileRoleService;
        this.providerService = providerService;
    }
}
