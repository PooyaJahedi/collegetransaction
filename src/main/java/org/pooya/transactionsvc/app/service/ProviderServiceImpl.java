package org.pooya.transactionsvc.app.service;

import java.util.Objects;
import org.incn.common.configs.exceptions.ConflictIINException;
import org.incn.common.configs.model.ProviderDTO;
import org.incn.common.dao.repository.auth.ProviderRepository;
import org.incn.common.model.model.entity.Provider;
import org.incn.common.service.api.ProviderService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class ProviderServiceImpl implements ProviderService {
    private final ProviderRepository providerRepository;
    private final ModelMapper modelMapper;

    public ProviderDTO findById(Long id) {
        Provider provider = (Provider)this.providerRepository.findById(id).orElse((Object)null);
        return Objects.isNull(provider) ? null : (ProviderDTO)this.modelMapper.map(provider, ProviderDTO.class);
    }

    public ProviderDTO findByIin(String iin) {
        Provider provider = (Provider)this.providerRepository.findByCode(iin).orElseThrow(ConflictIINException::new);
        return (ProviderDTO)this.modelMapper.map(provider, ProviderDTO.class);
    }

    public ProviderServiceImpl(final ProviderRepository providerRepository, final ModelMapper modelMapper) {
        this.providerRepository = providerRepository;
        this.modelMapper = modelMapper;
    }
}

