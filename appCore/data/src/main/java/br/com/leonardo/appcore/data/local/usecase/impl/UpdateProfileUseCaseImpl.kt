package br.com.leonardo.appcore.data.local.usecase.impl

import br.com.leonardo.appcore.domain.model.PersonalProfile
import br.com.leonardo.appcore.domain.repository.PersonalProfileRepository
import br.com.leonardo.appcore.domain.usecase.profile.UpdateProfileUseCase

/** Implementation of [UpdateProfileUseCase] delegating to [PersonalProfileRepository]. */
class UpdateProfileUseCaseImpl(
    private val repository: PersonalProfileRepository,
) : UpdateProfileUseCase {
    override suspend fun invoke(personalProfile: PersonalProfile) =
        repository.update(personalProfile.copy(active = !personalProfile.active))
}
