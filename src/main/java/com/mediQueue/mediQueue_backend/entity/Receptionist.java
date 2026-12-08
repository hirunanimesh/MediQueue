package com.mediQueue.mediQueue_backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
public class Receptionist {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String phoneNumber;


    @OneToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    /** One receptionist may cover several centers, but each center is assigned once. */
    @OneToMany
    @JoinTable(
            name = "receptionist_medical_centers",
            joinColumns = @JoinColumn(name = "receptionist_id"),
            inverseJoinColumns = @JoinColumn(name = "medical_center_id"),
            uniqueConstraints = @UniqueConstraint(
                    name = "uk_receptionist_medical_center_center",
                    columnNames = "medical_center_id"
            )
    )
    @JsonIgnore
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<MedicalCenter> medicalCenters = new HashSet<>();

}
