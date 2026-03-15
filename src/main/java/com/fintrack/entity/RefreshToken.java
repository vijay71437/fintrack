package com.fintrack.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name="refresh_token")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    @Column(unique = true,nullable = false,length = 566)
    private String token;

    @Column(name = "expires_at",nullable = false)
    private Instant expiresAt;

    @Column(nullable = false)
    @Builder.Default
    private boolean revoked=false;

    @Column(name = "created_at",nullable = false ,updatable = false)
    @Builder.Default
    private Instant createdAt=Instant.now();


    public boolean isExpired(){
        return Instant.now().isAfter(expiresAt);
    }

    public boolean isValid(){
       return !revoked && !isExpired();
    }


}
