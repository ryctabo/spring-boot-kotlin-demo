package com.ryctabo.demo.infrastructure.repository.account

import com.ryctabo.demo.domain.account.valueobjects.AccountId
import com.ryctabo.demo.domain.account.valueobjects.Email
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document
import java.time.Instant
import java.time.LocalDate

@Document("accounts")
data class AccountDocument(
    @Id val id: AccountId,
    val name: String,
    val email: Email,
    val birthDate: LocalDate?,
    val createdAt: Instant,
)
