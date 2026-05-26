package com.mediQueue.mediQueue_backend.controller;

import com.mediQueue.mediQueue_backend.dto.request.DoctorRegister;
import com.mediQueue.mediQueue_backend.dto.request.Login;
import com.mediQueue.mediQueue_backend.dto.request.PatientRegister;
import com.mediQueue.mediQueue_backend.dto.request.RecepRegister;
import com.mediQueue.mediQueue_backend.dto.request.Register;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.exception.Unauthorized;
import com.mediQueue.mediQueue_backend.service.auth.AuthService;
import com.mediQueue.mediQueue_backend.service.auth.jwtService;
import com.mediQueue.mediQueue_backend.utils.StandardResponse;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@Data

public class Auth {
    @Autowired
    private AuthService authService;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private jwtService jwtService;

    @PostMapping("/register/patient")
    public ResponseEntity<StandardResponse> patientRegister(@RequestBody PatientRegister patientRegisterDto) {
        System.out.println("came here");
        String result = authService.patientRegister(patientRegisterDto);
        return new ResponseEntity<>(
                new StandardResponse(201, "Success", result),
                HttpStatus.CREATED
        );
    }
    @PostMapping("/register/doctor")
    public ResponseEntity<StandardResponse> doctorRegister(@RequestBody DoctorRegister doctorRegisterDto) {
        String result = authService.doctorRegister(doctorRegisterDto);
        return new ResponseEntity<>(
                new StandardResponse(201, "Success", result),
                HttpStatus.CREATED
        );
    }
    @PostMapping("/register/recep")
    public ResponseEntity<StandardResponse> recepRegister(@RequestBody RecepRegister recepRegisterDto, Authentication authentication) {
        if (authentication == null || !(authentication.getPrincipal() instanceof User currentUser)) {
            throw new Unauthorized("Authentication is required");
        }

        String result = authService.recepRegister(recepRegisterDto, currentUser);
        return new ResponseEntity<>(
                new StandardResponse(201, "Success", result),
                HttpStatus.CREATED
        );
    }

    @PostMapping("/register")
    public ResponseEntity<StandardResponse> registerUser(@RequestBody Register userRegDto){
        authService.register(userRegDto);
        return new ResponseEntity<>(
                new StandardResponse(201, "Success", ""),
                HttpStatus.CREATED
        );

    }

    @PostMapping("/login")
    public ResponseEntity<StandardResponse> loginUser(@RequestBody Login userLoginDto){

        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                userLoginDto.getEmail(),
                userLoginDto.getPassword());
        Authentication authentication = authenticationManager.authenticate(authToken);

        User user = (User) authentication.getPrincipal();
        String jwt = jwtService.generateToken(user);

        ResponseCookie cookie = ResponseCookie.from("jwt", jwt)
                .httpOnly(true)
                .secure(false) // true in production (HTTPS)
                .path("/")
                .maxAge(24 * 60 * 60)
                .sameSite("Strict")
                .build();

        StandardResponse response = new StandardResponse(200, "Success", jwt);

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(response);


    }

}
