package br.com.leonardo.appcore.domain.usecase

import br.com.leonardo.appcore.domain.model.PersonalProfile

/** Use case interface for retrieving a personal profile by ID. */
interface GetProfileByIdUseCase {
    /** Fetches profile details by unique identifier. */
    suspend operator fun invoke(id: String): PersonalProfile?
}
