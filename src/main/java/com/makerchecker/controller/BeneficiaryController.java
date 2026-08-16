package com.makerchecker.controller;

import com.makerchecker.dto.RegisterBeneficiaryRequest;
import com.makerchecker.entity.Beneficiary;
import com.makerchecker.service.BeneficiaryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/beneficiary")
public class BeneficiaryController {
    private final BeneficiaryService beneficiaryService;

    public BeneficiaryController(BeneficiaryService beneficiaryService) {
        this.beneficiaryService = beneficiaryService;
    }

    @PostMapping
    public ResponseEntity<Beneficiary> create(@RequestBody RegisterBeneficiaryRequest request) {
        return ResponseEntity.ok(beneficiaryService.create(request));
    }
}
