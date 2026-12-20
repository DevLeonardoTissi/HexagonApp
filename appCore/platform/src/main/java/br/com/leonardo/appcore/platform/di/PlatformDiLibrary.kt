package br.com.leonardo.appcore.platform.di

import br.com.leonardo.appcore.di.module.HexagonLibrary
import br.com.leonardo.appcore.platform.notification.di.NotificationDI
import br.com.leonardo.appcore.platform.permission.di.PermissionDI
import br.com.leonardo.appcore.platform.usecase.di.PlatformUseCaseDI
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * Dependency Injection Library for the Platform Layer.
 * Aggregates notification, permission, and platform use case Koin modules.
 */
class PlatformDiLibrary : HexagonLibrary {
    private val notificationModules = NotificationDI()
    private val permissionModules = PermissionDI()
    private val useCaseModules = PlatformUseCaseDI()

    /**
     * Returns the unified Koin module for the platform layer.
     *
     * @return [Module] configured with platform services.
     */
    override fun getModules(): Module =
        module {
            includes(
                notificationModules.getModules(),
                permissionModules.getModules(),
                useCaseModules.getModules(),
            )
        }
}
