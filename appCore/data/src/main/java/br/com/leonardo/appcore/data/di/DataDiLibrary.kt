package br.com.leonardo.appcore.data.di

import br.com.leonardo.appcore.data.local.di.LocalDataDI
import br.com.leonardo.appcore.data.network.di.NetworkDI
import br.com.leonardo.appcore.data.usecase.di.DataUseCaseDI
import br.com.leonardo.appcore.di.module.HexagonLibrary
import org.koin.core.module.Module
import org.koin.dsl.module

/**
 * Dependency Injection Library for the Data Layer.
 * Aggregates network, local storage, and infrastructure use case Koin modules.
 */
class DataDiLibrary : HexagonLibrary {
    private val networkModules = NetworkDI()
    private val useCaseModules = DataUseCaseDI()
    private val localDataModules = LocalDataDI()

    /**
     * Returns the unified Koin module for the data layer.
     *
     * @return [Module] configured with data services and repositories.
     */
    override fun getModules(): Module =
        module {
            includes(
                networkModules.getModules(),
                useCaseModules.getModules(),
                localDataModules.getModules(),
            )
        }
}
