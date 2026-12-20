package br.com.leonardo.appcore.data.usecase.impl

import br.com.leonardo.appcore.domain.model.PersonalProfile
import br.com.leonardo.appcore.domain.repository.PersonalProfileRepository
import br.com.leonardo.appcore.domain.usecase.UpdateProfileUseCase

/** Implementation of [UpdateProfileUseCase] delegating to [PersonalProfileRepository]. */
class UpdateProfileUseCaseImpl(
    private val repository: PersonalProfileRepository,
) : UpdateProfileUseCase {
    override suspend fun invoke(personalProfile: PersonalProfile) =
        repository.update(personalProfile.copy(active = !personalProfile.active))
}
