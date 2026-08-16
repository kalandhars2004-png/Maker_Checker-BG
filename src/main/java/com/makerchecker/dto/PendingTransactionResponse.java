package com.makerchecker.dto;

import com.makerchecker.enumeration.TransactionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class PendingTransactionResponse {
    private Long id;
    private Long makerId;
    private String makerName;
    private Long beneficiaryId;
    private String beneficiaryName;
    private Double amount;
    private TransactionStatus status;
    private LocalDateTime createdAt;
}
