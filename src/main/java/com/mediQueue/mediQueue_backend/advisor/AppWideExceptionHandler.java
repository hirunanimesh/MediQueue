package com.mediQueue.mediQueue_backend.advisor;

import com.mediQueue.mediQueue_backend.exception.Unauthorized;
import com.mediQueue.mediQueue_backend.exception.BadRequest;
import com.mediQueue.mediQueue_backend.utils.StandardResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppWideExceptionHandler {
    @ExceptionHandler(Unauthorized.class)
    public ResponseEntity<StandardResponse> handleUnauthorized(Unauthorized e) {
        return new ResponseEntity<>(
                new StandardResponse(401, "Unauthorized", e.getMessage()),
                HttpStatus.UNAUTHORIZED
        );
    }

    @ExceptionHandler(BadRequest.class)
    public ResponseEntity<StandardResponse> handleBadRequest(BadRequest e) {
        return new ResponseEntity<>(
                new StandardResponse(400, "Bad Request", e.getMessage()),
                HttpStatus.BAD_REQUEST
        );
    }

    // Handle Spring Security authentication failures (bad credentials / user not found / other auth errors)
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<StandardResponse> handleAuthentication(AuthenticationException e) {
        // For security it's better to return a generic message to avoid account enumeration.
        return new ResponseEntity<>(
                new StandardResponse(401, "Error", "Invalid email or password"),
                HttpStatus.UNAUTHORIZED
        );
    }

}
