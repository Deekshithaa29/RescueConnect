package com.rescueconnect.backend.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notifications {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;        // receiver
    private String title;       // e.g., "Ambulance Request"
    private String message;     // notification body
    private String type;        // AMBULANCE, BLOOD, NUTRITION
    private boolean seen = false;

    private Long referenceId;   // ambulance ID, donor ID, etc.

    @Column(nullable = false, updatable = false)
    private Long timestamp;     // System.currentTimeMillis()
}
