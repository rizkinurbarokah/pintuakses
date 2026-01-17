package com.example.pintuakses.controller;

import com.example.pintuakses.entity.User;
import com.example.pintuakses.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "1. User Management", description = "Kelola data User/Pegawai")
public class UserController {
    private final UserService userService;

    @GetMapping
    public Page<User> list(
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        // Kita buat Pageable secara manual di sini.
        // Ini akan mengabaikan parameter 'sort' yang salah dari Swagger.
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());

        return userService.list(search, pageable);
    }

    @GetMapping("/{id}") // Find One
    public User findOne(@PathVariable String id) { return userService.getById(id); }

    @PostMapping // Register
    public User create(@RequestBody User user) { return userService.create(user); }

    @PutMapping("/{id}") // Update
    public User update(@PathVariable String id, @RequestBody User user) { return userService.update(id, user); }

    @DeleteMapping("/{id}") // Delete
    public void delete(@PathVariable String id) { userService.delete(id); }
}