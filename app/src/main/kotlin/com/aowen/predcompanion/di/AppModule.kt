package com.aowen.predcompanion.di

import org.koin.android.ext.koin.androidContext
import com.aowen.predcompanion.AppVersion
import com.aowen.predcompanion.feature.builds.impl.di.buildsModule
import com.aowen.predcompanion.feature.collections.impl.di.collectionsModule
import com.aowen.predcompanion.feature.search.impl.di.searchModule
import com.aowen.predcompanion.shared.sharedModule
import org.koin.dsl.module

val appModule = module {
    includes(buildsModule, collectionsModule, searchModule, sharedModule)

    single {
        val context = androidContext()
        AppVersion(context.packageManager.getPackageInfo(context.packageName, 0).versionName.orEmpty())
    }
}
