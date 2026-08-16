package com.makerchecker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ApproveRejectRequest {
    private Long transactionId;
    private Long checkerId;
    private String checkerMessage;
}
