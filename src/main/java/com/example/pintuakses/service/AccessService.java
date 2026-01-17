package com.example.pintuakses.service;

import com.example.pintuakses.entity.*;
import com.example.pintuakses.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccessService {

    private final AccessCardRepository cardRepo;
    private final UserAccessCardRepository userCardRepo;
    private final AccessLogRepository logRepo;
    private final UserRepository userRepo;

    // --- 1. ACCESS CARD LOGIC ---
    public Page<AccessCard> listCards(Pageable pageable) {
        return cardRepo.findAll(pageable);
    }

    public AccessCard getCardById(String id) {
        return cardRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Kartu dengan ID " + id + " tidak ditemukan"));
    }

    public AccessCard createCard(AccessCard card) {
        return cardRepo.save(card);
    }

    public AccessCard updateCard(String id, AccessCard details) {
        AccessCard card = getCardById(id);
        card.setCardUid(details.getCardUid());
        card.setStatus(details.getStatus());
        return cardRepo.save(card);
    }

    public void deleteCard(String id) {
        cardRepo.deleteById(id);
    }

    // --- 2. USER ACCESS CARD MAPPING ---
    public Page<UserAccessCard> listMappings(Pageable pageable) {
        return userCardRepo.findAll(pageable);
    }

    public UserAccessCard getActiveMappingById(String id) {
        return userCardRepo.findByIdAndIsActive(id, true)
                .orElseThrow(() -> new RuntimeException("Mapping tidak ditemukan atau sudah tidak aktif"));
    }

    @Transactional
    public UserAccessCard assign(String userId, String cardId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("Gagal: User tidak ditemukan"));
        AccessCard card = cardRepo.findById(cardId)
                .orElseThrow(() -> new RuntimeException("Gagal: Kartu tidak ditemukan"));

        if (!"ACTIVE".equalsIgnoreCase(user.getStatus())) {
            throw new RuntimeException("Gagal: User " + user.getName() + " berstatus " + user.getStatus());
        }

        // BERSIHKAN DATA GANDA: Cari semua mapping aktif untuk kartu ini dan matikan
        List<UserAccessCard> activeMappings = userCardRepo.findAllByAccessCardAndIsActive(card, true);
        for (UserAccessCard oldMapping : activeMappings) {
            oldMapping.setActive(false);
            userCardRepo.save(oldMapping);
        }

        // Buat mapping baru yang unik
        UserAccessCard newMapping = new UserAccessCard();
        newMapping.setId(UUID.randomUUID().toString());
        newMapping.setUser(user);
        newMapping.setAccessCard(card);
        newMapping.setActive(true);

        return userCardRepo.save(newMapping);
    }

    public void deleteMapping(String id) {
        userCardRepo.deleteById(id);
    }

    // --- 3. TAP-IN LOGIC ---
    public Page<AccessLog> listLogs(Pageable pageable) {
        return logRepo.findAll(pageable);
    }

    @Transactional
    public String tapIn(String cardUid) {
        AccessCard card = cardRepo.findByCardUid(cardUid).orElse(null);
        if (card == null) return "DENIED - Kartu Tidak Terdaftar";

        if (!"ACTIVE".equalsIgnoreCase(card.getStatus())) {
            return "DENIED - Fisik Kartu Bermasalah (" + card.getStatus() + ")";
        }

        // Cari pemilik aktif (Hanya boleh 1 karena sudah dibersihkan di 'assign')
        UserAccessCard mapping = userCardRepo.findByAccessCardAndIsActive(card, true)
                .orElse(null);

        if (mapping == null) {
            return "DENIED - Kartu Belum Terhubung ke User Manapun";
        }

        if (!"ACTIVE".equalsIgnoreCase(mapping.getUser().getStatus())) {
            return "DENIED - User " + mapping.getUser().getName() + " Tidak Aktif";
        }

        AccessLog log = AccessLog.builder()
                .accessCard(card)
                .user(mapping.getUser())
                .result("SUCCESS")
                .reason("Otorisasi Berhasil")
                .build();
        logRepo.save(log);

        return "GRANTED - Selamat Datang, " + mapping.getUser().getName();
    }
}