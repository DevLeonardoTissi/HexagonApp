package br.com.leonardo.appcore.data.local.usecase.impl

import br.com.leonardo.appcore.domain.model.PersonalProfile
import br.com.leonardo.appcore.domain.repository.PersonalProfileRepository
import br.com.leonardo.appcore.domain.usecase.profile.DeleteProfileUseCase

/** Implementation of [DeleteProfileUseCase] delegating to [PersonalProfileRepository]. */
class DeleteProfileUseCaseImpl(
    private val repository: PersonalProfileRepository,
) : DeleteProfileUseCase {
    override suspend fun invoke(personalProfile: PersonalProfile) = repository.remove(personalProfile)
}
