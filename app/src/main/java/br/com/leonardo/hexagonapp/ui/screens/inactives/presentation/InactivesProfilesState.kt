package br.com.leonardo.hexagonapp.ui.screens.inactives.presentation

import br.com.leonardo.appcore.domain.model.PersonalProfile
import br.com.leonardo.appcore.presentation.data.state.HexagonState

/** Data state for Inactive Profiles screen holding observed profiles list. */
data class InactivesProfilesState(
    val inactiveList: List<PersonalProfile> = emptyList(),
) : HexagonState
