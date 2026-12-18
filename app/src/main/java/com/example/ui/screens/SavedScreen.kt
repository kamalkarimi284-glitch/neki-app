package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.LibraryUiState
import com.example.ui.components.BookGridCard
import com.example.ui.components.EmptyCollectionState
import com.example.ui.components.SearchBarField

@Composable
fun SavedScreen(
    uiState: LibraryUiState,
    onSearchChange: (String) -> Unit,
    onBookClick: (String) -> Unit,
    onBookmarkToggle: (String) -> Unit,
    onExploreLibrary: () -> Unit,
    modifier: Modifier = Modifier
) {
    val savedBooks = uiState.filteredSavedBooks

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val columnCount = when {
            maxWidth >= 840.dp -> 4
            maxWidth >= 600.dp -> 3
            else -> 2
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(columnCount),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            item(span = { GridItemSpan(columnCount) }) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = stringResource(R.string.saved_books),
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer,
                            shape = RoundedCornerShape(50.dp)
                        ) {
                            Text(
                                text = uiState.savedBookIds.size.toString(),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.your_collection),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (uiState.savedBookIds.isNotEmpty()) {
                item(span = { GridItemSpan(columnCount) }) {
                    SearchBarField(
                        query = uiState.savedSearchQuery,
                        onQueryChange = onSearchChange,
                        placeholder = stringResource(R.string.search_saved_placeholder),
                        testTag = "saved_search_input"
                    )
                }
            }

            if (savedBooks.isEmpty()) {
                item(span = { GridItemSpan(columnCount) }) {
                    if (uiState.savedBookIds.isEmpty()) {
                        EmptyCollectionState(
                            title = stringResource(R.string.empty_saved_title),
                            subtitle = stringResource(R.string.empty_saved_subtitle),
                            actionLabel = stringResource(R.string.explore_library_action),
                            onAction = onExploreLibrary,
                            modifier = Modifier.padding(top = 24.dp)
                        )
                    } else {
                        EmptyCollectionState(
                            title = stringResource(R.string.empty_search_title),
                            subtitle = stringResource(R.string.empty_search_subtitle),
                            actionLabel = stringResource(R.string.clear_filters_action),
                            onAction = { onSearchChange("") }
                        )
                    }
                }
            } else {
                items(items = savedBooks, key = { it.id }) { book ->
                    BookGridCard(
                        book = book,
                        isSaved = true,
                        lastReadChapterIndex = uiState.lastReadChapters[book.id],
                        onCardClick = { onBookClick(book.id) },
                        onBookmarkToggle = { onBookmarkToggle(book.id) }
                    )
                }
            }
        }
    }
}
