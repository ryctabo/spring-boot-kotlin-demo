package com.ryctabo.demo.app

import com.ryctabo.demo.domain.IdGenerator
import com.ryctabo.demo.domain.account.Account
import com.ryctabo.demo.domain.account.AccountAlreadyExistsException
import com.ryctabo.demo.domain.account.AccountRepository
import com.ryctabo.demo.domain.account.valueobjects.Email
import com.ryctabo.demo.domain.user.User
import com.ryctabo.demo.domain.user.UserRepository
import com.ryctabo.demo.domain.user.valueobjects.Username
import java.time.Instant
import java.time.LocalDate

class CreateAccount(
    private val accountRepository: AccountRepository,
    private val userRepository: UserRepository,
    private val idGenerator: IdGenerator
) {
    operator fun invoke(name: String, email: Email, password: String, birthDate: LocalDate?): Account {
        if (accountRepository.existsByEmail(email)) {
            throw AccountAlreadyExistsException(email)
        }
        val user = User(Username.of(email.value), password)
        val account = Account(
            id = idGenerator.accountId(),
            name = name,
            email = email,
            user = user,
            birthDate = birthDate,
            createdAt = Instant.now(),
        )
        accountRepository.save(account)
        userRepository.save(user)
        return account
    }
}
