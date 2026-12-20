package br.com.leonardo.appcore.domain.usecase.settings

import br.com.leonardo.appcore.domain.model.Settings
import kotlinx.coroutines.flow.Flow

/** Use case interface for observing application settings. */
interface SearchSettingsUseCase {
    /** Observes current settings stream. */
    operator fun invoke(): Flow<Settings>
}
