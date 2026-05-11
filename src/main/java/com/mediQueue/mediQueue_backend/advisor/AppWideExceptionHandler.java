package com.mediQueue.mediQueue_backend.advisor;

import com.mediQueue.mediQueue_backend.exception.Unauthorized;
import com.mediQueue.mediQueue_backend.utils.StandardResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppWideExceptionHandler {
    @ExceptionHandler(Unauthorized.class)
    public ResponseEntity<StandardResponse> handleUnauthorized(Unauthorized e) {
        return new ResponseEntity<StandardResponse>(
                new StandardResponse(401, "Unauthorized", e.getMessage()),
                HttpStatus.UNAUTHORIZED
        );
    }
}
