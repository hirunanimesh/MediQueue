package com.mediQueue.mediQueue_backend.service.auth;

import com.mediQueue.mediQueue_backend.dto.request.DoctorRegister;
import com.mediQueue.mediQueue_backend.dto.request.PatientRegister;
import com.mediQueue.mediQueue_backend.dto.request.RecepRegister;
import com.mediQueue.mediQueue_backend.dto.request.Register;
import com.mediQueue.mediQueue_backend.entity.Doctor;
import com.mediQueue.mediQueue_backend.entity.MedicalCenter;
import com.mediQueue.mediQueue_backend.entity.Patient;
import com.mediQueue.mediQueue_backend.entity.Receptionist;
import com.mediQueue.mediQueue_backend.entity.User;
import com.mediQueue.mediQueue_backend.entity.ENUM.Role;
import com.mediQueue.mediQueue_backend.repo.AuthRepo;
import com.mediQueue.mediQueue_backend.repo.DoctorRepo;
import com.mediQueue.mediQueue_backend.repo.MedicalCenterRepo;
import com.mediQueue.mediQueue_backend.repo.PatientRepo;
import com.mediQueue.mediQueue_backend.repo.ReceptionistRepo;
import jakarta.transaction.Transactional;
import com.mediQueue.mediQueue_backend.exception.BadRequest;
import com.mediQueue.mediQueue_backend.exception.Unauthorized;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
public class AuthService implements UserDetailsService {

    @Autowired
    AuthRepo authRepo;
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    PatientRepo patientRepo;
    @Autowired
    DoctorRepo doctorRepo;
    @Autowired
    MedicalCenterRepo medicalCenterRepo;
    @Autowired
    ReceptionistRepo receptionistRepo;


    public void register(Register userRegDto) {
        userRegDto.setPassword(passwordEncoder.encode(userRegDto.getPassword()));
        User user = new User();
        user.setEmail(userRegDto.getEmail());
        user.setPassword(userRegDto.getPassword());
        user.setRole(userRegDto.getRole());
        user.setName(userRegDto.getUsername());
        authRepo.save(user);
    }

    @Transactional
    public String patientRegister (PatientRegister patientRegDto) {
        if (patientRegDto == null || patientRegDto.getRegister() == null) {
            throw new BadRequest("Registration details are required");
        }

        Register reg = patientRegDto.getRegister();
        if (reg.getEmail() == null || reg.getEmail().isBlank()) {
            throw new BadRequest("Email is required");
        }
        if (reg.getPassword() == null || reg.getPassword().isBlank()) {
            throw new BadRequest("Password is required");
        }
        if (reg.getUsername() == null || reg.getUsername().isBlank()) {
            throw new BadRequest("Username is required");
        }

        // Check if the email is already registered
        if (authRepo.findByEmail(reg.getEmail()) != null) {
            throw new BadRequest("Email already registered");
        }

        // Encode and set password
        reg.setPassword(passwordEncoder.encode(reg.getPassword()));

        User user = new User();
        user.setEmail(reg.getEmail());
        user.setPassword(reg.getPassword());
        user.setRole(reg.getRole());
        user.setName(reg.getUsername());

        try {
            authRepo.save(user);
        } catch (Exception e) {
            throw new BadRequest("Failed to save user account: " + e.getMessage());
        }

        Patient patient = new Patient();
        patient.setFirst_Name(patientRegDto.getFirst_Name());
        patient.setLast_name(patientRegDto.getLast_name());
        patient.setPhone_number(patientRegDto.getPhone_number());
        patient.setAddress(patientRegDto.getAddress());
        patient.setProfile_picture(patientRegDto.getProfile_picture());
        patient.setUser(user);

        try {
            patientRepo.save(patient);
        } catch (Exception e) {
            // Transactional will rollback the user save as well when we throw a RuntimeException
            throw new BadRequest("Failed to save patient details: " + e.getMessage());
        }

        return "Patient added successfully";
    }

    @Transactional
    public String doctorRegister (DoctorRegister doctorRegDto) {
        if (doctorRegDto == null || doctorRegDto.getRegister() == null) {
            throw new BadRequest("Registration details are required");
        }

        Register reg = doctorRegDto.getRegister();
        if (reg.getEmail() == null || reg.getEmail().isBlank()) {
            throw new BadRequest("Email is required");
        }
        if (reg.getPassword() == null || reg.getPassword().isBlank()) {
            throw new BadRequest("Password is required");
        }
        if (reg.getUsername() == null || reg.getUsername().isBlank()) {
            throw new BadRequest("Username is required");
        }

        // Validate doctor-specific fields
        if (doctorRegDto.getFirstName() == null || doctorRegDto.getFirstName().isBlank()) {
            throw new BadRequest("First name is required");
        }
        if (doctorRegDto.getLastName() == null || doctorRegDto.getLastName().isBlank()) {
            throw new BadRequest("Last name is required");
        }
        if (doctorRegDto.getSpecialized_area() == null || doctorRegDto.getSpecialized_area().isBlank()) {
            throw new BadRequest("Specialized area is required");
        }
        if (doctorRegDto.getHospital() == null || doctorRegDto.getHospital().isBlank()) {
            throw new BadRequest("Hospital name is required");
        }
        if (doctorRegDto.getPhone_number() == null || doctorRegDto.getPhone_number().isBlank()) {
            throw new BadRequest("Phone number is required");
        }

        // Check if the email is already registered
        if (authRepo.findByEmail(reg.getEmail()) != null) {
            throw new BadRequest("Email already registered");
        }

        // Encode and set password
        reg.setPassword(passwordEncoder.encode(reg.getPassword()));

        User user = new User();
        user.setEmail(reg.getEmail());
        user.setPassword(reg.getPassword());
        user.setRole(reg.getRole());
        user.setName(reg.getUsername());

        try {
            authRepo.save(user);
        } catch (Exception e) {
            throw new BadRequest("Failed to save user account: " + e.getMessage());
        }

        Doctor doctor = new Doctor();
        doctor.setFirstName(doctorRegDto.getFirstName());
        doctor.setLastName(doctorRegDto.getLastName());
        doctor.setSpecialized_area(doctorRegDto.getSpecialized_area());
        doctor.setHospital(doctorRegDto.getHospital());
        doctor.setExperience_years(doctorRegDto.getExperience_years());
        doctor.setPhone_number(doctorRegDto.getPhone_number());
        doctor.setProfile_picture(doctorRegDto.getProfile_picture());
        doctor.setUser(user);

        try {
            doctorRepo.save(doctor);
        } catch (Exception e) {
            // Transactional will rollback the user save as well when we throw a RuntimeException
            throw new BadRequest("Failed to save doctor details: " + e.getMessage());
        }

        return "Doctor added successfully";
    }

    @Transactional
    public String recepRegister(RecepRegister recepRegDto, User currentUser) {

        if (recepRegDto == null) {
            throw new BadRequest("Registration details are required");
        }

        String firstName = recepRegDto.getFirstName().isBlank() ? "" : recepRegDto.getFirstName();
        String lastName = (recepRegDto.getLastName().isBlank()) ? "" : recepRegDto.getLastName();
        String phoneNumber = recepRegDto.getPhoneNumber().isBlank() ? "" : recepRegDto.getPhoneNumber();
        //extract register details
        Register reg = recepRegDto.getRegister();
        String email = reg.getEmail();
        reg.setPassword(passwordEncoder.encode(reg.getPassword()));

        if (authRepo.findByEmail(email) != null) {
            throw new BadRequest("Email already registered");
        }

        Doctor doctor = doctorRepo.findByUser_Id(currentUser.getId())
                .orElseThrow(() -> new BadRequest("Doctor profile not found for the authenticated user"));

        if (receptionistRepo.findByDoctor_Id(doctor.getId()).isPresent()) {
            throw new BadRequest("This doctor already has a receptionist");
        }

        List<Long> requestedCenterIds = recepRegDto.getMedicalCenterIds();
        if (requestedCenterIds == null || requestedCenterIds.isEmpty() || requestedCenterIds.contains(null)) {
            throw new BadRequest("Select at least one valid medical center");
        }

        Set<Long> uniqueCenterIds = new LinkedHashSet<>(requestedCenterIds);
        List<MedicalCenter> selectedCenters = medicalCenterRepo.findAllById(uniqueCenterIds);
        if (selectedCenters.size() != uniqueCenterIds.size()) {
            throw new BadRequest("One or more selected medical centers were not found");
        }

        Set<Long> assignedCenterIds = new HashSet<>();
        doctor.getAssignedMedicalCenters().forEach(center -> assignedCenterIds.add(center.getId()));
        for (MedicalCenter center : selectedCenters) {
            boolean isOwned = center.getOwner() != null
                    && center.getOwner().getId().equals(doctor.getId());
            if (!isOwned && !assignedCenterIds.contains(center.getId())) {
                throw new BadRequest("You can assign a receptionist only to your owned or assigned medical centers");
            }
            if (receptionistRepo.existsByMedicalCenters_Id(center.getId())) {
                throw new BadRequest("Medical center " + center.getName() + " already has a receptionist");
            }
        }

        User receptionistUser = new User();
        receptionistUser.setEmail(email);
        receptionistUser.setPassword(reg.getPassword());

        receptionistUser.setRole(Role.RECEPTIONIST);
        receptionistUser.setName(firstName + " " + lastName);

        authRepo.save(receptionistUser);

        Receptionist receptionist = new Receptionist();
        receptionist.setFirstName(firstName);
        receptionist.setLastName(lastName);
        receptionist.setPhoneNumber(phoneNumber);
        receptionist.setDoctor(doctor);
        receptionist.setUser(receptionistUser);
        receptionist.setMedicalCenters(new HashSet<>(selectedCenters));
        doctor.setReceptionist(receptionist);

        receptionistRepo.save(receptionist);

        return "Receptionist added successfully";
    }


 // Special function for the authontication processs
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = authRepo.findByEmail(username);
        if (user == null) {
            throw new UsernameNotFoundException("User "+username+" not found");
        }
        return user;
    }
}
