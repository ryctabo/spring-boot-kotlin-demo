package com.ryctabo.demo.domain.account

import com.ryctabo.demo.domain.account.valueobjects.AccountId
import com.ryctabo.demo.domain.account.valueobjects.Email

interface AccountRepository {
    fun save(account: Account): Account
    fun existsByEmail(email: Email): Boolean
    fun findByEmail(email: Email): Account?
    fun findById(id: AccountId): Account?
}
