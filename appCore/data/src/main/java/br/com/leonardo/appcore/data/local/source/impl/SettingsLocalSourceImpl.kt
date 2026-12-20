package br.com.leonardo.appcore.data.local.source.impl

import br.com.leonardo.appcore.data.local.database.dao.SettingsDAO
import br.com.leonardo.appcore.data.local.mapper.SettingsMapper
import br.com.leonardo.appcore.data.local.source.SettingsLocalSource
import br.com.leonardo.appcore.domain.model.Settings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SettingsLocalSourceImpl(
    private val dao: SettingsDAO,
    private val mapper: SettingsMapper,
) : SettingsLocalSource {
    override fun searchSettings(): Flow<Settings> = dao.searchSettings().map { mapper.toDomain(it) }

    override suspend fun updateSettings(settings: Settings) = dao.updateSettings(mapper.toEntity(settings))
}
