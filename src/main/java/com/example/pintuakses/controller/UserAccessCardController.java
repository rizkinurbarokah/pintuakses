package com.example.pintuakses.controller;

import com.example.pintuakses.dto.*;
import com.example.pintuakses.entity.*;
import com.example.pintuakses.service.AccessService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/useraccesscard")
@RequiredArgsConstructor
@Tag(name = "3. User Card Mapping", description = "Menghubungkan User dengan Kartu")
public class UserAccessCardController {
    private final AccessService accessService;

    @GetMapping
    public Page<UserAccessCard> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        // Untuk Log, kita paksa urut berdasarkan tapTime terbaru (Descending)
        Pageable pageable = PageRequest.of(page, size, Sort.by("assignedAt").descending());

        return accessService.listMappings(pageable);
    }

    @PostMapping("/assign") // Pasangkan User ke Kartu
    public UserAccessCard assign(@RequestBody AssignCardRequest req) {
        return accessService.assign(req.getUserId(), req.getCardId());
    }

    @DeleteMapping("/{id}") // Cabut akses kartu dari user
    public void unassign(@PathVariable String id) { accessService.deleteMapping(id); }

    // READ BY ID
    @GetMapping("/{id}")
    public UserAccessCard getById(@PathVariable String id) {
        return accessService.getActiveMappingById(id);
    }

//    // UPDATE STATUS
//    @PutMapping("/{id}/status")
//    public UserAccessCard updateStatus(@PathVariable String id, @RequestParam boolean isActive) {
//        return accessService.updateMappingStatus(id, isActive);
//    }
}