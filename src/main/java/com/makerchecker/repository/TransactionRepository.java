package com.makerchecker.repository;

import com.makerchecker.entity.Transaction;
import com.makerchecker.enumeration.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByMakerId(Long makerId);
    List<Transaction> findByStatus(TransactionStatus status);
    List<Transaction> findByMakerIdAndStatus(Long makerId, TransactionStatus status);
    long countByStatus(TransactionStatus status);
    long countByMakerIdAndStatus(Long makerId, TransactionStatus status);
}
