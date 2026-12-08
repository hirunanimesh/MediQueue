package com.mediQueue.mediQueue_backend.entity;

import com.mediQueue.mediQueue_backend.entity.ENUM.SessionStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "session")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Session {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * The recurring template from which this session was generated.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "template_id", nullable = false)
    private SessionTemplates sessionTemplate;

    /**
     * Store these values again as a snapshot.
     * This keeps historical records accurate even if
     * the template changes later.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medical_center_id", nullable = false)
    private MedicalCenter medicalCenter;

    @Column(nullable = false)
    private LocalDate sessionDate;

    @Column(nullable = false)
    private LocalTime startTime;

    @Column(nullable = false)
    private LocalTime endTime;

    @Column(nullable = false)
    private Integer maxPatients;

    @Column(nullable = false)
    private Integer currentNumber = 0;

    @Enumerated(EnumType.STRING)
    // Keep this as VARCHAR so adding enum values (such as RUNNING) does not
    // require a database-specific ENUM alteration.
    @Column(nullable = false, length = 20, columnDefinition = "varchar(20)")
    private SessionStatus status;

    private LocalDateTime startedAt;

    private LocalDateTime endedAt;
}
