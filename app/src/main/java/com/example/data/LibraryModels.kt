package com.example.data

import androidx.compose.ui.graphics.vector.ImageVector

enum class BookIconType {
    MENU_BOOK,
    AUTO_STORIES,
    HISTORY_EDU,
    FAVORITE,
    LIGHTBULB,
    BALANCE
}

data class BookChapter(
    val number: Int,
    val title: String,
    val subtitle: String,
    val arabicHeader: String,
    val bodyParagraphs: List<String>,
    val referenceNote: String
)

data class Book(
    val id: String,
    val title: String,
    val author: String,
    val category: String,
    val language: String,
    val iconType: BookIconType,
    val description: String,
    val editionNote: String,
    val chapters: List<BookChapter>,
    val accentStyle: Int = 0
)

data class CategoryInfo(
    val name: String,
    val subtitle: String,
    val iconType: BookIconType
)

data class DailyWisdom(
    val arabic: String,
    val translation: String,
    val source: String,
    val reflection: String
)

enum class AppThemeMode(val label: String) {
    SYSTEM("System"),
    LIGHT("Light"),
    DARK("Dark")
}

enum class ReaderSurfaceTheme(val label: String) {
    PAPER("Ivory"),
    SEPIA("Sepia"),
    NIGHT("Night")
}

enum class NavTab(val label: String) {
    HOME("Home"),
    CATEGORIES("Categories"),
    SAVED("Saved"),
    SETTINGS("Settings")
}
