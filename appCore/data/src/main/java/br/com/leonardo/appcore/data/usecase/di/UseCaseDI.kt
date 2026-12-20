package br.com.leonardo.appcore.data.usecase.di

import br.com.leonardo.appcore.data.usecase.impl.BatteryMonitorUseCaseImpl
import br.com.leonardo.appcore.data.usecase.impl.CheckNotificationPermissionUseCaseImpl
import br.com.leonardo.appcore.data.usecase.impl.DeleteProfileUseCaseImpl
import br.com.leonardo.appcore.data.usecase.impl.GetActivesProfilesUseCaseImpl
import br.com.leonardo.appcore.data.usecase.impl.GetInactivesProfilesUseCaseImpl
import br.com.leonardo.appcore.data.usecase.impl.GetProfileByIdUseCaseImpl
import br.com.leonardo.appcore.data.usecase.impl.InsertProfileUseCaseImpl
import br.com.leonardo.appcore.data.usecase.impl.NotificationUseCaseImpl
import br.com.leonardo.appcore.data.usecase.impl.SearchSettingsUseCaseImpl
import br.com.leonardo.appcore.data.usecase.impl.UpdateProfileUseCaseImpl
import br.com.leonardo.appcore.data.usecase.impl.UpdateSettingsUseCaseImpl
import br.com.leonardo.appcore.di.module.HexagonLibrary
import br.com.leonardo.appcore.domain.usecase.BatteryMonitorUseCase
import br.com.leonardo.appcore.domain.usecase.CheckNotificationPermissionUseCase
import br.com.leonardo.appcore.domain.usecase.DeleteProfileUseCase
import br.com.leonardo.appcore.domain.usecase.GetActivesProfilesUseCase
import br.com.leonardo.appcore.domain.usecase.GetInactivesProfilesUseCase
import br.com.leonardo.appcore.domain.usecase.GetProfileByIdUseCase
import br.com.leonardo.appcore.domain.usecase.InsertProfileUseCase
import br.com.leonardo.appcore.domain.usecase.NotificationUseCase
import br.com.leonardo.appcore.domain.usecase.SearchSettingsUseCase
import br.com.leonardo.appcore.domain.usecase.UpdateProfileUseCase
import br.com.leonardo.appcore.domain.usecase.UpdateSettingsUseCase
import org.koin.core.module.Module
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

/**
 * Dependency Injection Module for global appCore use cases.
 */
class UseCaseDI : HexagonLibrary {
    /**
     * Returns the Koin module registering appCore use case implementations.
     *
     * @return [Module] binding use cases to domain interfaces.
     */
    override fun getModules(): Module =
        module {
            singleOf(::NotificationUseCaseImpl) { bind<NotificationUseCase>() }
            singleOf(::CheckNotificationPermissionUseCaseImpl) { bind<CheckNotificationPermissionUseCase>() }
            singleOf(::BatteryMonitorUseCaseImpl) { bind<BatteryMonitorUseCase>() }
            singleOf(::DeleteProfileUseCaseImpl) { bind<DeleteProfileUseCase>() }
            singleOf(::GetActivesProfilesUseCaseImpl) { bind<GetActivesProfilesUseCase>() }
            singleOf(::GetInactivesProfilesUseCaseImpl) { bind<GetInactivesProfilesUseCase>() }
            singleOf(::GetProfileByIdUseCaseImpl) { bind<GetProfileByIdUseCase>() }
            singleOf(::InsertProfileUseCaseImpl) { bind<InsertProfileUseCase>() }
            singleOf(::SearchSettingsUseCaseImpl) { bind<SearchSettingsUseCase>() }
            singleOf(::UpdateProfileUseCaseImpl) { bind<UpdateProfileUseCase>() }
            singleOf(::UpdateSettingsUseCaseImpl) { bind<UpdateSettingsUseCase>() }
        }
}
