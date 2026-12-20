package br.com.leonardo.hexagonapp.ui.screens.actives.presentation

import br.com.leonardo.appcore.domain.model.PersonalProfile
import br.com.leonardo.appcore.presentation.data.state.HexagonState

/** Data state for Active Profiles screen holding observed profiles list. */
data class ActivesProfilesState(
    val activeList: List<PersonalProfile> = emptyList(),
) : HexagonState
