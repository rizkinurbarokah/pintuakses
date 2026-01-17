package com.example.pintuakses.repository;

import com.example.pintuakses.entity.AccessCard;
import com.example.pintuakses.entity.UserAccessCard;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface UserAccessCardRepository extends JpaRepository<UserAccessCard, String> {

    // Mencari satu mapping aktif menggunakan UUID mapping
    Optional<UserAccessCard> findByIdAndIsActive(String id, boolean isActive);

    // Mencari mapping aktif menggunakan objek kartu
    Optional<UserAccessCard> findByAccessCardAndIsActive(AccessCard accessCard, boolean isActive);

    // Keamanan tambahan: mencari semua yang aktif untuk dibersihkan jika ada duplikasi
    List<UserAccessCard> findAllByAccessCardAndIsActive(AccessCard accessCard, boolean isActive);
}