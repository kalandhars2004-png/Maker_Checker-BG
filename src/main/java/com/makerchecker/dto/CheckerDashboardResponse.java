package com.makerchecker.dto;

import com.makerchecker.enumeration.TransactionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class CheckerDashboardResponse {
    private String name;
    private Long pendingTransactions;
    private Long approvedTransactions;
}
