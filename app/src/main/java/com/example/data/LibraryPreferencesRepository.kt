package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.libraryDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "free_shia_library_prefs"
)

data class StoredPreferences(
    val savedBookIds: Set<String> = emptySet(),
    val themeMode: AppThemeMode = AppThemeMode.LIGHT,
    val preferredLanguage: String = "All",
    val readerFontScale: Float = 1.0f,
    val readerSurfaceTheme: ReaderSurfaceTheme = ReaderSurfaceTheme.PAPER,
    val lastReadChapters: Map<String, Int> = emptyMap()
)

class LibraryPreferencesRepository(private val context: Context) {

    private object Keys {
        val SAVED_BOOK_IDS = stringSetPreferencesKey("saved_book_ids")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val PREFERRED_LANGUAGE = stringPreferencesKey("preferred_language")
        val READER_FONT_SCALE = floatPreferencesKey("reader_font_scale")
        val READER_SURFACE_THEME = stringPreferencesKey("reader_surface_theme")
        val LAST_READ_CHAPTERS = stringPreferencesKey("last_read_chapters")
    }

    val preferencesFlow: Flow<StoredPreferences> = context.libraryDataStore.data.map { prefs ->
        val savedIds = prefs[Keys.SAVED_BOOK_IDS] ?: emptySet()
        val themeName = prefs[Keys.THEME_MODE] ?: AppThemeMode.LIGHT.name
        val themeMode = AppThemeMode.entries.firstOrNull { it.name == themeName } ?: AppThemeMode.LIGHT
        val preferredLanguage = prefs[Keys.PREFERRED_LANGUAGE] ?: "All"
        val readerFontScale = (prefs[Keys.READER_FONT_SCALE] ?: 1.0f).coerceIn(0.85f, 1.45f)
        val surfaceName = prefs[Keys.READER_SURFACE_THEME] ?: ReaderSurfaceTheme.PAPER.name
        val readerSurfaceTheme = ReaderSurfaceTheme.entries.firstOrNull { it.name == surfaceName }
            ?: ReaderSurfaceTheme.PAPER
        val lastReadRaw = prefs[Keys.LAST_READ_CHAPTERS] ?: ""
        val lastReadMap = parseLastReadChapters(lastReadRaw)

        StoredPreferences(
            savedBookIds = savedIds,
            themeMode = themeMode,
            preferredLanguage = preferredLanguage,
            readerFontScale = readerFontScale,
            readerSurfaceTheme = readerSurfaceTheme,
            lastReadChapters = lastReadMap
        )
    }

    suspend fun toggleBookmark(bookId: String) {
        context.libraryDataStore.edit { prefs ->
            val current = (prefs[Keys.SAVED_BOOK_IDS] ?: emptySet()).toMutableSet()
            if (!current.add(bookId)) {
                current.remove(bookId)
            }
            prefs[Keys.SAVED_BOOK_IDS] = current
        }
    }

    suspend fun setThemeMode(mode: AppThemeMode) {
        context.libraryDataStore.edit { prefs ->
            prefs[Keys.THEME_MODE] = mode.name
        }
    }

    suspend fun setPreferredLanguage(language: String) {
        context.libraryDataStore.edit { prefs ->
            prefs[Keys.PREFERRED_LANGUAGE] = language
        }
    }

    suspend fun setReaderFontScale(scale: Float) {
        context.libraryDataStore.edit { prefs ->
            prefs[Keys.READER_FONT_SCALE] = scale.coerceIn(0.85f, 1.45f)
        }
    }

    suspend fun setReaderSurfaceTheme(surfaceTheme: ReaderSurfaceTheme) {
        context.libraryDataStore.edit { prefs ->
            prefs[Keys.READER_SURFACE_THEME] = surfaceTheme.name
        }
    }

    suspend fun setLastReadChapter(bookId: String, chapterIndex: Int) {
        context.libraryDataStore.edit { prefs ->
            val map = parseLastReadChapters(prefs[Keys.LAST_READ_CHAPTERS] ?: "").toMutableMap()
            map[bookId] = chapterIndex
            prefs[Keys.LAST_READ_CHAPTERS] = map.entries.joinToString(",") { "${it.key}:${it.value}" }
        }
    }

    suspend fun clearAllSavedBooks() {
        context.libraryDataStore.edit { prefs ->
            prefs[Keys.SAVED_BOOK_IDS] = emptySet()
        }
    }

    private fun parseLastReadChapters(raw: String): Map<String, Int> {
        if (raw.isBlank()) return emptyMap()
        return raw.split(",")
            .mapNotNull { entry ->
                val parts = entry.split(":")
                if (parts.size == 2) {
                    val idx = parts[1].toIntOrNull()
                    if (idx != null) parts[0] to idx else null
                } else null
            }
            .toMap()
    }
}
