package br.com.leonardo.hexagonapp.ui.screens.actives.presentation.sections.activesprofileslist

import br.com.leonardo.appcore.domain.model.PersonalProfile
import br.com.leonardo.appcore.presentation.content.layout.section.HexagonSectionRender

data class ActivesProfilesListSectionRender(
    val activesProfilesList: List<PersonalProfile>,
) : HexagonSectionRender
