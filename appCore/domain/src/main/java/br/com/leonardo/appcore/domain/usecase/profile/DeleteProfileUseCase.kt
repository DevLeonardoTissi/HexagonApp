package br.com.leonardo.appcore.domain.usecase.profile

import br.com.leonardo.appcore.domain.model.PersonalProfile

/** Use case interface for removing a personal profile. */
interface DeleteProfileUseCase {
    /** Removes personal profile from local database. */
    suspend operator fun invoke(personalProfile: PersonalProfile)
}
