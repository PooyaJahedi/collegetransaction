package org.pooya.transactionsvc.app.service;

import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.pooya.common.configs.exceptions.ConflictIINException;
import org.pooya.common.configs.exceptions.DuplicateTerminalException;
import org.pooya.common.configs.exceptions.InvalidTerminalNumberLenException;
import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.couponsvc.model.dto.AddTerminalsDTO;
import org.pooya.couponsvc.model.dto.MerchantDTO;
import org.pooya.couponsvc.model.dto.TerminalDTO;
import org.pooya.couponsvc.model.entity.Terminal;
import org.pooya.couponsvc.repository.TerminalRepository;
import org.pooya.couponsvc.service.api.MerchantService;
import org.pooya.couponsvc.service.api.TerminalService;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class TerminalServiceImpl implements TerminalService {
    private final TerminalRepository terminalRepository;
    private final ModelMapper modelMapper;
    private final MerchantService merchantService;

    public TerminalDTO findByCodeAndIin(String code, String iin) {
        Terminal terminal = (Terminal)this.terminalRepository.findByCodeAndIin(code, iin).orElse((Object)null);
        return Objects.isNull(terminal) ? null : (TerminalDTO)this.modelMapper.map(terminal, TerminalDTO.class);
    }

    @Transactional
    public String save(AddTerminalsDTO dto, ClientPrinciple clientPrinciple) {
        if (dto.getTerminalNumber().length() != 8) {
            throw new InvalidTerminalNumberLenException("invalid len of terminal number.");
        } else if (!clientPrinciple.getChannelType().equals(10L) && !clientPrinciple.getIin().equalsIgnoreCase(dto.getIin())) {
            throw new ConflictIINException();
        } else {
            Boolean hasTerminal = this.terminalRepository.existsByCodeAndIin(dto.getTerminalNumber(), dto.getIin());
            if (hasTerminal) {
                throw new DuplicateTerminalException();
            } else {
                MerchantDTO merchant = this.merchantService.create(dto, clientPrinciple);
                dto.setMerchant(merchant.getId());
                Terminal terminals = new Terminal();
                terminals.setCode(dto.getTerminalNumber());
                terminals.setIban(dto.getShebaCode());
                terminals.setMerchant(dto.getMerchantNumber());
                terminals.setIsActive(dto.getActive());
                terminals.setIsValid(false);
                terminals.setTerminalType(dto.getTerminalType() == null ? 14L : dto.getTerminalType());
                terminals.setIin(dto.getIin());
                terminals.setLatitude(dto.getLatitude());
                terminals.setLongitude(dto.getLongitude());
                terminals.setMerchantId(merchant.getId());
                terminals.setSupportMobileNumber(dto.getMobileNumber());
                this.terminalRepository.save(terminals);
                return "فروشنده محترم ثبت نام شما در طرح کالابرگ الکترونیک انجام شد.   \nپس از بررسی اطلاعات نتیجه ثبت نام پیامک خواهد شد\u200c.  \n https://sfara.ir";
            }
        }
    }

    public TerminalServiceImpl(final TerminalRepository terminalRepository, final ModelMapper modelMapper, final MerchantService merchantService) {
        this.terminalRepository = terminalRepository;
        this.modelMapper = modelMapper;
        this.merchantService = merchantService;
    }
}
