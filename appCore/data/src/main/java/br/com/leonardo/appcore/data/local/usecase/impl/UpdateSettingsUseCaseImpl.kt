package br.com.leonardo.appcore.data.local.usecase.impl

import br.com.leonardo.appcore.domain.model.Settings
import br.com.leonardo.appcore.domain.repository.SettingsRepository
import br.com.leonardo.appcore.domain.usecase.settings.UpdateSettingsUseCase

/** Implementation of [UpdateSettingsUseCase] delegating to [SettingsRepository]. */
class UpdateSettingsUseCaseImpl(
    private val repository: SettingsRepository,
) : UpdateSettingsUseCase {
    override suspend fun invoke(settings: Settings) = repository.updateSettings(settings)
}
