package com.example.pintuakses.controller;

import com.example.pintuakses.dto.*;
import com.example.pintuakses.entity.*;
import com.example.pintuakses.service.AccessService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/logs")
@RequiredArgsConstructor
@Tag(name = "4. Access Logs", description = "Riwayat Tap-In Pintu")
public class AccessLogController {
    private final AccessService accessService;

    @GetMapping
    public Page<AccessLog> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        // Untuk Log, kita paksa urut berdasarkan tapTime terbaru (Descending)
        Pageable pageable = PageRequest.of(page, size, Sort.by("tapTime").descending());

        return accessService.listLogs(pageable);
    }

    @PostMapping("/tap-in") // Simulasi menempelkan kartu
    public String tapIn(@RequestBody TapInRequest req) {
        return accessService.tapIn(req.getCardUid());
    }
}