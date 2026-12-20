package br.com.leonardo.appcore.data.local.source.impl

import br.com.leonardo.appcore.data.local.database.dao.PersonalProfileDao
import br.com.leonardo.appcore.data.local.mapper.PersonalProfileMapper
import br.com.leonardo.appcore.data.local.source.PersonalProfileLocalSource
import br.com.leonardo.appcore.domain.model.PersonalProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PersonalProfileLocalSourceImpl(
    private val dao: PersonalProfileDao,
    private val mapper: PersonalProfileMapper,
) : PersonalProfileLocalSource {
    override fun getInactive(): Flow<List<PersonalProfile>> =
        dao.getInactive().map { list ->
            list.map { mapper.toDomain(it) }
        }

    override fun getActives(): Flow<List<PersonalProfile>> =
        dao.getActives().map { list ->
            list.map { mapper.toDomain(it) }
        }

    override suspend fun getById(id: String): PersonalProfile? = dao.getById(id = id)?.let { mapper.toDomain(it) }

    override suspend fun insert(personalProfile: PersonalProfile) =
        dao.insert(personalProfile = mapper.toEntity(personalProfile))

    override suspend fun remove(personalProfile: PersonalProfile) =
        dao.remove(personalProfile = mapper.toEntity(personalProfile))

    override suspend fun update(personalProfile: PersonalProfile) {
        dao.update(personalProfile = mapper.toEntity(personalProfile))
    }
}
