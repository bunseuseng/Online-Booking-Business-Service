package com.cyclistdev.online_service_booking.entities;

import com.cyclistdev.online_service_booking.enums.UserStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue
    private Long id;

    private String fullName;
    private String username;
    private String email;
    private String password;

    @Enumerated(EnumType.STRING)
    private UserStatus status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "user")
    private Set<UserRoleEntity> userRoles;

//    @OneToMany(mappedBy = "provider")
//    private Set<Service> services;
//
//    @OneToMany(mappedBy = "provider")
//    private Set<AvailabilitySlot> availabilitySlots;
//
//    @OneToMany(mappedBy = "customer")
//    private Set<Booking> bookingsMade;
//
//    @OneToMany(mappedBy = "provider")
//    private Set<Booking> bookingsReceived;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = createdAt;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Getters & Setters
}