package com.mediQueue.mediQueue_backend.dto.request;

import com.mediQueue.mediQueue_backend.entity.ENUM.Role;
import lombok.Data;

@Data
public class Register {
    private String username;
    private String password;
    private String email;
    private Role role;
}
