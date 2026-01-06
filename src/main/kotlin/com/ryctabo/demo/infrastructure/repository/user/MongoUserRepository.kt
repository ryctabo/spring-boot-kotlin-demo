package com.ryctabo.demo.infrastructure.repository.user

import com.ryctabo.demo.domain.user.valueobjects.Username
import org.springframework.data.mongodb.repository.MongoRepository

interface MongoUserRepository: MongoRepository<UserDocument, Username> {
    fun findByUsername(username: Username): UserDocument?
}
