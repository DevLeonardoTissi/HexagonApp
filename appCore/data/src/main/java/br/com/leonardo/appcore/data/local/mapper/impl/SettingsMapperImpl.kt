package br.com.leonardo.appcore.data.local.mapper.impl

import br.com.leonardo.appcore.data.local.mapper.SettingsMapper
import br.com.leonardo.appcore.data.local.model.SettingsEntity
import br.com.leonardo.appcore.domain.model.Settings

/**
 * Implementation of [SettingsMapper].
 */
class SettingsMapperImpl : SettingsMapper {
    override fun toDomain(entity: SettingsEntity): Settings =
        Settings(
            id = entity.id,
            darkMode = entity.darkMode,
            showNotification = entity.showNotification,
        )

    override fun toEntity(domain: Settings): SettingsEntity =
        SettingsEntity(
            id = domain.id,
            darkMode = domain.darkMode,
            showNotification = domain.showNotification,
        )
}
