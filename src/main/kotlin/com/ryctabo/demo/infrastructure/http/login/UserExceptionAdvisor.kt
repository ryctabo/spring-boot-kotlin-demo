package com.ryctabo.demo.infrastructure.http.login

import com.ryctabo.demo.domain.user.InvalidCredentialsException
import com.ryctabo.demo.infrastructure.http.ErrorMessage
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class UserExceptionAdvisor {

    @ExceptionHandler(InvalidCredentialsException::class)
    fun invalidCredentials(ex: InvalidCredentialsException): ResponseEntity<ErrorMessage> =
        ResponseEntity.status(401).body(
            ErrorMessage(
                "INVALID_CREDENTIALS",
                ex.message ?: "Invalid credentials"
            )
        )
}
