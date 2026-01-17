package com.example.pintuakses.service;

import com.example.pintuakses.entity.User;
import com.example.pintuakses.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepo;

    public Page<User> list(String search, Pageable pageable) {
        if (search != null && !search.isEmpty()) {
            return userRepo.searchByIdOrName(search, pageable);
        }
        return userRepo.findAll(pageable);
    }

    public User getById(String id) {
        return userRepo.findById(id).orElseThrow(() -> new RuntimeException("User tidak ditemukan"));
    }

    public User create(User user) { return userRepo.save(user); }

    public User update(String id, User details) {
        User u = getById(id);
        u.setName(details.getName());
        u.setEmail(details.getEmail());
        u.setStatus(details.getStatus());
        return userRepo.save(u);
    }

    public void delete(String id) { userRepo.deleteById(id); }
}