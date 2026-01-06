package com.ryctabo.demo.infrastructure.repository.user

import com.ryctabo.demo.domain.user.valueobjects.Username
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document("users")
data class UserDocument(
    @Id val username: Username,
    val password: String
)
