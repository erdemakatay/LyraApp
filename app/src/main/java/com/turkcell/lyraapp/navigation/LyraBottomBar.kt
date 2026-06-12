package com.turkcell.lyraapp.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.turkcell.lyraapp.ui.icons.LyraIcons
import com.turkcell.lyraapp.ui.theme.LyraAppTheme

enum class LyraBottomBarTab(
    val destination: LyraDestination,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
) {
    Home(LyraDestination.Home, "Ana sayfa", LyraIcons.Home, LyraIcons.HomeOutlined),
    Search(LyraDestination.Search, "Ara", LyraIcons.Search, LyraIcons.Search),
    Library(LyraDestination.Library, "Kütüphane", LyraIcons.LibraryMusic, LyraIcons.LibraryMusicOutlined),
    Favorites(LyraDestination.Favorites, "Favoriler", LyraIcons.Favorite, LyraIcons.FavoriteOutlined),
    Profile(LyraDestination.Profile, "Profil", LyraIcons.Person, LyraIcons.PersonOutlined),
}

fun isTopLevelRoute(route: String?): Boolean =
    LyraBottomBarTab.entries.any { it.destination.route == route }

@Composable
fun LyraBottomBar(
    currentRoute: String?,
    onTabSelected: (LyraDestination) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.surfaceContainer,
        shadowElevation = 8.dp,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .windowInsetsPadding(WindowInsets.navigationBars)
                .height(80.dp)
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            LyraBottomBarTab.entries.forEach { tab ->
                val selected = currentRoute == tab.destination.route
                LyraBottomNavigationItem(
                    tab = tab,
                    selected = selected,
                    onClick = { onTabSelected(tab.destination) }
                )
            }
        }
    }
}

@Composable
private fun LyraBottomNavigationItem(
    tab: LyraBottomBarTab,
    selected: Boolean,
    onClick: () -> Unit,
) {
    val backgroundColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "backgroundColor"
    )

    val contentColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "contentColor"
    )

    Box(
        modifier = Modifier
            .clip(CircleShape)
            .background(backgroundColor)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 16.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                contentDescription = tab.label,
                tint = contentColor
            )
            AnimatedVisibility(visible = selected) {
                Text(
                    text = tab.label,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = contentColor
                )
            }
        }
    }
}

@Preview(name = "BottomBar - Dark", showBackground = true)
@Composable
private fun LyraBottomBarDarkPreview() {
    LyraAppTheme(darkTheme = true) {
        LyraBottomBar(
            currentRoute = LyraDestination.Home.route,
            onTabSelected = {},
        )
    }
}

@Preview(name = "BottomBar - Light", showBackground = true)
@Composable
private fun LyraBottomBarLightPreview() {
    LyraAppTheme(darkTheme = false) {
        LyraBottomBar(
            currentRoute = LyraDestination.Search.route,
            onTabSelected = {},
        )
    }
}
