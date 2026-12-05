package com.plcoding.bookpedia.di

import org.koin.core.context.startKoin
import org.koin.dsl.KoinAppDeclaration

fun initKoin(config: KoinAppDeclaration? = null) {  // initKoin starts Koin on the platforms. This function need to be called once per app launch on each platform.
    startKoin {
        config?.invoke(this)
        modules(sharedModule, platformModule)
    }
}