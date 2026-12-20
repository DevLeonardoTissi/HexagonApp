package br.com.leonardo.appcore.data.local.repository.impl

import br.com.leonardo.appcore.data.local.source.SettingsLocalSource
import br.com.leonardo.appcore.domain.model.Settings
import br.com.leonardo.appcore.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow

/**
 * Implementation of [SettingsRepository] delegating to [SettingsLocalSource].
 */
class SettingsRepositoryImpl(
    private val settingsLocalSource: SettingsLocalSource,
) : SettingsRepository {
    override fun searchSettings(): Flow<Settings> = settingsLocalSource.searchSettings()

    override suspend fun updateSettings(settings: Settings) = settingsLocalSource.updateSettings(settings)
}
