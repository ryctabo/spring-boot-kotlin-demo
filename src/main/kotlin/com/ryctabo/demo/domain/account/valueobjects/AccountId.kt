package com.ryctabo.demo.domain.account.valueobjects

@ConsistentCopyVisibility
data class AccountId private constructor(val value: String) {
    init {
        require(value.isNotBlank()) { "Account ID cannot be blank" }
        require(REGEX.matches(value)) { "Account ID is invalid: $value" }
    }
    companion object {
        private val REGEX = "^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$".toRegex()
        fun of(value: String): AccountId = AccountId(value)
    }

    override fun toString(): String = value
}
