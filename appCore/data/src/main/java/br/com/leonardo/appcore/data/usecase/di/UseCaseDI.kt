package br.com.leonardo.appcore.data.usecase.di

import br.com.leonardo.appcore.data.local.usecase.impl.DeleteProfileUseCaseImpl
import br.com.leonardo.appcore.data.local.usecase.impl.GetActivesProfilesUseCaseImpl
import br.com.leonardo.appcore.data.local.usecase.impl.GetInactivesProfilesUseCaseImpl
import br.com.leonardo.appcore.data.local.usecase.impl.GetProfileByIdUseCaseImpl
import br.com.leonardo.appcore.data.local.usecase.impl.InsertProfileUseCaseImpl
import br.com.leonardo.appcore.data.local.usecase.impl.SearchSettingsUseCaseImpl
import br.com.leonardo.appcore.data.local.usecase.impl.UpdateProfileUseCaseImpl
import br.com.leonardo.appcore.data.local.usecase.impl.UpdateSettingsUseCaseImpl
import br.com.leonardo.appcore.data.platform.battery.usecase.impl.BatteryMonitorUseCaseImpl
import br.com.leonardo.appcore.data.platform.notification.usecase.impl.NotificationUseCaseImpl
import br.com.leonardo.appcore.data.platform.permission.usecase.impl.CheckNotificationPermissionUseCaseImpl
import br.com.leonardo.appcore.di.module.HexagonLibrary
import br.com.leonardo.appcore.domain.usecase.battery.BatteryMonitorUseCase
import br.com.leonardo.appcore.domain.usecase.notification.NotificationUseCase
import br.com.leonardo.appcore.domain.usecase.permission.CheckNotificationPermissionUseCase
import br.com.leonardo.appcore.domain.usecase.profile.DeleteProfileUseCase
import br.com.leonardo.appcore.domain.usecase.profile.GetActivesProfilesUseCase
import br.com.leonardo.appcore.domain.usecase.profile.GetInactivesProfilesUseCase
import br.com.leonardo.appcore.domain.usecase.profile.GetProfileByIdUseCase
import br.com.leonardo.appcore.domain.usecase.profile.InsertProfileUseCase
import br.com.leonardo.appcore.domain.usecase.profile.UpdateProfileUseCase
import br.com.leonardo.appcore.domain.usecase.settings.SearchSettingsUseCase
import br.com.leonardo.appcore.domain.usecase.settings.UpdateSettingsUseCase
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
