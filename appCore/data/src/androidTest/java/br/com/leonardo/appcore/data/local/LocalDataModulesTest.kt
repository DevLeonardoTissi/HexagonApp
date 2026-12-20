package br.com.leonardo.appcore.data.local

import androidx.room.Room
import androidx.test.platform.app.InstrumentationRegistry
import br.com.leonardo.appcore.data.local.database.AppDatabase
import br.com.leonardo.appcore.data.local.database.DatabaseSettingsCallback
import br.com.leonardo.appcore.data.local.repository.impl.PersonalProfileRepositoryImpl
import br.com.leonardo.appcore.data.local.repository.impl.SettingsRepositoryImpl
import br.com.leonardo.appcore.data.local.source.PersonalProfileLocalSource
import br.com.leonardo.appcore.data.local.source.SettingsLocalSource
import br.com.leonardo.appcore.data.local.source.impl.PersonalProfileLocalSourceImpl
import br.com.leonardo.appcore.data.local.source.impl.SettingsLocalSourceImpl
import br.com.leonardo.appcore.data.local.usecase.impl.DeleteProfileUseCaseImpl
import br.com.leonardo.appcore.data.local.usecase.impl.GetActivesProfilesUseCaseImpl
import br.com.leonardo.appcore.data.local.usecase.impl.GetInactivesProfilesUseCaseImpl
import br.com.leonardo.appcore.data.local.usecase.impl.GetProfileByIdUseCaseImpl
import br.com.leonardo.appcore.data.local.usecase.impl.InsertProfileUseCaseImpl
import br.com.leonardo.appcore.data.local.usecase.impl.SearchSettingsUseCaseImpl
import br.com.leonardo.appcore.data.local.usecase.impl.UpdateSettingsUseCaseImpl
import br.com.leonardo.appcore.domain.repository.PersonalProfileRepository
import br.com.leonardo.appcore.domain.repository.SettingsRepository
import br.com.leonardo.appcore.domain.usecase.profile.DeleteProfileUseCase
import br.com.leonardo.appcore.domain.usecase.profile.GetActivesProfilesUseCase
import br.com.leonardo.appcore.domain.usecase.profile.GetInactivesProfilesUseCase
import br.com.leonardo.appcore.domain.usecase.profile.GetProfileByIdUseCase
import br.com.leonardo.appcore.domain.usecase.profile.InsertProfileUseCase
import br.com.leonardo.appcore.domain.usecase.settings.SearchSettingsUseCase
import br.com.leonardo.appcore.domain.usecase.settings.UpdateSettingsUseCase
import org.koin.dsl.module

val localDataModuleTest =
    module {
        single {
            val appContext = InstrumentationRegistry.getInstrumentation().targetContext
            Room
                .inMemoryDatabaseBuilder(appContext, AppDatabase::class.java)
                .addCallback(DatabaseSettingsCallback())
                .allowMainThreadQueries()
                .build()
        }

        single { get<AppDatabase>().personalProfileDao }
        single { get<AppDatabase>().settingsDao }
        single<PersonalProfileLocalSource> { PersonalProfileLocalSourceImpl(get()) }
        single<PersonalProfileRepository> { PersonalProfileRepositoryImpl(get()) }
        single<SettingsLocalSource> { SettingsLocalSourceImpl(get()) }
        single<SettingsRepository> { SettingsRepositoryImpl(get()) }
        single<GetActivesProfilesUseCase> { GetActivesProfilesUseCaseImpl(get()) }
        single<GetInactivesProfilesUseCase> { GetInactivesProfilesUseCaseImpl(get()) }
        single<GetProfileByIdUseCase> { GetProfileByIdUseCaseImpl(get()) }
        single<InsertProfileUseCase> { InsertProfileUseCaseImpl(get()) }
        single<DeleteProfileUseCase> { DeleteProfileUseCaseImpl(get()) }
        single<SearchSettingsUseCase> { SearchSettingsUseCaseImpl(get()) }
        single<UpdateSettingsUseCase> { UpdateSettingsUseCaseImpl(get()) }
    }
