package com.example.pintuakses.controller;

import com.example.pintuakses.dto.*;
import com.example.pintuakses.entity.*;
import com.example.pintuakses.service.AccessService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

// user, user access card, access card, access log

@RestController
@RequestMapping("/api/cards")
@RequiredArgsConstructor
@Tag(name = "2. Card Inventory", description = "Kelola fisik Kartu Akses")
public class AccessCardController {
    private final AccessService accessService;

    @GetMapping
    public Page<AccessCard> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        // Gunakan 'createdAt' (camelCase) sesuai nama variabel di entitas Java Anda
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

        return accessService.listCards(pageable);
    }
    @GetMapping("/{id}")
    public AccessCard findOne(@PathVariable String id) { return accessService.getCardById(id); }

    @PostMapping
    public AccessCard create(@RequestBody AccessCard card) { return accessService.createCard(card); }

    @PutMapping("/{id}")
    public AccessCard update(@PathVariable String id, @RequestBody AccessCard card) { return accessService.updateCard(id, card); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) { accessService.deleteCard(id); }
}