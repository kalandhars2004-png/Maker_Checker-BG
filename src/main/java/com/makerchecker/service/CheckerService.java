package com.makerchecker.service;

import com.makerchecker.dto.ApproveRejectRequest;
import com.makerchecker.dto.CheckerDashboardResponse;
import com.makerchecker.dto.PendingTransactionResponse;
import com.makerchecker.entity.Transaction;
import com.makerchecker.entity.User;
import com.makerchecker.enumeration.TransactionStatus;
import com.makerchecker.repository.TransactionRepository;
import com.makerchecker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CheckerService {
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public CheckerService(TransactionRepository transactionRepository, UserRepository userRepository) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
    }

    public CheckerDashboardResponse getDashboard(Long checkerId) {
        User checker = userRepository.findById(checkerId)
                .orElseThrow(() -> new RuntimeException("Checker not found"));
        long pending = transactionRepository.countByStatus(TransactionStatus.PENDING);
        long approved = transactionRepository.countByStatus(TransactionStatus.APPROVED);
        return new CheckerDashboardResponse(checker.getName(), pending, approved);
    }

    public List<PendingTransactionResponse> getPendingTransactions() {
        return transactionRepository.findByStatus(TransactionStatus.PENDING).stream()
                .map(t -> new PendingTransactionResponse(
                        t.getId(),
                        t.getMaker().getId(),
                        t.getMaker().getName(),
                        t.getBeneficiary().getId(),
                        t.getBeneficiary().getName(),
                        t.getAmount(),
                        t.getStatus(),
                        t.getCreatedAt()
                ))
                .collect(Collectors.toList());
    }

    public Transaction approveTransaction(ApproveRejectRequest request) {
        return updateStatus(request, TransactionStatus.APPROVED);
    }

    public Transaction rejectTransaction(ApproveRejectRequest request) {
        return updateStatus(request, TransactionStatus.REJECTED);
    }

    private Transaction updateStatus(ApproveRejectRequest request, TransactionStatus status) {
        User checker = userRepository.findById(request.getCheckerId())
                .orElseThrow(() -> new RuntimeException("Checker not found"));
        Transaction transaction = transactionRepository.findById(request.getTransactionId())
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        transaction.setChecker(checker);
        transaction.setStatus(status);
        transaction.setCheckerMessage(request.getCheckerMessage());
        transaction.setApprovedAt(LocalDateTime.now());
        return transactionRepository.save(transaction);
    }
}
