package br.com.leonardo.appcore.platform.usecase.di

import br.com.leonardo.appcore.di.module.HexagonLibrary
import br.com.leonardo.appcore.domain.usecase.battery.BatteryMonitorUseCase
import br.com.leonardo.appcore.domain.usecase.notification.NotificationUseCase
import br.com.leonardo.appcore.domain.usecase.permission.CheckNotificationPermissionUseCase
import br.com.leonardo.appcore.platform.battery.usecase.impl.BatteryMonitorUseCaseImpl
import br.com.leonardo.appcore.platform.notification.usecase.impl.NotificationUseCaseImpl
import br.com.leonardo.appcore.platform.permission.usecase.impl.CheckNotificationPermissionUseCaseImpl
import org.koin.core.module.Module
import org.koin.core.module.dsl.bind
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

/**
 * Dependency Injection Module for platform use cases.
 */
class PlatformUseCaseDI : HexagonLibrary {
    /**
     * Returns the Koin module registering platform use cases.
     *
     * @return [Module] binding platform use cases.
     */
    override fun getModules(): Module =
        module {
            singleOf(::NotificationUseCaseImpl) { bind<NotificationUseCase>() }
            singleOf(::CheckNotificationPermissionUseCaseImpl) { bind<CheckNotificationPermissionUseCase>() }
            singleOf(::BatteryMonitorUseCaseImpl) { bind<BatteryMonitorUseCase>() }
        }
}
