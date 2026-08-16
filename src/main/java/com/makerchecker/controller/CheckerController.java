package com.makerchecker.controller;

import com.makerchecker.dto.ApproveRejectRequest;
import com.makerchecker.dto.CheckerDashboardResponse;
import com.makerchecker.dto.PendingTransactionResponse;
import com.makerchecker.entity.Transaction;
import com.makerchecker.service.CheckerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/checker")
public class CheckerController {
    private final CheckerService checkerService;

    public CheckerController(CheckerService checkerService) {
        this.checkerService = checkerService;
    }

    @GetMapping("/dashboard/{checkerId}")
    public ResponseEntity<CheckerDashboardResponse> getDashboard(@PathVariable Long checkerId) {
        return ResponseEntity.ok(checkerService.getDashboard(checkerId));
    }

    @GetMapping("/pending")
    public ResponseEntity<List<PendingTransactionResponse>> getPendingTransactions() {
        return ResponseEntity.ok(checkerService.getPendingTransactions());
    }

    @PostMapping("/approve")
    public ResponseEntity<Transaction> approveTransaction(@RequestBody ApproveRejectRequest request) {
        return ResponseEntity.ok(checkerService.approveTransaction(request));
    }

    @PostMapping("/reject")
    public ResponseEntity<Transaction> rejectTransaction(@RequestBody ApproveRejectRequest request) {
        return ResponseEntity.ok(checkerService.rejectTransaction(request));
    }
}
