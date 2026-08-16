package com.makerchecker.controller;

import com.makerchecker.dto.MakerDashboardResponse;
import com.makerchecker.dto.TransactionLogResponse;
import com.makerchecker.dto.TransactionResponse;
import com.makerchecker.dto.TransferRequest;
import com.makerchecker.entity.Transaction;
import com.makerchecker.service.MakerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/maker")
public class MakerController {
    private final MakerService makerService;

    public MakerController(MakerService makerService) {
        this.makerService = makerService;
    }

    @PostMapping("/transfer")
    public ResponseEntity<Transaction> initiateTransfer(@RequestBody TransferRequest request) {
        return ResponseEntity.ok(makerService.initiateTransfer(request));
    }

    @GetMapping("/dashboard/{makerId}")
    public ResponseEntity<MakerDashboardResponse> getDashboard(@PathVariable Long makerId) {
        return ResponseEntity.ok(makerService.getDashboard(makerId));
    }

    @GetMapping("/transactions/{makerId}")
    public ResponseEntity<List<TransactionResponse>> getRecentTransactions(@PathVariable Long makerId) {
        return ResponseEntity.ok(makerService.getRecentTransactions(makerId));
    }

    @GetMapping("/transactions/logs/{transactionId}")
    public ResponseEntity<TransactionLogResponse> getTransactionLog(@PathVariable Long transactionId) {
        return ResponseEntity.ok(makerService.getTransactionLog(transactionId));
    }
}
