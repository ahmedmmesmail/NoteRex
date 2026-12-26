package com.codenytra.amme.noterex.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckBox
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.TextFields
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.rounded.CheckBox
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.TextFields
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.codenytra.amme.noterex.ui.navigation.AppDestinations


@Composable
fun CradleBottomBar(
    currentDestination: AppDestinations,
    onDestinationClick: (AppDestinations) -> Unit,
    onFabClick: () -> Unit,
    modifier: Modifier = Modifier,
    cradleMargin: Dp = 8.dp
) {

    val fabSize = 56.dp
    val fabEndPadding = 24.dp
    val barHeight = 80.dp

    var isExpanded by remember {
        mutableStateOf(false)
    }

    val rotationAngle by animateFloatAsState(
        targetValue = if (isExpanded) 45f else 0f,
        animationSpec = tween(250),
        label = "FabRotation"
    )

    val cradleShape = remember(
        cradleMargin,
        fabSize,
        fabEndPadding
    ) {
        FabCradleShape(
            cradleRadius = fabSize / 2 + cradleMargin,
            centerFromEnd = fabEndPadding + fabSize / 2
        )
    }

    Box(
        modifier = modifier.fillMaxWidth()
    ) {
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(
                    top = fabSize / 2
                )
                .fillMaxWidth(),
            shape = cradleShape,
            color = MaterialTheme.colorScheme.surfaceContainer,
            tonalElevation = 3.dp
        ) {
            Row(
                modifier = Modifier
                    .windowInsetsPadding(NavigationBarDefaults.windowInsets)
                    .height(barHeight)
                    .fillMaxWidth()
                    .padding(end = fabSize + fabEndPadding + cradleMargin),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AppDestinations.entries.forEach { destination ->
                    val selected = destination == currentDestination

                    NavigationBarItem(
                        selected = selected,
                        onClick = { onDestinationClick(destination) },
                        icon = {
                            Icon(
                                imageVector =
                                    if (selected) {
                                        destination.selectedIcon
                                    } else {
                                        destination.icon
                                    },
                                contentDescription = destination.label
                            )
                        },
                        label = { Text(destination.label) }
                    )
                }
            }
        }

        AnimatedVisibility(
            visible = isExpanded,
            enter = fadeIn(animationSpec = tween(200)),
            exit = fadeOut(animationSpec = tween(200))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clickable(
                        indication = null,
                        interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
                    ) { isExpanded = false }
                    .background(
                        MaterialTheme.colorScheme.scrim.copy(
                            alpha = 0.55f
                        )
                    )
            )
        }


        AnimatedVisibility(
            visible = isExpanded,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(
                    end = fabEndPadding,
                    bottom = fabSize + 100.dp
                ),
            enter =
                fadeIn(
                    animationSpec = tween(150)
                ) +
                        slideInVertically(
                            initialOffsetY = { it / 2 },
                            animationSpec = tween(250)
                        ),
            exit =
                fadeOut(
                    animationSpec = tween(120)
                ) +
                        slideOutVertically(
                            targetOffsetY = { it / 2 },
                            animationSpec = tween(200)
                        )
        ) {

            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {


                NoteActionButton(
                    icon = Icons.Rounded.RocketLaunch,
                    text = "Project",
                    onClick = {
                        isExpanded = false
                    }
                )

                NoteActionButton(
                    icon = Icons.Rounded.CheckBox,
                    text = "List",
                    onClick = {
                        isExpanded = false
                    }
                )

                NoteActionButton(
                    icon = Icons.Rounded.TextFields,
                    text = "Note",
                    onClick = {
                        isExpanded = false
                    }
                )
            }
        }

        FloatingActionButton(
            onClick = { isExpanded = !isExpanded },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(
                    end = fabEndPadding,
                    bottom = barHeight - 8.dp
                ),
            shape = CircleShape
        ) {
            AnimatedContent(
                targetState = isExpanded,
                label = "FabIcon"
            ) { expanded ->
                Icon(
                    imageVector = Icons.Rounded.Add,
                    contentDescription =
                        if (expanded) "Close"
                        else "Add",
                    modifier = Modifier.rotate(
                        rotationAngle
                    )
                )
            }
        }
    }
}


@Composable
private fun NoteActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    onClick: () -> Unit
) {
    ExtendedFloatingActionButton(
        onClick = onClick,
        icon = {
            Icon(
                imageVector = icon,
                contentDescription = null
            )
        },
        text = { Text(text) },
        shape = RoundedCornerShape(50),
        containerColor =
            MaterialTheme.colorScheme.primaryContainer,
        contentColor =
            MaterialTheme.colorScheme.onPrimaryContainer
    )
}

private class FabCradleShape(
    private val cradleRadius: Dp,
    private val centerFromEnd: Dp
) : Shape {

    override fun createOutline(
        size: androidx.compose.ui.geometry.Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {

        val radius = with(density) {
            cradleRadius.toPx()
        }
        val fromEnd = with(density) {
            centerFromEnd.toPx()
        }
        val centerX =
            if (layoutDirection == LayoutDirection.Ltr) {
                size.width - fromEnd
            } else {
                fromEnd
            }
        val barPath = Path().apply {
            addRect(
                Rect(
                    0f,
                    0f,
                    size.width,
                    size.height
                )
            )
        }

        val cradlePath = Path().apply {
            addOval(
                Rect(
                    left = centerX - radius,
                    top = -radius,
                    right = centerX + radius,
                    bottom = radius
                )
            )
        }
        val result = Path.combine(
            PathOperation.Difference,
            barPath,
            cradlePath
        )
        return Outline.Generic(result)
    }
}