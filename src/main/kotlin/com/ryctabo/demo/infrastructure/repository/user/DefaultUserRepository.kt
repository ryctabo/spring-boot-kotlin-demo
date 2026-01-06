package com.ryctabo.demo.infrastructure.repository.user

import com.ryctabo.demo.domain.user.User
import com.ryctabo.demo.domain.user.UserRepository
import com.ryctabo.demo.domain.user.valueobjects.Username
import org.springframework.stereotype.Repository

@Repository
class DefaultUserRepository(
    private val mongo: MongoUserRepository,
    private val converter: UserConverter
): UserRepository {
    override fun save(user: User): User {
        return converter.toDomain(mongo.save(converter.toDocument(user)))
    }

    override fun findByUsername(username: Username): User? {
        return mongo.findByUsername(username)?.let { converter.toDomain(it) }
    }
}
