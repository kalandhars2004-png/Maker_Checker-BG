package com.makerchecker.service;

import com.makerchecker.dto.MakerDashboardResponse;
import com.makerchecker.dto.TransferRequest;
import com.makerchecker.dto.TransactionLogResponse;
import com.makerchecker.dto.TransactionResponse;
import com.makerchecker.entity.Beneficiary;
import com.makerchecker.entity.Transaction;
import com.makerchecker.entity.User;
import com.makerchecker.enumeration.TransactionStatus;
import com.makerchecker.repository.BeneficiaryRepository;
import com.makerchecker.repository.TransactionRepository;
import com.makerchecker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MakerService {
    private final UserRepository userRepository;
    private final BeneficiaryRepository beneficiaryRepository;
    private final TransactionRepository transactionRepository;

    public MakerService(UserRepository userRepository, BeneficiaryRepository beneficiaryRepository, TransactionRepository transactionRepository) {
        this.userRepository = userRepository;
        this.beneficiaryRepository = beneficiaryRepository;
        this.transactionRepository = transactionRepository;
    }

    public Transaction initiateTransfer(TransferRequest request) {
        User maker = userRepository.findById(request.getMakerId())
                .orElseThrow(() -> new RuntimeException("Maker not found"));
        Beneficiary beneficiary = beneficiaryRepository.findById(request.getBeneficiaryId())
                .orElseThrow(() -> new RuntimeException("Beneficiary not found"));

        if (maker.getBalance() < request.getAmount()) {
            throw new RuntimeException("Insufficient balance");
        }

        Transaction transaction = Transaction.builder()
                .maker(maker)
                .beneficiary(beneficiary)
                .amount(request.getAmount())
                .status(TransactionStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        return transactionRepository.save(transaction);
    }

    public MakerDashboardResponse getDashboard(Long makerId) {
        User maker = userRepository.findById(makerId)
                .orElseThrow(() -> new RuntimeException("Maker not found"));
        long pendingCount = transactionRepository.countByMakerIdAndStatus(makerId, TransactionStatus.PENDING);
        return new MakerDashboardResponse(maker.getName(), maker.getBalance(), pendingCount);
    }

    public List<TransactionResponse> getRecentTransactions(Long makerId) {
        return transactionRepository.findByMakerId(makerId).stream()
                .map(t -> new TransactionResponse(
                        t.getId(),
                        t.getBeneficiary().getId(),
                        t.getBeneficiary().getName(),
                        t.getAmount(),
                        t.getStatus(),
                        t.getCreatedAt()
                ))
                .collect(Collectors.toList());
    }

    public TransactionLogResponse getTransactionLog(Long transactionId) {
        Transaction t = transactionRepository.findById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
        return new TransactionLogResponse(
                t.getId(),
                t.getAmount(),
                t.getStatus(),
                t.getMaker().getName(),
                t.getChecker() != null ? t.getChecker().getName() : null,
                t.getCheckerMessage(),
                t.getCreatedAt(),
                t.getApprovedAt()
        );
    }
}
