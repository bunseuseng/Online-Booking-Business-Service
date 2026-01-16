package com.cyclistdev.online_service_booking.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "availability_slots")
public class AvailabilitySlot {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name = "provider_id")
    private UserEntity provider;

    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
