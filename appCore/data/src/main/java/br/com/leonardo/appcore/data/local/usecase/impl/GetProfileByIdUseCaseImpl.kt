package br.com.leonardo.appcore.data.local.usecase.impl

import br.com.leonardo.appcore.domain.model.PersonalProfile
import br.com.leonardo.appcore.domain.repository.PersonalProfileRepository
import br.com.leonardo.appcore.domain.usecase.profile.GetProfileByIdUseCase

/** Implementation of [GetProfileByIdUseCase] delegating to [PersonalProfileRepository]. */
class GetProfileByIdUseCaseImpl(
    private val repository: PersonalProfileRepository,
) : GetProfileByIdUseCase {
    override suspend fun invoke(id: String): PersonalProfile? = repository.getById(id = id)
}
