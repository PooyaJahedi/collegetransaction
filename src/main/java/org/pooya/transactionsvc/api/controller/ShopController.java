package org.pooya.transactionsvc.api.controller;

import io.swagger.v3.oas.annotations.Parameter;
import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.common.configs.model.RestResponseDTO;
import org.pooya.couponsvc.model.dto.AddTerminalsDTO;
import org.pooya.couponsvc.service.api.TerminalService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"define"})
public class ShopController {
    private final TerminalService terminalService;

    @PostMapping({"api/defineTerminal"})
    @PreAuthorize("hasAnyAuthority('ROLE_ROLE_ONE')")
    public ResponseEntity<?> defineTerminal(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple, @RequestBody AddTerminalsDTO dto) {
        return ResponseEntity.ok(RestResponseDTO.generate(false, 0, this.terminalService.save(dto, clientPrinciple)));
    }

    public ShopController(final TerminalService terminalService) {
        this.terminalService = terminalService;
    }
}
