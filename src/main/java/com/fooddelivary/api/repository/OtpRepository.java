package com.fooddelivary.api.repository;

import com.fooddelivary.api.model.OtpEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface OtpRepository extends JpaRepository<OtpEntry, Long> {
    Optional<OtpEntry> findTopByEmailAndIsUsedFalseOrderByIdDesc(String email);
}
