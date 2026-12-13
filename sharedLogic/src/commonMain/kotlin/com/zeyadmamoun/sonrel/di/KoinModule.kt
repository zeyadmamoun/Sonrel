package com.zeyadmamoun.sonrel.di

import com.zeyadmamoun.sonrel.Greeting
import com.zeyadmamoun.sonrel.data.network.MediaRemoteDataSource
import com.zeyadmamoun.sonrel.data.network.RemoteDataSource
import com.zeyadmamoun.sonrel.data.repo.PodcastsRepositoryImpl
import com.zeyadmamoun.sonrel.domain.repo.PodcastsRepository
import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.ContentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

val sharedModule = module {
    singleOf(::Greeting)
    single<HttpClient>{
        HttpClient(CIO) {
            install(ContentNegotiation) {
                val jsonConfig = Json {
                    ignoreUnknownKeys = true
                    isLenient = true
                    prettyPrint = true
                }
                json(jsonConfig)
                json(jsonConfig, contentType = ContentType.Text.JavaScript)
            }
        }
    }

    singleOf(::MediaRemoteDataSource) { bind<RemoteDataSource>() }
    singleOf(::PodcastsRepositoryImpl){ bind<PodcastsRepository>() }
}

fun initKoin(appDeclaration: KoinAppDeclaration = {}) {
    startKoin {
        appDeclaration()
        modules(sharedModule)
    }
}

/**
 * Convenience entry point for iOS/Swift callers where default parameter values are not exported.
 */
fun initKoin() = initKoin {}
