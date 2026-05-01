package org.pooya.transactionsvc.api.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import io.swagger.v3.oas.annotations.Parameter;
import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.common.model.model.dto.RestResponseDTO;
import org.pooya.couponsvc.model.dto.*;
import org.pooya.couponsvc.service.api.MainTransactionService;
import org.pooya.couponsvc.util.converter.ModelConverter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"inquiry/"})
public class InquiryController {
    private final MainTransactionService mainTransactionService;

    @PostMapping({"itemorder"})
    @PreAuthorize("hasAnyAuthority('ROLE_ROLE_ONE')")
    public ResponseEntity<?> itemOrder(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody InquiryRequestDTO dto) throws JsonProcessingException {
        return ResponseEntity.ok(RestResponseDTO.generate(false, HttpStatus.OK.value(), this.mainTransactionService.inquiry(clientPrinciple, dto, false)));
    }

    @PostMapping({"purchaseinquiry"})
    @PreAuthorize("hasAnyAuthority('ROLE_ROLE_ONE')")
    public ResponseEntity<?> purchase(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody PurchaseRequestDTO dto) {
        return ResponseEntity.ok(RestResponseDTO.generate(false, HttpStatus.OK.value(), this.mainTransactionService.purchase(clientPrinciple, dto, false)));
    }

    @PostMapping({"itemorderbyotp"})
    @PreAuthorize("hasAnyAuthority('ROLE_ROLE_ONE')")
    public ResponseEntity<?> itemOrderByOtp(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody OtpInquiryRequestDTO dto) throws JsonProcessingException {
        return ResponseEntity.ok(RestResponseDTO.generate(false, HttpStatus.OK.value(), this.mainTransactionService.inquiry(clientPrinciple, ModelConverter.convertOtpModelToInquiryModel(dto), true)));
    }

    @PostMapping({"purchaseinquirybyotp"})
    @PreAuthorize("hasAnyAuthority('ROLE_ROLE_ONE')")
    public ResponseEntity<?> itemOrderByOtp(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody OtpPurchaseRequestDTO dto) {
        return ResponseEntity.ok(RestResponseDTO.generate(false, HttpStatus.OK.value(), this.mainTransactionService.purchase(clientPrinciple, ModelConverter.convertOtpModelToConfirmModel(dto), true)));
    }

    @PostMapping({"balanceInquiry"})
    @PreAuthorize("hasAnyAuthority('ROLE_ROLE_ONE')")
    public ResponseEntity<?> balanceInquiry(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody BalanceInquiryDTO dto) {
        return ResponseEntity.ok(RestResponseDTO.generate(false, HttpStatus.OK.value(), this.mainTransactionService.balanceInquiry(clientPrinciple, dto)));
    }

    public InquiryController(final MainTransactionService mainTransactionService) {
        this.mainTransactionService = mainTransactionService;
    }
}
