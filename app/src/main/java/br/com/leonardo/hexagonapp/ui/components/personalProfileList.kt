package br.com.leonardo.hexagonapp.ui.components

import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.rounded.ThumbsUpDown
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowSizeClass
import br.com.leonardo.appcore.domain.model.PersonalProfile
import br.com.leonardo.appcore.presentation.utils.extensions.toDateFormat
import br.com.leonardo.hexagonapp.R
import br.com.leonardo.hexagonapp.ui.theme.customRed
import br.com.leonardo.hexagonapp.ui.theme.customYellow
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

/**
 * Adaptive list component rendering profile items in a grid or column based on window size.
 * Supports swipe-to-dismiss actions for deleting or updating profiles.
 *
 * @param list List of [PersonalProfile] items to display.
 * @param onCLickItem Callback triggered on item click.
 * @param onDelete Callback triggered on swipe delete action.
 * @param onUpdate Callback triggered on swipe update action.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonalProfileList(
    list: List<PersonalProfile>?,
    onCLickItem: (profileID: String) -> Unit,
    onDelete: (profile: PersonalProfile) -> Unit,
    onUpdate: (profile: PersonalProfile) -> Unit,
) {
    val context = LocalContext.current
    var visible by remember { mutableStateOf(false) }

    val windowSizeClass = currentWindowAdaptiveInfoV2().windowSizeClass

    val isMediumDp by remember(windowSizeClass) {
        derivedStateOf {
            windowSizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND)
        }
    }

    LaunchedEffect(null) {
        delay(200.milliseconds)
        visible = !visible
    }

    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically(initialOffsetY = { it }),
        exit = slideOutVertically(targetOffsetY = { -it }),
    ) {
        Column(
            modifier =
                Modifier
                    .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            list?.let { profileList ->

                if (isMediumDp) {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        items(profileList, key = { it.id }) { profile ->
                            val swipeToDismissBoxState = rememberSwipeToDismissBoxState()

                            LaunchedEffect(swipeToDismissBoxState.currentValue) {
                                if (swipeToDismissBoxState.currentValue === SwipeToDismissBoxValue.EndToStart) {
                                    onDelete(profile)
                                } else if (swipeToDismissBoxState.currentValue === SwipeToDismissBoxValue.StartToEnd) {
                                    onUpdate(profile)
                                }
                            }

                            SwipeToDismissBox(state = swipeToDismissBoxState, backgroundContent = {
                                when (swipeToDismissBoxState.dismissDirection) {
                                    SwipeToDismissBoxValue.StartToEnd -> {
                                        AlterBox(context, profile.active)
                                    }

                                    SwipeToDismissBoxValue.EndToStart -> {
                                        RemoveBox(context)
                                    }

                                    SwipeToDismissBoxValue.Settled -> {}
                                }
                            }, enableDismissFromStartToEnd = true) {
                                PersonalProfileLayout(
                                    id = profile.id,
                                    name = profile.name,
                                    dateOfBirth = profile.dateOfBirth.toDateFormat(),
                                    photo = profile.photo,
                                    cpf = profile.cpf,
                                    onClickItem = { profileId ->
                                        onCLickItem(profileId)
                                    },
                                )
                            }
                        }
                    }
                } else {
                    LazyColumn {
                        items(list, key = { it.id }) { profile ->
                            val swipeToDismissBoxState = rememberSwipeToDismissBoxState()

                            LaunchedEffect(swipeToDismissBoxState.currentValue) {
                                if (swipeToDismissBoxState.currentValue === SwipeToDismissBoxValue.EndToStart) {
                                    onDelete(profile)
                                } else if (swipeToDismissBoxState.currentValue === SwipeToDismissBoxValue.StartToEnd) {
                                    onUpdate(profile)
                                }
                            }

                            SwipeToDismissBox(state = swipeToDismissBoxState, backgroundContent = {
                                when (swipeToDismissBoxState.dismissDirection) {
                                    SwipeToDismissBoxValue.StartToEnd -> {
                                        AlterBox(context, profile.active)
                                    }

                                    SwipeToDismissBoxValue.EndToStart -> {
                                        RemoveBox(context)
                                    }

                                    SwipeToDismissBoxValue.Settled -> {}
                                }
                            }, enableDismissFromStartToEnd = true) {
                                PersonalProfileLayout(
                                    id = profile.id,
                                    name = profile.name,
                                    dateOfBirth = profile.dateOfBirth.toDateFormat(),
                                    photo = profile.photo,
                                    cpf = profile.cpf,
                                    onClickItem = { profileId ->
                                        onCLickItem(profileId)
                                    },
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RemoveBox(context: Context) {
    Box(
        modifier =
            Modifier
                .padding(16.dp)
                .background(customRed, RoundedCornerShape(16.dp))
                .fillMaxSize(),
    ) {
        Column(
            modifier =
                Modifier
                    .align(Alignment.CenterEnd)
                    .padding(16.dp),
        ) {
            Text(
                text = context.getString(R.string.swipeToDismissBoxLabelDelete),
                color = Color.White,
                modifier =
                    Modifier
                        .align(Alignment.CenterHorizontally),
            )
            Icon(
                Icons.Default.Delete,
                contentDescription = context.getString(R.string.swipeToDismissBoxIconDescriptionDelete),
                modifier =
                    Modifier
                        .align(Alignment.CenterHorizontally),
                tint = Color.White,
            )
        }
    }
}

@Composable
fun AlterBox(
    context: Context,
    active: Boolean,
) {
    Box(
        modifier =
            Modifier
                .padding(16.dp)
                .background(customYellow, RoundedCornerShape(16.dp))
                .fillMaxSize(),
    ) {
        Column(
            modifier =
                Modifier
                    .align(Alignment.CenterStart)
                    .padding(16.dp),
        ) {
            Text(
                text =
                    if (active) {
                        context.getString(R.string.swipeToDismissBoxLabelInactive)
                    } else {
                        context.getString(R.string.swipeToDismissBoxLabelActivate)
                    },
                color = Color.White,
                modifier =
                    Modifier
                        .align(Alignment.CenterHorizontally),
            )
            Icon(
                Icons.Rounded.ThumbsUpDown,
                contentDescription = context.getString(R.string.swipeToDismissBoxIconDescriptionUpdate),
                modifier =
                    Modifier
                        .align(Alignment.CenterHorizontally),
                tint = Color.White,
            )
        }
    }
}
