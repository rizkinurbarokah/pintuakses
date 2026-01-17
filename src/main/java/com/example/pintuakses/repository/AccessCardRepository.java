package com.example.pintuakses.repository;

import com.example.pintuakses.entity.AccessCard;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// Simpan ke: AccessCardRepository.java
public interface AccessCardRepository extends JpaRepository<AccessCard, String> {
    Optional<AccessCard> findByCardUid(String cardUid);
}