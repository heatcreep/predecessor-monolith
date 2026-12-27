package com.aowen.predcompanion.core.network.di

import com.aowen.predcompanion.core.network.PredGGNetworkDataSource
import com.aowen.predcompanion.core.network.apollo.ApolloKotlinPredGGNetwork
import com.aowen.predcompanion.core.network.apollo.type.DateTime
import com.aowen.predcompanion.core.network.interceptors.AuthApolloInterceptor
import com.apollographql.apollo.ApolloClient
import com.apollographql.apollo.api.Adapter
import com.apollographql.apollo.api.CustomScalarAdapters
import com.apollographql.apollo.api.json.JsonReader
import com.apollographql.apollo.api.json.JsonWriter
import kotlin.time.Instant
import net.openid.appauth.AuthorizationService
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val networkModule = module {
    single { AuthorizationService(androidContext()) }
    singleOf(::AuthApolloInterceptor)
    single<ApolloClient> {
        ApolloClient.Builder()
            .serverUrl("https://pred.gg/gql")
            .addHttpInterceptor(get<AuthApolloInterceptor>())
            .addCustomScalarAdapter(DateTime.type, dateTimeAdapter)
            .build()
    }
    singleOf(::ApolloKotlinPredGGNetwork) bind PredGGNetworkDataSource::class
}

private val dateTimeAdapter = object : Adapter<Instant> {
    override fun fromJson(
        reader: JsonReader,
        customScalarAdapters: CustomScalarAdapters
    ): Instant = Instant.parse(reader.nextString()!!)

    override fun toJson(
        writer: JsonWriter,
        customScalarAdapters: CustomScalarAdapters,
        value: Instant
    ) {
        writer.value(value.toString())
    }
}
