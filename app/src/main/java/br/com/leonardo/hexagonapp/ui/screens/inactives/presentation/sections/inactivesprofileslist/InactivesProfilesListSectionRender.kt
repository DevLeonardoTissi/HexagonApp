package br.com.leonardo.hexagonapp.ui.screens.inactives.presentation.sections.inactivesprofileslist

import br.com.leonardo.appcore.domain.model.PersonalProfile
import br.com.leonardo.appcore.presentation.content.layout.section.HexagonSectionRender

data class InactivesProfilesListSectionRender(
    val inactivesProfilesList: List<PersonalProfile>,
) : HexagonSectionRender
