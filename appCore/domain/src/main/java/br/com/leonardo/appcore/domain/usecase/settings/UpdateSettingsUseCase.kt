package br.com.leonardo.appcore.domain.usecase.settings

import br.com.leonardo.appcore.domain.model.Settings

/** Use case interface for updating application preferences. */
interface UpdateSettingsUseCase {
    /** Saves updated application settings to local database. */
    suspend operator fun invoke(settings: Settings)
}
