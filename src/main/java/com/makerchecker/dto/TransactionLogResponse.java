package com.makerchecker.dto;

import com.makerchecker.enumeration.TransactionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class TransactionLogResponse {
    private Long transactionId;
    private Double amount;
    private TransactionStatus status;
    private String makerName;
    private String checkerName;
    private String checkerMessage;
    private LocalDateTime createdAt;
    private LocalDateTime approvedAt;
}
