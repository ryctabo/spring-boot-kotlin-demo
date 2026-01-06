package com.ryctabo.demo.domain.account.valueobjects

@ConsistentCopyVisibility
data class Email private constructor(val value: String)  {
    init {
        require(value.isNotBlank()) { "Email cannot be blank" }
        require(REGEX.matches(value)) { "Email has invalid format" }
    }

    companion object {
        private val REGEX = "[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*@(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?".toRegex()
        fun of(value: String): Email = Email(value)
    }

    override fun toString(): String = value
}
