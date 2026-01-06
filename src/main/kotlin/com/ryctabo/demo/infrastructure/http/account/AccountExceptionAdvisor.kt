package com.ryctabo.demo.infrastructure.http.account

import com.ryctabo.demo.domain.BusinessException
import com.ryctabo.demo.domain.account.AccountAlreadyExistsException
import com.ryctabo.demo.domain.account.AccountNotFoundException
import com.ryctabo.demo.infrastructure.http.ErrorMessage
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice


@RestControllerAdvice
class AccountExceptionAdvisor {

    @ExceptionHandler(AccountNotFoundException::class)
    fun accountNotFound(ex: AccountNotFoundException): ResponseEntity<ErrorMessage> = ResponseEntity.status(404).body(
        ErrorMessage(
            "ACCOUNT_NOT_FOUND",
            ex.message ?: "Account not found"
        )
    )

    @ExceptionHandler(AccountAlreadyExistsException::class)
    fun accountAlreadyExists(ex: AccountAlreadyExistsException): ResponseEntity<ErrorMessage> =
        ResponseEntity.status(409).body(
            ErrorMessage(
                "ACCOUNT_ALREADY_EXISTS",
                ex.message ?: "Account already exists"
            )
        )
}
