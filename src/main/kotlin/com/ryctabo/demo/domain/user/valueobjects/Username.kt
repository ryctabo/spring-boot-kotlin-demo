package com.ryctabo.demo.domain.user.valueobjects

@ConsistentCopyVisibility
data class Username private constructor(val value: String) {
    init {
        require(value.isNotBlank()) { "Username value must not be blank" }
    }

    companion object {
        fun of(value: String): Username = Username(value.lowercase())
    }

    override fun toString(): String = value
}
