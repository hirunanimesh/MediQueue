package com.mediQueue.mediQueue_backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "doctor")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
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
    @JsonIgnore
    private User user;

    @OneToOne(mappedBy = "doctor")
    @JsonIgnore
    private Receptionist receptionist;

    @OneToMany(mappedBy = "owner")
    private Set<MedicalCenter> ownedMedicalCenters =  new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "doctor_medical_center",
            joinColumns = @JoinColumn(name = "doctor_id"),
            inverseJoinColumns = @JoinColumn(name = "medical_center_id")
    )
    @JsonIgnore
    private Set<MedicalCenter> assignedMedicalCenters = new HashSet<>();

    @OneToMany(mappedBy = "doctor")
    @JsonIgnore
    private Set<Requests> requests = new HashSet<>();

}