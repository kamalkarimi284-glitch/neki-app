package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.LibraryCatalog
import com.example.data.NavTab
import com.example.ui.components.DailyWisdomSheet
import com.example.ui.screens.BookDetailsScreen
import com.example.ui.screens.BookReaderScreen
import com.example.ui.screens.CategoriesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.EmeraldGreen

private data class NavDestinationSpec(
    val tab: NavTab,
    val labelRes: Int,
    val icon: ImageVector,
    val selectedIcon: ImageVector,
    val testTag: String
)

private val navDestinations = listOf(
    NavDestinationSpec(
        tab = NavTab.HOME,
        labelRes = R.string.nav_home,
        icon = Icons.Outlined.Home,
        selectedIcon = Icons.Rounded.Home,
        testTag = "nav_home"
    ),
    NavDestinationSpec(
        tab = NavTab.CATEGORIES,
        labelRes = R.string.nav_categories,
        icon = Icons.Outlined.GridView,
        selectedIcon = Icons.Rounded.GridView,
        testTag = "nav_categories"
    ),
    NavDestinationSpec(
        tab = NavTab.SAVED,
        labelRes = R.string.nav_saved,
        icon = Icons.Outlined.BookmarkBorder,
        selectedIcon = Icons.Rounded.Bookmark,
        testTag = "nav_saved"
    ),
    NavDestinationSpec(
        tab = NavTab.SETTINGS,
        labelRes = R.string.nav_settings,
        icon = Icons.Outlined.Settings,
        selectedIcon = Icons.Rounded.Settings,
        testTag = "nav_settings"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryApp(
    viewModel: LibraryViewModel
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Full-screen Book Reader overlay
    val readingBook = uiState.readingBook
    if (readingBook != null) {
        BookReaderScreen(
            book = readingBook,
            chapterIndex = uiState.readingChapterIndex,
            isSaved = uiState.savedBookIds.contains(readingBook.id),
            fontScale = uiState.readerFontScale,
            surfaceTheme = uiState.readerSurfaceTheme,
            onBack = viewModel::closeBookReader,
            onChapterChange = viewModel::setReaderChapter,
            onBookmarkToggle = { viewModel.toggleBookmark(readingBook.id) },
            onAdjustFontScale = viewModel::adjustReaderFontScale,
            onSurfaceThemeChange = viewModel::setReaderSurfaceTheme
        )
        return
    }

    // Book Details overlay
    val selectedBook = uiState.selectedBook
    if (selectedBook != null) {
        BookDetailsScreen(
            book = selectedBook,
            isSaved = uiState.savedBookIds.contains(selectedBook.id),
            lastReadChapterIndex = uiState.lastReadChapters[selectedBook.id],
            onBack = viewModel::closeBookDetails,
            onBookmarkToggle = { viewModel.toggleBookmark(selectedBook.id) },
            onReadBook = { chapterIdx -> viewModel.openBookReader(selectedBook.id, chapterIdx) }
        )
        return
    }

    // On secondary top-level tabs, pressing Back returns to Home
    if (uiState.selectedTab != NavTab.HOME) {
        BackHandler {
            viewModel.selectTab(NavTab.HOME)
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            topBar = {
                TopAppBar(
                    title = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.MenuBook,
                                contentDescription = stringResource(R.string.cd_app_logo),
                                tint = AntiqueGold,
                                modifier = Modifier.size(24.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = stringResource(R.string.app_name),
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White
                            )
                        }
                    },
                    actions = {
                        IconButton(
                            onClick = viewModel::showDailyWisdom,
                            modifier = Modifier.testTag("daily_wisdom_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = stringResource(R.string.cd_daily_wisdom),
                                tint = AntiqueGold
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = EmeraldGreen,
                        titleContentColor = Color.White,
                        actionIconContentColor = AntiqueGold
                    )
                )
            },
            bottomBar = {
                if (!useNavigationRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 4.dp
                    ) {
                        navDestinations.forEach { dest ->
                            val selected = uiState.selectedTab == dest.tab
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.icon,
                                        contentDescription = stringResource(dest.labelRes)
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(dest.labelRes),
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = AntiqueGold.copy(alpha = 0.24f),
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavigationRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                        modifier = Modifier.fillMaxHeight()
                    ) {
                        Spacer(modifier = Modifier.weight(0.2f))
                        navDestinations.forEach { dest ->
                            val selected = uiState.selectedTab == dest.tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.icon,
                                        contentDescription = stringResource(dest.labelRes)
                                    )
                                },
                                label = {
                                    Text(
                                        text = stringResource(dest.labelRes),
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = AntiqueGold.copy(alpha = 0.24f),
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }

                AnimatedContent(
                    targetState = uiState.selectedTab,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "tab_content_transition",
                    modifier = Modifier.weight(1f)
                ) { tab ->
                    when (tab) {
                        NavTab.HOME -> HomeScreen(
                            uiState = uiState,
                            onSearchChange = viewModel::updateSearchQuery,
                            onSelectCategory = viewModel::selectCategory,
                            onResetFilters = viewModel::resetFilters,
                            onBookClick = viewModel::openBookDetails,
                            onBookmarkToggle = viewModel::toggleBookmark
                        )
                        NavTab.CATEGORIES -> CategoriesScreen(
                            onSelectCategory = viewModel::selectCategoryAndOpenHome
                        )
                        NavTab.SAVED -> SavedScreen(
                            uiState = uiState,
                            onSearchChange = viewModel::updateSavedSearchQuery,
                            onBookClick = viewModel::openBookDetails,
                            onBookmarkToggle = viewModel::toggleBookmark,
                            onExploreLibrary = { viewModel.selectTab(NavTab.HOME) }
                        )
                        NavTab.SETTINGS -> SettingsScreen(
                            uiState = uiState,
                            onThemeModeChange = viewModel::setThemeMode,
                            onLanguageChange = viewModel::setPreferredLanguage,
                            onFontScaleChange = viewModel::setReaderFontScale,
                            onClearSavedBooks = viewModel::clearAllSavedBooks
                        )
                    }
                }
            }
        }
    }

    if (uiState.showDailyWisdomSheet) {
        val wisdom = LibraryCatalog.dailyWisdomList[uiState.dailyWisdomIndex]
        DailyWisdomSheet(
            wisdom = wisdom,
            onNext = viewModel::nextDailyWisdom,
            onDismiss = viewModel::dismissDailyWisdom
        )
    }
}
