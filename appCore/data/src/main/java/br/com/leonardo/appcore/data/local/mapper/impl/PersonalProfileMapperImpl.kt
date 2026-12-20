package br.com.leonardo.appcore.data.local.mapper.impl

import br.com.leonardo.appcore.data.local.mapper.PersonalProfileMapper
import br.com.leonardo.appcore.data.local.model.PersonalProfileEntity
import br.com.leonardo.appcore.domain.model.PersonalProfile

/**
 * Implementation of [PersonalProfileMapper].
 */
class PersonalProfileMapperImpl : PersonalProfileMapper {
    override fun toDomain(entity: PersonalProfileEntity): PersonalProfile =
        PersonalProfile(
            id = entity.id,
            cpf = entity.cpf,
            name = entity.name,
            city = entity.city,
            dateOfBirth = entity.dateOfBirth,
            active = entity.active,
            photo = entity.photo,
        )

    override fun toEntity(domain: PersonalProfile): PersonalProfileEntity =
        PersonalProfileEntity(
            id = domain.id,
            cpf = domain.cpf,
            name = domain.name,
            city = domain.city,
            dateOfBirth = domain.dateOfBirth,
            active = domain.active,
            photo = domain.photo,
        )
}
