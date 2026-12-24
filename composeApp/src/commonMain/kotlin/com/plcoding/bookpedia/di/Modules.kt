package com.plcoding.bookpedia.di

import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.plcoding.bookpedia.book.data.database.DatabaseFactory
import com.plcoding.bookpedia.book.data.database.FavoriteBookDatabase
import com.plcoding.bookpedia.book.data.network.KtorRemoteBookDataSource
import com.plcoding.bookpedia.book.data.network.RemoteBookDataSource
import com.plcoding.bookpedia.book.data.repository.DefaultBookRepository
import com.plcoding.bookpedia.book.domain.BookRepository
import com.plcoding.bookpedia.book.presentation.SelectedBookViewModel
import com.plcoding.bookpedia.book.presentation.book_detail.BookDetailViewModel
import com.plcoding.bookpedia.book.presentation.book_list.BookListViewModel
import com.plcoding.bookpedia.core.data.HttpClientFactory
import org.koin.core.module.Module
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

expect val platformModule: Module   // 'expect' keyword kind of makes this 'platformModule' an interface whose implementations will be specific for each platform

val sharedModule = module {
    single { HttpClientFactory.create(get()) }  // get() function basically tells Koin to go can plug the dependency needed to initialize this class object
    singleOf(::KtorRemoteBookDataSource).bind<RemoteBookDataSource>()   // Equivalent of using single { DefaultBookRepository(get(), get()) }.bind<BookRepository>(). Use of '::' avoid using too may get() calls
    singleOf(::DefaultBookRepository).bind<BookRepository>()    // .bind<abstraction>() is used to tell Koin that the class' object has this 'abstraction'. So, in the end, Koin passes them as instances of the abstractions

    single {
        get<DatabaseFactory>().create()
            .setDriver(BundledSQLiteDriver())
            .build()
    }

    single { get<FavoriteBookDatabase>().favoriteBookDao }

    viewModelOf(::BookListViewModel)
    viewModelOf(::SelectedBookViewModel)
    viewModelOf(::BookDetailViewModel)
}