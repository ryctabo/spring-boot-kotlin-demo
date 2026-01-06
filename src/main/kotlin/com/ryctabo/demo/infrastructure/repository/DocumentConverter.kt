package com.ryctabo.demo.infrastructure.repository

interface DocumentConverter<D, E> {
    fun toDomain(doc: E): D
    fun toDocument(data: D): E
}
