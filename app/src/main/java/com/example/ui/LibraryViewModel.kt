package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.AppThemeMode
import com.example.data.Book
import com.example.data.LibraryCatalog
import com.example.data.LibraryPreferencesRepository
import com.example.data.NavTab
import com.example.data.ReaderSurfaceTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LibraryUiState(
    val selectedTab: NavTab = NavTab.HOME,
    val searchQuery: String = "",
    val savedSearchQuery: String = "",
    val selectedCategory: String = "All",
    val selectedBookId: String? = null,
    val readingBookId: String? = null,
    val readingChapterIndex: Int = 0,
    val showDailyWisdomSheet: Boolean = false,
    val dailyWisdomIndex: Int = 0,
    val savedBookIds: Set<String> = emptySet(),
    val themeMode: AppThemeMode = AppThemeMode.LIGHT,
    val preferredLanguage: String = "All",
    val readerFontScale: Float = 1.0f,
    val readerSurfaceTheme: ReaderSurfaceTheme = ReaderSurfaceTheme.PAPER,
    val lastReadChapters: Map<String, Int> = emptyMap()
) {
    val allBooks: List<Book> get() = LibraryCatalog.books

    val filteredHomeBooks: List<Book>
        get() = LibraryCatalog.books.filter { book ->
            val q = searchQuery.trim().lowercase()
            val matchesSearch = q.isEmpty() ||
                book.title.lowercase().contains(q) ||
                book.author.lowercase().contains(q) ||
                book.category.lowercase().contains(q)
            val matchesCategory = selectedCategory == "All" || book.category == selectedCategory
            val matchesLanguage = preferredLanguage == "All" || book.language.equals(preferredLanguage, ignoreCase = true)
            matchesSearch && matchesCategory && matchesLanguage
        }

    val filteredSavedBooks: List<Book>
        get() = LibraryCatalog.books.filter { book ->
            if (!savedBookIds.contains(book.id)) return@filter false
            val q = savedSearchQuery.trim().lowercase()
            q.isEmpty() ||
                book.title.lowercase().contains(q) ||
                book.author.lowercase().contains(q) ||
                book.category.lowercase().contains(q)
        }

    val selectedBook: Book?
        get() = selectedBookId?.let { LibraryCatalog.bookById(it) }

    val readingBook: Book?
        get() = readingBookId?.let { LibraryCatalog.bookById(it) }
}

class LibraryViewModel(
    private val preferencesRepository: LibraryPreferencesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LibraryUiState())
    val uiState: StateFlow<LibraryUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            preferencesRepository.preferencesFlow.collect { stored ->
                _uiState.update { current ->
                    current.copy(
                        savedBookIds = stored.savedBookIds,
                        themeMode = stored.themeMode,
                        preferredLanguage = stored.preferredLanguage,
                        readerFontScale = stored.readerFontScale,
                        readerSurfaceTheme = stored.readerSurfaceTheme,
                        lastReadChapters = stored.lastReadChapters
                    )
                }
            }
        }
    }

    fun selectTab(tab: NavTab) {
        _uiState.update {
            it.copy(
                selectedTab = tab,
                selectedBookId = null,
                readingBookId = null
            )
        }
    }

    fun selectCategoryAndOpenHome(category: String) {
        _uiState.update {
            it.copy(
                selectedCategory = category,
                selectedTab = NavTab.HOME,
                searchQuery = ""
            )
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun updateSavedSearchQuery(query: String) {
        _uiState.update { it.copy(savedSearchQuery = query) }
    }

    fun selectCategory(category: String) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun resetFilters() {
        _uiState.update {
            it.copy(
                searchQuery = "",
                selectedCategory = "All"
            )
        }
        viewModelScope.launch {
            preferencesRepository.setPreferredLanguage("All")
        }
    }

    fun openBookDetails(bookId: String) {
        _uiState.update {
            it.copy(selectedBookId = bookId, readingBookId = null)
        }
    }

    fun closeBookDetails() {
        _uiState.update { it.copy(selectedBookId = null) }
    }

    fun openBookReader(bookId: String, chapterIndex: Int? = null) {
        val book = LibraryCatalog.bookById(bookId) ?: return
        val savedChapter = _uiState.value.lastReadChapters[bookId] ?: 0
        val resolvedIndex = (chapterIndex ?: savedChapter).coerceIn(0, (book.chapters.size - 1).coerceAtLeast(0))
        _uiState.update {
            it.copy(
                readingBookId = bookId,
                readingChapterIndex = resolvedIndex
            )
        }
        viewModelScope.launch {
            preferencesRepository.setLastReadChapter(bookId, resolvedIndex)
        }
    }

    fun closeBookReader() {
        _uiState.update { it.copy(readingBookId = null) }
    }

    fun setReaderChapter(chapterIndex: Int) {
        val book = _uiState.value.readingBook ?: return
        val clamped = chapterIndex.coerceIn(0, (book.chapters.size - 1).coerceAtLeast(0))
        _uiState.update { it.copy(readingChapterIndex = clamped) }
        viewModelScope.launch {
            preferencesRepository.setLastReadChapter(book.id, clamped)
        }
    }

    fun toggleBookmark(bookId: String) {
        viewModelScope.launch {
            preferencesRepository.toggleBookmark(bookId)
        }
    }

    fun setThemeMode(mode: AppThemeMode) {
        viewModelScope.launch {
            preferencesRepository.setThemeMode(mode)
        }
    }

    fun setPreferredLanguage(language: String) {
        viewModelScope.launch {
            preferencesRepository.setPreferredLanguage(language)
        }
    }

    fun adjustReaderFontScale(delta: Float) {
        val next = (_uiState.value.readerFontScale + delta).coerceIn(0.85f, 1.45f)
        viewModelScope.launch {
            preferencesRepository.setReaderFontScale(next)
        }
    }

    fun setReaderFontScale(scale: Float) {
        viewModelScope.launch {
            preferencesRepository.setReaderFontScale(scale)
        }
    }

    fun setReaderSurfaceTheme(surfaceTheme: ReaderSurfaceTheme) {
        viewModelScope.launch {
            preferencesRepository.setReaderSurfaceTheme(surfaceTheme)
        }
    }

    fun showDailyWisdom() {
        _uiState.update { it.copy(showDailyWisdomSheet = true) }
    }

    fun dismissDailyWisdom() {
        _uiState.update { it.copy(showDailyWisdomSheet = false) }
    }

    fun nextDailyWisdom() {
        _uiState.update {
            it.copy(
                dailyWisdomIndex = (it.dailyWisdomIndex + 1) % LibraryCatalog.dailyWisdomList.size
            )
        }
    }

    fun clearAllSavedBooks() {
        viewModelScope.launch {
            preferencesRepository.clearAllSavedBooks()
        }
    }

    class Factory(
        private val preferencesRepository: LibraryPreferencesRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return LibraryViewModel(preferencesRepository) as T
        }
    }
}
