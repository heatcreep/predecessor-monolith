package com.aowen.predcompanion.core.data.di

import com.aowen.predcompanion.core.data.repository.auth.AppAuthRepository
import com.aowen.predcompanion.core.data.repository.auth.NewAuthRepository
import com.aowen.predcompanion.core.data.repository.auth.PredGgAuthTokenProvider
import com.aowen.predcompanion.core.data.repository.builds.BuildRepository
import com.aowen.predcompanion.core.data.repository.builds.OmedaCityBuildRepository
import com.aowen.predcompanion.core.data.repository.eternals.EternalRepository
import com.aowen.predcompanion.core.data.repository.eternals.PredGGEternalRepository
import com.aowen.predcompanion.core.data.repository.heroes.HeroRepository
import com.aowen.predcompanion.core.data.repository.heroes.OmedaCityHeroRepository
import com.aowen.predcompanion.core.data.repository.items.ItemRepository
import com.aowen.predcompanion.core.data.repository.items.OmedaCityItemRepository
import com.aowen.predcompanion.core.data.repository.matches.MatchHistoryRepository
import com.aowen.predcompanion.core.data.repository.matches.MatchHistoryRepositoryImpl
import com.aowen.predcompanion.core.data.repository.matches.MatchRepository
import com.aowen.predcompanion.core.data.repository.matches.OmedaCityMatchRepository
import com.aowen.predcompanion.core.data.repository.players.OmedaCityPlayerRepository
import com.aowen.predcompanion.core.data.repository.players.PlayerRepository
import com.aowen.predcompanion.core.data.repository.user.NetworkUserRecentSearchRepository
import com.aowen.predcompanion.core.data.repository.user.OfflineFirstUserRepository
import com.aowen.predcompanion.core.data.repository.user.UserRecentSearchRepository
import com.aowen.predcompanion.core.data.repository.user.UserRepository
import com.aowen.predcompanion.core.database.di.databaseModule
import com.aowen.predcompanion.core.datastore.di.datastoreModule
import com.aowen.predcompanion.core.network.AuthTokenProvider
import com.aowen.predcompanion.core.network.di.networkModule
import net.openid.appauth.AuthorizationService
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val dataModule = module {
    includes(networkModule, databaseModule, datastoreModule)

    single { AuthorizationService(androidContext()) }
    singleOf(::AppAuthRepository) bind NewAuthRepository::class
    singleOf(::PredGgAuthTokenProvider) bind AuthTokenProvider::class
    singleOf(::OfflineFirstUserRepository) bind UserRepository::class
    singleOf(::NetworkUserRecentSearchRepository) bind UserRecentSearchRepository::class
    singleOf(::OmedaCityHeroRepository) bind HeroRepository::class
    singleOf(::OmedaCityPlayerRepository) bind PlayerRepository::class
    singleOf(::OmedaCityMatchRepository) bind MatchRepository::class
    singleOf(::MatchHistoryRepositoryImpl) bind MatchHistoryRepository::class
    singleOf(::OmedaCityBuildRepository) bind BuildRepository::class
    singleOf(::PredGGEternalRepository) bind EternalRepository::class
    singleOf(::OmedaCityItemRepository) bind ItemRepository::class
}
