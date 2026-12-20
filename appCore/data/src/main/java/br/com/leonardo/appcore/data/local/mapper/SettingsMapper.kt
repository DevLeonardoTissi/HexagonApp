package br.com.leonardo.appcore.data.local.mapper

import br.com.leonardo.appcore.data.local.model.SettingsEntity
import br.com.leonardo.appcore.domain.model.Settings

/**
 * Mapper interface for converting between [SettingsEntity] and [Settings].
 */
interface SettingsMapper {
    /**
     * Converts entity to domain model.
     */
    fun toDomain(entity: SettingsEntity): Settings

    /**
     * Converts domain model to entity.
     */
    fun toEntity(domain: Settings): SettingsEntity
}
