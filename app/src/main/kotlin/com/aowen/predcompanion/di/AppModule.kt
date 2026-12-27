package com.aowen.predcompanion.di

import org.koin.android.ext.koin.androidContext
import com.aowen.predcompanion.AppVersion
import com.aowen.predcompanion.shared.sharedModule
import org.koin.dsl.module

val appModule = module {
    includes(sharedModule)

    single {
        val context = androidContext()
        AppVersion(context.packageManager.getPackageInfo(context.packageName, 0).versionName.orEmpty())
    }
}
