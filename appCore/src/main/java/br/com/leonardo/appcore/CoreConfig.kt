package br.com.leonardo.appcore

import br.com.leonardo.appcore.data.di.DataDiLibrary
import br.com.leonardo.appcore.platform.di.PlatformDiLibrary
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * Central configuration object for the core module.
 * Provides unified access to Koin infrastructure, platform, and data modules.
 */
object CoreConfig {
    /**
     * Returns the aggregated Koin modules for the application core.
     *
     * @return [Module] containing the core dependency injection definitions.
     */
    fun getModules(): Module =
        module {
            includes(
                DataDiLibrary().getModules(),
                PlatformDiLibrary().getModules(),
            )
        }
}
