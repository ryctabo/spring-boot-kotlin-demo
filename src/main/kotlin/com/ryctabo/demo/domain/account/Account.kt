package com.ryctabo.demo.domain.account

import com.ryctabo.demo.domain.Person
import com.ryctabo.demo.domain.account.valueobjects.AccountId
import com.ryctabo.demo.domain.account.valueobjects.Email
import com.ryctabo.demo.domain.user.User
import java.time.Instant
import java.time.LocalDate

class Account(
    val id: AccountId,
    name: String,
    val email: Email,
    val user: User?,
    birthDate: LocalDate?,
    val createdAt: Instant,
): Person(name, birthDate)
