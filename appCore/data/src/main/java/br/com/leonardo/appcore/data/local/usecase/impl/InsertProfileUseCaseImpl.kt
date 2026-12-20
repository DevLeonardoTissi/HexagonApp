package br.com.leonardo.appcore.data.local.usecase.impl

import br.com.leonardo.appcore.domain.model.PersonalProfile
import br.com.leonardo.appcore.domain.repository.PersonalProfileRepository
import br.com.leonardo.appcore.domain.usecase.profile.InsertProfileUseCase

/** Implementation of [InsertProfileUseCase] delegating to [PersonalProfileRepository]. */
class InsertProfileUseCaseImpl(
    private val repository: PersonalProfileRepository,
) : InsertProfileUseCase {
    override suspend fun invoke(personalProfile: PersonalProfile) =
        repository.insert(personalProfile.copy(cpf = formatCpf(personalProfile.cpf)))
}

/** Formats an 11-digit CPF string into standard `XXX.XXX.XXX-XX` format. */
fun formatCpf(cpf: String): String = cpf.replace(Regex("(\\d{3})(\\d{3})(\\d{3})(\\d{2})"), "$1.$2.$3-$4")
