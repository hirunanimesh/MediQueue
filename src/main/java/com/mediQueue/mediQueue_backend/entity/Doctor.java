package com.mediQueue.mediQueue_backend.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "doctor")
@Data
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String specialized_area;
    private String hospital;
    private int experience_years;
    private String phone_number;
    private String profile_picture;
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @OneToOne(mappedBy = "doctor")
    private Receptionist receptionist;

    @OneToMany(mappedBy = "doctor")
    private Set<MedicalCenter> OwnedMedicalCenters;

    @ManyToMany
    @JoinTable(
            name = "doctor_medical_center",
            joinColumns = @JoinColumn(name = "doctor_id"),
            inverseJoinColumns = @JoinColumn(name = "medical_center_id")
    )
    private Set<MedicalCenter> assignedMedicalCenters = new HashSet<>();

}