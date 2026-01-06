package com.ryctabo.demo.infrastructure.repository.account

import com.ryctabo.demo.domain.account.valueobjects.AccountId
import com.ryctabo.demo.domain.account.valueobjects.Email
import org.springframework.data.mongodb.repository.MongoRepository

interface MongoAccountRepository: MongoRepository<AccountDocument, AccountId> {
    fun findByEmail(email: Email): AccountDocument?
    fun existsByEmail(email: Email): Boolean
}
