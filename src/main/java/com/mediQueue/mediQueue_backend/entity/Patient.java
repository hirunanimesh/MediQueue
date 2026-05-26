package com.mediQueue.mediQueue_backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String first_Name;
    private String last_name;
    private String phone_number;
    private String address;
    private String profile_picture;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}
