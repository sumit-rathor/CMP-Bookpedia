@file:Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")

package com.plcoding.bookpedia.book.data.database

import androidx.room.RoomDatabase.Builder

expect class DatabaseFactory {
    fun create(): Builder<FavoriteBookDatabase>
}