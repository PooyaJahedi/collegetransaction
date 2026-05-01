package org.pooya.transactionsvc.api.controller;

import io.swagger.v3.oas.annotations.Parameter;
import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.common.model.model.dto.RestResponseDTO;
import org.pooya.couponsvc.model.dto.ReconciliationInquiryDTO;
import org.pooya.couponsvc.service.api.ReconciliationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"reconciliation"})
public class ReconciliationController {
    private final ReconciliationService reconciliationService;

    @PostMapping({"transactionStatusInquiry"})
    @PreAuthorize("hasAnyAuthority('ROLE_ROLE_ONE')")
    public ResponseEntity<?> TransactionStatusInquiry(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody ReconciliationInquiryDTO dto) {
        return ResponseEntity.ok(RestResponseDTO.generate(false, HttpStatus.OK.value(), this.reconciliationService.transactionStatusInquiry(dto, clientPrinciple.getProvider(), clientPrinciple.getIin())));
    }

    @PostMapping({"reverseTransaction"})
    @PreAuthorize("hasAnyAuthority('ROLE_ROLE_ONE')")
    public ResponseEntity<?> reverseTransaction(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody ReconciliationInquiryDTO dto) {
        return ResponseEntity.ok(RestResponseDTO.generate(false, HttpStatus.OK.value(), this.reconciliationService.reverseTransaction(dto, clientPrinciple.getProvider(), clientPrinciple.getIin())));
    }

    @PostMapping({"confirmTransaction"})
    @PreAuthorize("hasAnyAuthority('ROLE_ROLE_ONE')")
    public ResponseEntity<?> confirmTransaction(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody ReconciliationInquiryDTO dto) {
        return ResponseEntity.ok(RestResponseDTO.generate(false, HttpStatus.OK.value(), this.reconciliationService.confirmTransaction(dto, clientPrinciple.getProvider(), clientPrinciple.getIin())));
    }

    public ReconciliationController(final ReconciliationService reconciliationService) {
        this.reconciliationService = reconciliationService;
    }
}
