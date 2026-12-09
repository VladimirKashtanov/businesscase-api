package org.vladimir.businesscaseapi.casegeneration.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.vladimir.businesscaseapi.casegeneration.dto.api.v1.CaseGenerationResponse;
import org.vladimir.businesscaseapi.casegeneration.service.BusinessCaseGenerator;

@RestController
@RequestMapping("/api")
public class BusinessCaseController {

    private final BusinessCaseGenerator businessCaseGenerator;

    @Autowired
    public BusinessCaseController(BusinessCaseGenerator businessCaseGenerator) {
        this.businessCaseGenerator = businessCaseGenerator;
    }

    @PostMapping(value = "/{version}/cases", version = "1")
    public ResponseEntity<CaseGenerationResponse> generateBusinessCaseV1() {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(businessCaseGenerator.generateCase());
    }
}
