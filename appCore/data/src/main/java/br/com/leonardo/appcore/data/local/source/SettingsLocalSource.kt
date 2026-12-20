package br.com.leonardo.appcore.data.local.source

import br.com.leonardo.appcore.domain.model.Settings
import kotlinx.coroutines.flow.Flow

interface SettingsLocalSource {
    fun searchSettings(): Flow<Settings>

    suspend fun updateSettings(settings: Settings)
}
