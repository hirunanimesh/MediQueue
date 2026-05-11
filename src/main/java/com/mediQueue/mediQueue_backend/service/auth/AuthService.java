package com.mediQueue.mediQueue_backend.service.auth;

import com.mediQueue.mediQueue_backend.dto.request.Login;
import com.mediQueue.mediQueue_backend.dto.request.Register;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.repo.AuthRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService implements UserDetailsService {

    @Autowired
    AuthRepo authRepo;
    @Autowired
    PasswordEncoder passwordEncoder;


    public String register(Register userRegDto) {
        userRegDto.setPassword(passwordEncoder.encode(userRegDto.getPassword()));
        User user = new User();
        user.setEmail(userRegDto.getEmail());
        user.setPassword(userRegDto.getPassword());
        user.setRole(userRegDto.getRole());
        user.setName(userRegDto.getUsername());
        authRepo.save(user);
        return "User added successfully";
    }



    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = authRepo.findByEmail(username);
        if (user == null) {
            throw new UsernameNotFoundException("User "+username+" not found");
        }
        return user;
    }
}
