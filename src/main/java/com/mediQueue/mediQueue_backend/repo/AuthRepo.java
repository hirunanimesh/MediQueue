package com.mediQueue.mediQueue_backend.repo;

import com.mediQueue.mediQueue_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthRepo extends JpaRepository<User, Long> {
    User findByEmail(String email);


}
