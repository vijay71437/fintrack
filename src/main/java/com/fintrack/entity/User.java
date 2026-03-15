package com.fintrack.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name="users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(of="uuid")
@ToString(exclude = "passwordHash")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "uuid",nullable = false,unique = true,length = 36)
    @Builder.Default
    private String uuid= UUID.randomUUID().toString();

    @Column(name = "email",nullable = false,unique = true,length = 255)
    private String email;

    @Column(name = "password_hash",nullable = false)
    private String passwordHash;

    @Column(name = "full_name",nullable = false,length = 100)
    private String fullName;

    @Column(length = 20)
    private String phone;

    @Column(length = 3)
    @Builder.Default
    private String currency="USD";

    @Column(length = 50)
    @Builder.Default
    private String timezone="UTC";

    @Column(length = 20,nullable = false)
    @Builder.Default
    private String role="ROLE_USER";

    @Column(name = "is_active",nullable = false)
    @Builder.Default
    private boolean isActive=true;

    @Column(name = "is_verified",nullable = false)
    @Builder.Default
    private boolean isVerified=false;

    @Column(name = "created_at",nullable = false,updatable = false)
    @Builder.Default
    private Instant createdAt=Instant.now();

    @Column(name = "updated_at",nullable = false)
    @Builder.Default
    private Instant updatedAt=Instant.now();

    @Version
    private Long version;

    @PreUpdate
    protected void onUpdate(){
      this.updatedAt=Instant.now();
    }


}
