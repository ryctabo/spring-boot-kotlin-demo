package com.ryctabo.demo.domain.user

import com.ryctabo.demo.domain.user.valueobjects.Username

interface UserRepository {
    fun save(user: User): User
    fun findByUsername(username: Username): User?
}
