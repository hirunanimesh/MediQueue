package com.mediQueue.mediQueue_backend.dto.request;

import com.mediQueue.mediQueue_backend.entity.ENUM.Role;
import lombok.Data;

@Data
public class Login {
    private String email;
    private String password;
    private Role role;
}
