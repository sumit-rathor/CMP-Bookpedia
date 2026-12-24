package com.plcoding.bookpedia.book.data.dto

import kotlinx.serialization.Serializable

// Dto for description in the form of JSON Object with field "value"

@Serializable
data class DescriptionDto(
    val value: String   // this String is non-nullable on purpose
)
