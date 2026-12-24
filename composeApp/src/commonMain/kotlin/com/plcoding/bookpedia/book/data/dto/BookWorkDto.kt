package com.plcoding.bookpedia.book.data.dto

import kotlinx.serialization.Serializable

// Dto for description in the form of a "description" field (string)
@Serializable(with = BookWorkDtoSerializer::class)
data class BookWorkDto(
    val description: String? = null
)
