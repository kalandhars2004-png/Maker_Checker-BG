package com.makerchecker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RegisterBeneficiaryRequest {
    private String accountId;
    private String name;
    private Double balance;
}
