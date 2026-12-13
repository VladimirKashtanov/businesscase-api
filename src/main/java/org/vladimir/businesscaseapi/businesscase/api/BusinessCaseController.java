package org.vladimir.businesscaseapi.businesscase.api;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.vladimir.businesscaseapi.businesscase.dto.v1.CaseGenerationResponse;
import org.vladimir.businesscaseapi.businesscase.service.BusinessCaseGenerator;

@Slf4j
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor(onConstructor_ = {@Autowired})
public class BusinessCaseController {

    private final BusinessCaseGenerator businessCaseGenerator;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping(value = "/{version}/cases", version = "1")
    public CaseGenerationResponse generateBusinessCaseV1() {
        log.info("Received request to generate new business case");
        return businessCaseGenerator.generateCase();
    }
}
