package com.mediQueue.mediQueue_backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "medical_center")
@Data
public class MedicalCenter {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String name;

    @Column(columnDefinition = "TEXT")
    private String address;

    private Double latitude;

    private Double longitude;

    @Column(name = "opens_at")
    private LocalTime opensAt;

    @Column(name = "closes_at")
    private LocalTime closesAt;

    @ManyToOne
    @JoinColumn(name = "owner", nullable = false)
    private Doctor owner;

    @ManyToMany(mappedBy = "assignedMedicalCenters")
    private Set<Doctor> doctors = new HashSet<>();

    @OneToMany(mappedBy = "medicalCenter")
    private Set<Session> sessions = new HashSet<>();

    @OneToMany(mappedBy = "medicalCenter")
    @JsonIgnore
    private Set<Requests> requests = new HashSet<>();
}
