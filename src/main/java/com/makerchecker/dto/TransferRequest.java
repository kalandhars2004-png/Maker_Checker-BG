package com.makerchecker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TransferRequest {
    private Long makerId;
    private Long beneficiaryId;
    private Double amount;
}
