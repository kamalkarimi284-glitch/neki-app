package com.example.ui.screens

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.FormatListBulleted
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.TextDecrease
import androidx.compose.material.icons.rounded.TextIncrease
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.example.R
import com.example.data.Book
import com.example.data.ReaderSurfaceTheme
import com.example.ui.theme.ClassicalArabicFamily
import com.example.ui.theme.DisplaySerifFamily
import com.example.ui.theme.NightReaderAccent
import com.example.ui.theme.NightReaderBg
import com.example.ui.theme.NightReaderText
import com.example.ui.theme.PaperAccent
import com.example.ui.theme.PaperBg
import com.example.ui.theme.PaperText
import com.example.ui.theme.SepiaAccent
import com.example.ui.theme.SepiaBg
import com.example.ui.theme.SepiaText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookReaderScreen(
    book: Book,
    chapterIndex: Int,
    isSaved: Boolean,
    fontScale: Float,
    surfaceTheme: ReaderSurfaceTheme,
    onBack: () -> Unit,
    onChapterChange: (Int) -> Unit,
    onBookmarkToggle: () -> Unit,
    onAdjustFontScale: (Float) -> Unit,
    onSurfaceThemeChange: (ReaderSurfaceTheme) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val safeIndex = chapterIndex.coerceIn(0, (book.chapters.size - 1).coerceAtLeast(0))
    val chapter = book.chapters[safeIndex]
    val scrollState = rememberScrollState()

    var showChaptersSheet by remember { mutableStateOf(false) }

    LaunchedEffect(safeIndex) {
        scrollState.scrollTo(0)
    }

    val bgColor: Color
    val inkColor: Color
    val accentColor: Color
    val barBgColor: Color
    val mutedColor: Color
    when (surfaceTheme) {
        ReaderSurfaceTheme.PAPER -> {
            bgColor = PaperBg
            inkColor = PaperText
            accentColor = PaperAccent
            barBgColor = Color(0xFFF6F5F0)
            mutedColor = PaperText.copy(alpha = 0.62f)
        }
        ReaderSurfaceTheme.SEPIA -> {
            bgColor = SepiaBg
            inkColor = SepiaText
            accentColor = SepiaAccent
            barBgColor = Color(0xFFECE1CA)
            mutedColor = SepiaText.copy(alpha = 0.68f)
        }
        ReaderSurfaceTheme.NIGHT -> {
            bgColor = NightReaderBg
            inkColor = NightReaderText
            accentColor = NightReaderAccent
            barBgColor = Color(0xFF152520)
            mutedColor = NightReaderText.copy(alpha = 0.65f)
        }
    }

    val view = LocalView.current
    val useDarkStatusIcons = surfaceTheme != ReaderSurfaceTheme.NIGHT
    DisposableEffect(view, useDarkStatusIcons) {
        val window = (view.context as? Activity)?.window
        val controller = window?.let { WindowCompat.getInsetsController(it, view) }
        val previous = controller?.isAppearanceLightStatusBars
        controller?.isAppearanceLightStatusBars = useDarkStatusIcons
        onDispose {
            if (previous != null) {
                controller.isAppearanceLightStatusBars = previous
            }
        }
    }

    val progress = (safeIndex + 1).toFloat() / book.chapters.size.coerceAtLeast(1).toFloat()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = bgColor,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Column {
                            Text(
                                text = book.title,
                                style = MaterialTheme.typography.titleMedium.copy(fontFamily = DisplaySerifFamily),
                                color = inkColor,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "Passage ${safeIndex + 1} of ${book.chapters.size}",
                                style = MaterialTheme.typography.labelSmall,
                                color = mutedColor
                            )
                        }
                    },
                    navigationIcon = {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.testTag("reader_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = stringResource(R.string.cd_back),
                                tint = inkColor
                            )
                        }
                    },
                    actions = {
                        IconButton(
                            onClick = { showChaptersSheet = true },
                            modifier = Modifier.testTag("reader_chapters_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.FormatListBulleted,
                                contentDescription = stringResource(R.string.cd_chapters_list),
                                tint = inkColor
                            )
                        }
                        IconButton(
                            onClick = onBookmarkToggle,
                            modifier = Modifier.testTag("reader_bookmark_button")
                        ) {
                            Icon(
                                imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = stringResource(
                                    if (isSaved) R.string.cd_bookmark_remove else R.string.cd_bookmark_add
                                ),
                                tint = if (isSaved) accentColor else inkColor
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = barBgColor
                    )
                )
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(3.dp),
                    color = accentColor,
                    trackColor = accentColor.copy(alpha = 0.16f)
                )
            }
        },
        bottomBar = {
            Surface(
                color = barBgColor,
                shadowElevation = 6.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Prev / Next Controls
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { onChapterChange(safeIndex - 1) },
                            enabled = safeIndex > 0,
                            modifier = Modifier.testTag("reader_prev_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = stringResource(R.string.cd_prev_chapter),
                                tint = if (safeIndex > 0) accentColor else mutedColor.copy(alpha = 0.35f)
                            )
                        }
                        IconButton(
                            onClick = { onChapterChange(safeIndex + 1) },
                            enabled = safeIndex < book.chapters.size - 1,
                            modifier = Modifier.testTag("reader_next_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = stringResource(R.string.cd_next_chapter),
                                tint = if (safeIndex < book.chapters.size - 1) accentColor else mutedColor.copy(alpha = 0.35f)
                            )
                        }
                    }

                    // Surface Theme Cycle Button
                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = accentColor.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.25f)),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(50.dp))
                            .clickable {
                                val next = when (surfaceTheme) {
                                    ReaderSurfaceTheme.PAPER -> ReaderSurfaceTheme.SEPIA
                                    ReaderSurfaceTheme.SEPIA -> ReaderSurfaceTheme.NIGHT
                                    ReaderSurfaceTheme.NIGHT -> ReaderSurfaceTheme.PAPER
                                }
                                onSurfaceThemeChange(next)
                            }
                            .testTag("reader_theme_toggle")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Palette,
                                contentDescription = stringResource(R.string.cd_reader_theme),
                                tint = accentColor,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = surfaceTheme.label,
                                style = MaterialTheme.typography.labelMedium,
                                color = accentColor
                            )
                        }
                    }

                    // Font Size Controls
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { onAdjustFontScale(-0.1f) },
                            enabled = fontScale > 0.86f,
                            modifier = Modifier.testTag("reader_font_decrease")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.TextDecrease,
                                contentDescription = stringResource(R.string.cd_font_decrease),
                                tint = if (fontScale > 0.86f) inkColor else mutedColor.copy(alpha = 0.35f)
                            )
                        }
                        IconButton(
                            onClick = { onAdjustFontScale(0.1f) },
                            enabled = fontScale < 1.44f,
                            modifier = Modifier.testTag("reader_font_increase")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.TextIncrease,
                                contentDescription = stringResource(R.string.cd_font_increase),
                                tint = if (fontScale < 1.44f) inkColor else mutedColor.copy(alpha = 0.35f)
                            )
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(bgColor),
            contentAlignment = Alignment.TopCenter
        ) {
            AnimatedContent(
                targetState = chapter,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "reader_chapter_transition"
            ) { currentChapter ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp)
                        .verticalScroll(scrollState)
                        .padding(horizontal = 24.dp, vertical = 28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "PASSAGE ${currentChapter.number}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            letterSpacing = 2.sp,
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = accentColor
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = currentChapter.title,
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontSize = (24f * fontScale).sp,
                            lineHeight = (31f * fontScale).sp
                        ),
                        color = inkColor,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = currentChapter.subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = mutedColor,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    // Classical Arabic Header Card
                    Surface(
                        color = accentColor.copy(alpha = 0.08f),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.2f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = currentChapter.arabicHeader,
                            fontFamily = ClassicalArabicFamily,
                            fontSize = (26f * fontScale).sp,
                            lineHeight = (42f * fontScale).sp,
                            color = accentColor,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    currentChapter.bodyParagraphs.forEach { paragraph ->
                        Text(
                            text = paragraph,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontSize = (17f * fontScale).sp,
                                lineHeight = (29f * fontScale).sp
                            ),
                            color = inkColor,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 18.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    HorizontalDivider(color = accentColor.copy(alpha = 0.22f))
                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = currentChapter.referenceNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = mutedColor,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(28.dp))
                }
            }
        }
    }

    if (showChaptersSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { showChaptersSheet = false },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp)
            ) {
                Text(
                    text = stringResource(R.string.contents_heading),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(14.dp))
                book.chapters.forEachIndexed { idx, ch ->
                    val selected = idx == safeIndex
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(
                                if (selected) MaterialTheme.colorScheme.primaryContainer
                                else Color.Transparent
                            )
                            .clickable {
                                onChapterChange(idx)
                                showChaptersSheet = false
                            }
                            .padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = if (selected) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.size(32.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = ch.number.toString(),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (selected) MaterialTheme.colorScheme.onPrimary
                                    else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = ch.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = ch.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        if (selected) {
                            Icon(
                                imageVector = Icons.Rounded.Check,
                                contentDescription = "Current passage",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                }
            }
        }
    }
}
