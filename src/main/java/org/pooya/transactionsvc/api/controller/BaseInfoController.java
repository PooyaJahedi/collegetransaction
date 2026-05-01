package org.pooya.transactionsvc.api.controller;

import io.swagger.v3.oas.annotations.Parameter;
import org.pooya.common.configs.model.ClientPrinciple;
import org.pooya.common.service.api.ConfigurationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.SessionAttribute;

@RestController
@RequestMapping({"base-info-management"})
public class BaseInfoController {
    private final ConfigurationService configurationService;

    @PostMapping({"reset-base-info"})
    public ResponseEntity resetBaseData(@Parameter(hidden = true) @SessionAttribute("clientPrinciple") ClientPrinciple clientPrinciple) {
        if (clientPrinciple.getChannelType().equals(10L)) {
            this.configurationService.initBaseData();
        }

        return ResponseEntity.ok().build();
    }

    public BaseInfoController(final ConfigurationService configurationService) {
        this.configurationService = configurationService;
    }
}
