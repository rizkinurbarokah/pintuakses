package com.example.pintuakses.repository;

import com.example.pintuakses.entity.*;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface UserRepository extends JpaRepository<User, String> {
    @Query("SELECT u FROM User u WHERE u.id LIKE %:kw% OR u.name LIKE %:kw%")
    Page<User> searchByIdOrName(@Param("kw") String keyword, Pageable pageable);
}