package org.pooya.transactionsvc.app.service;

import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.common.configs.model.ProviderDTO;
import org.pooya.common.service.api.ProviderService;
import org.pooya.couponsvc.model.dto.AddTerminalsDTO;
import org.pooya.couponsvc.model.dto.MerchantDTO;
import org.pooya.couponsvc.model.entity.Merchant;
import org.pooya.couponsvc.repository.MerchantRepository;
import org.pooya.couponsvc.service.api.MerchantService;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class MerchantServiceImpl implements MerchantService {
    private final MerchantRepository merchantRepository;
    private final ModelMapper modelMapper;
    private final ProviderService providerService;

    public MerchantDTO findById(Long merchantId) {
        Merchant merchant = (Merchant)this.merchantRepository.findById(merchantId).orElse((Object)null);
        return Objects.isNull(merchant) ? null : (MerchantDTO)this.modelMapper.map(merchant, MerchantDTO.class);
    }

    public MerchantDTO findByProviderAndTerminalCode(Long provider, String terminalNumber) {
        Merchant merchant = (Merchant)this.merchantRepository.findByProviderIdAndTerminalCode(provider, terminalNumber).orElse((Object)null);
        return merchant == null ? null : (MerchantDTO)this.modelMapper.map(merchant, MerchantDTO.class);
    }

    @Transactional
    public MerchantDTO create(AddTerminalsDTO dto, ClientPrinciple clientPrinciple) {
        String targetIin = !clientPrinciple.getChannelType().equals(10L) ? clientPrinciple.getIin() : dto.getIin();
        ProviderDTO providerDTO = this.providerService.findByIin(targetIin);
        Merchant merchants = new Merchant();
        merchants.setName(dto.getMerchantName());
        merchants.setIsActive(true);
        merchants.setAddress(dto.getAddress());
        merchants.setCode(dto.getMerchantNumber());
        merchants.setBusinessCode(dto.getBusinessCode());
        merchants.setBusinessTitle(dto.getBusinessTitle());
        merchants.setPhone(dto.getPhoneNumber());
        merchants.setNationalcode(dto.getNationalCode());
        if (dto.getMerchantNationalCode() != null && dto.getMerchantNationalCode().length() == 11) {
            merchants.setNationalcode(dto.getMerchantNationalCode());
        }

        merchants.setPostalcode(dto.getPostalCode());
        merchants.setProvider(providerDTO.getId());
        merchants.setStoreName(dto.getStoreName());
        if (dto.getCitycode() != null) {
            merchants.setLocation(Long.valueOf(dto.getCitycode()));
        }

        if (dto.getTaxCode() != null) {
            merchants.setTaxCode(dto.getTaxCode());
        }

        return (MerchantDTO)this.modelMapper.map(this.merchantRepository.save(merchants), MerchantDTO.class);
    }

    public MerchantServiceImpl(final MerchantRepository merchantRepository, final ModelMapper modelMapper, final ProviderService providerService) {
        this.merchantRepository = merchantRepository;
        this.modelMapper = modelMapper;
        this.providerService = providerService;
    }
}
