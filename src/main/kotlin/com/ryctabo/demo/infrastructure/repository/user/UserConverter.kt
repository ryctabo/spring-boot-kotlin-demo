package com.ryctabo.demo.infrastructure.repository.user

import com.ryctabo.demo.domain.user.User
import com.ryctabo.demo.infrastructure.repository.DocumentConverter
import org.springframework.stereotype.Component

@Component
class UserConverter: DocumentConverter<User, UserDocument> {

    override fun toDomain(doc: UserDocument): User {
        return User(doc.username, doc.password)
    }

    override fun toDocument(data: User): UserDocument {
        return UserDocument(data.username, data.password)
    }
}
