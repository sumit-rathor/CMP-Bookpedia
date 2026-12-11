package com.plcoding.bookpedia.app

import kotlinx.serialization.Serializable

/*
 The 'app' package under root package, is just a package where we keep all the files
 that are needed to sort of bind the whole app together. The things such as navigation
 sits here. It has no restrictions of dependencies unlike the domain layer.
 */

sealed interface Route {
    @Serializable
    data object BookGraph : Route   // This 'BookGraph' is just a bundle of screen routes in 'book' feature. So, we have one graph for each feature.
    @Serializable
    data object BookList : Route
    @Serializable
    data class BookDetail(val id: String) : Route   // Here, 'data class' is used instead of 'data object' because this route needs arguments.
}