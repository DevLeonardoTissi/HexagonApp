package br.com.leonardo.appcore.data.local.source

import br.com.leonardo.appcore.domain.model.PersonalProfile
import kotlinx.coroutines.flow.Flow

interface PersonalProfileLocalSource {
    fun getInactive(): Flow<List<PersonalProfile>>

    fun getActives(): Flow<List<PersonalProfile>>

    suspend fun getById(id: String): PersonalProfile?

    suspend fun insert(personalProfile: PersonalProfile)

    suspend fun remove(personalProfile: PersonalProfile)

    suspend fun update(personalProfile: PersonalProfile)
}
