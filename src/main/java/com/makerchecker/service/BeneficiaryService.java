package com.makerchecker.service;

import com.makerchecker.dto.RegisterBeneficiaryRequest;
import com.makerchecker.entity.Beneficiary;
import com.makerchecker.repository.BeneficiaryRepository;
import org.springframework.stereotype.Service;

@Service
public class BeneficiaryService {
    private final BeneficiaryRepository beneficiaryRepository;

    public BeneficiaryService(BeneficiaryRepository beneficiaryRepository) {
        this.beneficiaryRepository = beneficiaryRepository;
    }

    public Beneficiary create(RegisterBeneficiaryRequest request) {
        if (beneficiaryRepository.existsByAccountId(request.getAccountId())) {
            throw new RuntimeException("Beneficiary with this account ID already exists");
        }
        Beneficiary beneficiary = Beneficiary.builder()
                .accountId(request.getAccountId())
                .name(request.getName())
                .balance(request.getBalance())
                .build();
        return beneficiaryRepository.save(beneficiary);
    }
}
