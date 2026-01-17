package com.example.pintuakses.repository;

import com.example.pintuakses.entity.AccessLog;
import org.springframework.data.jpa.repository.JpaRepository;

// Simpan ke: AccessLogRepository.java
public interface AccessLogRepository extends JpaRepository<AccessLog, String> {}