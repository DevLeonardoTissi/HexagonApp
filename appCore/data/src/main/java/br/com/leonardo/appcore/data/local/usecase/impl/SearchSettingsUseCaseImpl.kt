package br.com.leonardo.appcore.data.local.usecase.impl

import br.com.leonardo.appcore.domain.model.Settings
import br.com.leonardo.appcore.domain.repository.SettingsRepository
import br.com.leonardo.appcore.domain.usecase.settings.SearchSettingsUseCase
import kotlinx.coroutines.flow.Flow

/** Implementation of [SearchSettingsUseCase] delegating to [SettingsRepository]. */
class SearchSettingsUseCaseImpl(
    private val repository: SettingsRepository,
) : SearchSettingsUseCase {
    override fun invoke(): Flow<Settings> = repository.searchSettings()
}
