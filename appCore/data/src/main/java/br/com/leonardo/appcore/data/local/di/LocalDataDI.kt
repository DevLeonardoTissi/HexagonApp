package br.com.leonardo.appcore.data.local.di

import android.content.Context
import androidx.room.Room
import br.com.leonardo.appcore.data.local.database.AppDatabase
import br.com.leonardo.appcore.data.local.database.DatabaseSettingsCallback
import br.com.leonardo.appcore.data.local.mapper.PersonalProfileMapper
import br.com.leonardo.appcore.data.local.mapper.SettingsMapper
import br.com.leonardo.appcore.data.local.mapper.impl.PersonalProfileMapperImpl
import br.com.leonardo.appcore.data.local.mapper.impl.SettingsMapperImpl
import br.com.leonardo.appcore.data.local.repository.impl.PersonalProfileRepositoryImpl
import br.com.leonardo.appcore.data.local.repository.impl.SettingsRepositoryImpl
import br.com.leonardo.appcore.data.local.source.PersonalProfileLocalSource
import br.com.leonardo.appcore.data.local.source.SettingsLocalSource
import br.com.leonardo.appcore.data.local.source.impl.PersonalProfileLocalSourceImpl
import br.com.leonardo.appcore.data.local.source.impl.SettingsLocalSourceImpl
import br.com.leonardo.appcore.di.module.HexagonLibrary
import br.com.leonardo.appcore.domain.repository.PersonalProfileRepository
import br.com.leonardo.appcore.domain.repository.SettingsRepository
import org.koin.core.module.Module
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

/**
 * Local data di
 *
 * @constructor Creates a new LocalDataDI
 */
class LocalDataDI : HexagonLibrary {
    override fun getModules(): Module =
        module {
            single {
                Room
                    .databaseBuilder(
                        get<Context>(),
                        AppDatabase::class.java,
                        DATABASE_NAME,
                    ).addCallback(DatabaseSettingsCallback())
                    .build()
            }

            single { get<AppDatabase>().personalProfileDao }
            single { get<AppDatabase>().settingsDao }
            singleOf(::PersonalProfileMapperImpl) { bind<PersonalProfileMapper>() }
            singleOf(::SettingsMapperImpl) { bind<SettingsMapper>() }
            singleOf(::PersonalProfileLocalSourceImpl) { bind<PersonalProfileLocalSource>() }
            singleOf(::SettingsLocalSourceImpl) { bind<SettingsLocalSource>() }
            singleOf(::PersonalProfileRepositoryImpl) { bind<PersonalProfileRepository>() }
            singleOf(::SettingsRepositoryImpl) { bind<SettingsRepository>() }
        }
}

/**
 * Database name
 */
private const val DATABASE_NAME = "hexagonApp.db"
