package br.com.leonardo.appcore.domain.usecase.profile

import br.com.leonardo.appcore.domain.model.PersonalProfile
import kotlinx.coroutines.flow.Flow

/** Use case interface for observing active personal profiles stream. */
interface GetActivesProfilesUseCase {
    /** Observes list of active personal profiles. */
    operator fun invoke(): Flow<List<PersonalProfile>>
}
