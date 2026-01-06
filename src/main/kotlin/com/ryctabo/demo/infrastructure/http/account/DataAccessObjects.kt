package com.ryctabo.demo.infrastructure.http.account

import com.ryctabo.demo.domain.account.Account
import java.time.LocalDate

data class AccountRequest(
    val name: String,
    val email: String,
    val password: String,
    val birthDate: LocalDate?
)

data class AccountResponse(
    val id: String,
    val name: String,
    val email: String,
    val birthDate: LocalDate?
) {
    companion object {
        fun valueOf(account: Account): AccountResponse {
            return AccountResponse(
                account.id.toString(),
                account.name,
                account.email.toString(),
                account.birthDate
            )
        }
    }
}
