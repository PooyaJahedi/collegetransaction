package org.pooya.transactionsvc.api.controller;

import io.swagger.v3.oas.annotations.Parameter;
import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.common.model.model.dto.RestResponseDTO;
import org.pooya.couponsvc.model.dto.*;
import org.pooya.couponsvc.service.api.PaymentTransactionService;
import org.pooya.couponsvc.util.converter.ModelConverter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"payment/"})
public class PaymentController {
    private final PaymentTransactionService mainTransactionService;

    @PostMapping({"confirmorder"})
    @PreAuthorize("hasAnyAuthority('ROLE_ROLE_ONE')")
    public ResponseEntity<?> confirm(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody ConfirmRequestDTO dto) {
        return ResponseEntity.ok(RestResponseDTO.generate(false, HttpStatus.OK.value(), this.mainTransactionService.confirm(clientPrinciple, dto, false)));
    }

    @PostMapping({"reverseorder"})
    @PreAuthorize("hasAnyAuthority('ROLE_ROLE_ONE')")
    public ResponseEntity<?> reverse(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody ReverseRequestDTO dto) {
        return ResponseEntity.ok(RestResponseDTO.generate(false, HttpStatus.OK.value(), this.mainTransactionService.reverse(clientPrinciple, dto, false)));
    }

    @PostMapping({"ordercancelation"})
    @PreAuthorize("hasAnyAuthority('ROLE_ROLE_ONE')")
    public ResponseEntity<?> cancel(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody CancelRequestDTO dto) {
        return ResponseEntity.ok(RestResponseDTO.generate(false, HttpStatus.OK.value(), this.mainTransactionService.cancel(clientPrinciple, dto, false)));
    }

    @PostMapping({"confirmorderbyotp"})
    @PreAuthorize("hasAnyAuthority('ROLE_ROLE_ONE')")
    public ResponseEntity<?> confirmByOtp(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody OtpConfirmRequestDTO dto) {
        return ResponseEntity.ok(RestResponseDTO.generate(false, HttpStatus.OK.value(), this.mainTransactionService.confirm(clientPrinciple, ModelConverter.convertOtpModelToConfirmModel(dto), true)));
    }

    @PostMapping({"reverseorderbyotp"})
    @PreAuthorize("hasAnyAuthority('ROLE_ROLE_ONE')")
    public ResponseEntity<?> reverseByOtp(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody OtpReverseRequestDTO dto) {
        return ResponseEntity.ok(RestResponseDTO.generate(false, HttpStatus.OK.value(), this.mainTransactionService.reverse(clientPrinciple, ModelConverter.convertOtpModelToReverseModel(dto), true)));
    }

    @PostMapping({"ordercancelationbyotp"})
    @PreAuthorize("hasAnyAuthority('ROLE_ROLE_ONE')")
    public ResponseEntity<?> cancelByOtp(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody OtpCancelRequestDTO dto) {
        return ResponseEntity.ok(RestResponseDTO.generate(false, HttpStatus.OK.value(), this.mainTransactionService.cancel(clientPrinciple, ModelConverter.convertOtpModelToCancelModel(dto), true)));
    }

    public PaymentController(final PaymentTransactionService mainTransactionService) {
        this.mainTransactionService = mainTransactionService;
    }
}
