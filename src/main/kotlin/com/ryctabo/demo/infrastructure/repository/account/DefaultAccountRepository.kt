package com.ryctabo.demo.infrastructure.repository.account

import com.ryctabo.demo.domain.account.Account
import com.ryctabo.demo.domain.account.AccountRepository
import com.ryctabo.demo.domain.account.valueobjects.AccountId
import com.ryctabo.demo.domain.account.valueobjects.Email
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Repository

@Repository
class DefaultAccountRepository(
    private val mongo: MongoAccountRepository,
    private val converter: AccountConverter
): AccountRepository {
    override fun save(account: Account): Account {
        return converter.toDomain(mongo.save(converter.toDocument(account)))
    }

    override fun existsByEmail(email: Email): Boolean {
        return mongo.existsByEmail(email)
    }

    override fun findByEmail(email: Email): Account? {
        return mongo.findByEmail(email)?.let { converter.toDomain(it) }
    }

    override fun findById(id: AccountId): Account? {
        return mongo.findByIdOrNull(id)?.let { converter.toDomain(it) }
    }
}
