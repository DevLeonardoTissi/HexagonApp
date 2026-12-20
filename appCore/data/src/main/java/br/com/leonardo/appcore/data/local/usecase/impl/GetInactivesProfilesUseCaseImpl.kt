package br.com.leonardo.appcore.data.local.usecase.impl

import br.com.leonardo.appcore.domain.model.PersonalProfile
import br.com.leonardo.appcore.domain.repository.PersonalProfileRepository
import br.com.leonardo.appcore.domain.usecase.profile.GetInactivesProfilesUseCase
import kotlinx.coroutines.flow.Flow

/** Implementation of [GetInactivesProfilesUseCase] delegating to [PersonalProfileRepository]. */
class GetInactivesProfilesUseCaseImpl(
    private val repository: PersonalProfileRepository,
) : GetInactivesProfilesUseCase {
    override fun invoke(): Flow<List<PersonalProfile>> = repository.getInactives()
}
