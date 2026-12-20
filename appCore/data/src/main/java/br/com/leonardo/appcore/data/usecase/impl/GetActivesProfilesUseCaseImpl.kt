package br.com.leonardo.appcore.data.usecase.impl

import br.com.leonardo.appcore.domain.model.PersonalProfile
import br.com.leonardo.appcore.domain.repository.PersonalProfileRepository
import br.com.leonardo.appcore.domain.usecase.GetActivesProfilesUseCase
import kotlinx.coroutines.flow.Flow

/** Implementation of [GetActivesProfilesUseCase] delegating to [PersonalProfileRepository]. */
class GetActivesProfilesUseCaseImpl(
    private val repository: PersonalProfileRepository,
) : GetActivesProfilesUseCase {
    override fun invoke(): Flow<List<PersonalProfile>> = repository.getActives()
}
