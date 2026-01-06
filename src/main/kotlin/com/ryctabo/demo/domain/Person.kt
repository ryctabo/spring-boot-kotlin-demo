package com.ryctabo.demo.domain

import java.time.Duration
import java.time.LocalDate
import java.time.temporal.ChronoUnit

open class Person(val name: String, val birthDate: LocalDate?) {
    fun age(): Int {
        return Duration.between(birthDate, LocalDate.now()).get(ChronoUnit.YEARS).toInt()
    }
}
