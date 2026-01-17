package com.example.pintuakses.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "access_logs")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccessLog {

//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private String id;

    @ManyToOne
    @JoinColumn(name = "card_id")
    private AccessCard accessCard;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Schema(hidden = true)
    @Column(name = "tap_time", updatable = false)
    private LocalDateTime tapTime;

    private String result;
    private String reason;

    @PrePersist
    protected void onCreate() {
        this.tapTime = LocalDateTime.now();
    }
}