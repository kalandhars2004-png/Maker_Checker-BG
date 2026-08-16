package com.makerchecker.repository;

import com.makerchecker.entity.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface BeneficiaryRepository extends JpaRepository<Beneficiary, Long> {
    Optional<Beneficiary> findByAccountId(String accountId);
    boolean existsByAccountId(String accountId);
}
