package org.pooya.transactionsvc.app.service;

import org.modelmapper.ModelMapper;
import org.pooya.couponsvc.model.dto.FamilyMemberDTO;
import org.pooya.couponsvc.model.entity.FamilyMember;
import org.pooya.couponsvc.repository.FamilyMemberRepository;
import org.pooya.couponsvc.service.api.FamilyMemberService;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class FamilyMemberServiceImpl implements FamilyMemberService {
    private final FamilyMemberRepository familyMemberRepository;
    private final ModelMapper modelMapper;

    public FamilyMemberDTO findByNationalCode(String nationalCode) {
        FamilyMember familyMember = (FamilyMember)this.familyMemberRepository.findByNationalCode(nationalCode).orElse((Object)null);
        return Objects.isNull(familyMember) ? null : (FamilyMemberDTO)this.modelMapper.map(familyMember, FamilyMemberDTO.class);
    }

    public FamilyMemberServiceImpl(final FamilyMemberRepository familyMemberRepository, final ModelMapper modelMapper) {
        this.familyMemberRepository = familyMemberRepository;
        this.modelMapper = modelMapper;
    }
}
