package com.mediQueue.mediQueue_backend.entity;

import com.mediQueue.mediQueue_backend.entity.ENUM.DayOfWeek;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "session_templates")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class SessionTemplates {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Doctor who conducts this recurring session.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    /**
     * Medical center where the session is held.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medical_center_id", nullable = false)
    private MedicalCenter medicalCenter;

    /**
     * Example: SATURDAY
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DayOfWeek dayOfWeek;

    @Column(nullable = false)
    private LocalTime startTime;

    @Column(nullable = false)
    private LocalTime endTime;

    @Column(nullable = false)
    private Integer maxPatients;

    @Column(nullable = false)
    private Boolean active = true;

    @OneToMany(mappedBy = "sessionTemplate")
    private List<Session> sessions = new ArrayList<>();
}
