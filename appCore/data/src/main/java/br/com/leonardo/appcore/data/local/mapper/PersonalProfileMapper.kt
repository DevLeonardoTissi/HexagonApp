package br.com.leonardo.appcore.data.local.mapper

import br.com.leonardo.appcore.data.local.model.PersonalProfileEntity
import br.com.leonardo.appcore.domain.model.PersonalProfile

/**
 * Mapper interface for converting between [PersonalProfileEntity] and [PersonalProfile].
 */
interface PersonalProfileMapper {
    /**
     * Converts entity to domain model.
     */
    fun toDomain(entity: PersonalProfileEntity): PersonalProfile

    /**
     * Converts domain model to entity.
     */
    fun toEntity(domain: PersonalProfile): PersonalProfileEntity
}
