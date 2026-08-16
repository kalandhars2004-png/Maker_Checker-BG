package com.makerchecker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MakerDashboardResponse {
    private String name;
    private Double balance;
    private Long pendingTransactions;
}
