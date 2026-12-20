package br.com.leonardo.appcore.domain.usecase.profile

import br.com.leonardo.appcore.domain.model.PersonalProfile

/** Use case interface for toggling active status or updating personal profiles. */
interface UpdateProfileUseCase {
    /** Updates personal profile entry in local database. */
    suspend operator fun invoke(personalProfile: PersonalProfile)
}
