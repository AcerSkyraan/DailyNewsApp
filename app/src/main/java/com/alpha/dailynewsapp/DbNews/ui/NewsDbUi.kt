package com.alpha.dailynewsapp.DbNews.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.DismissDirection
import androidx.compose.material.DismissValue
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.SwipeToDismiss
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.rememberDismissState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.SubcomposeAsyncImage
import coil.compose.SubcomposeAsyncImageContent
import com.alpha.dailynewsapp.AppNavigation.LocalNavigator
import com.alpha.dailynewsapp.AppNavigation.Screen
import com.alpha.dailynewsapp.Database.NewsDb.data.SavedItem
import com.alpha.dailynewsapp.Database.NewsDb.di.SavedViewModel
import com.alpha.dailynewsapp.Home.di.HomeFeedItem
import com.alpha.dailynewsapp.rememberNotchHeightDp
import com.alpha.dailynewsapp.shrinkClickable
import org.koin.compose.viewmodel.koinViewModel

// ─── Color Palette ───────────────────────────────────────────────────────────
private val DarkBg = Color(0xFFF5F7FA)
private val CardBg = Color(0xFFFFFFFF)
private val CardBgAlt = Color(0xFFECEEF2)
private val AccentGold = Color(0xFF1A1A2E)
private val AccentGoldDim = Color(0xFF6B7280)
private val TextPrimary = Color(0xFF1A1A2E)
private val TextSecondary = Color(0xFF6B7280)
private val TextTertiary = Color(0xFF9CA3AF)
private val DeleteRed = Color(0xFFE05555)
private val SearchBg = Color(0xFFECEEF2)
private val ChipSelected = Color(0xFF1A1A2E)
private val ChipUnselected = Color(0xFFECEEF2)
private val ChipTextSelected = Color(0xFFFFFFFF)
private val ChipTextUnselected = Color(0xFF6B7280)


// ─── Utility: String → HomeFeedItem.Type ────────────────────────────────────
private fun stringToType(type: String): HomeFeedItem.Type = when (type.uppercase()) {
    "ARTICLE" -> HomeFeedItem.Type.ARTICLE
    "BLOG"    -> HomeFeedItem.Type.BLOG
    "REPORT"  -> HomeFeedItem.Type.REPORT
    else      -> HomeFeedItem.Type.ARTICLE // safe fallback
}

private fun typeBadgeColor(type: String): Color = when (type.uppercase()) {
    "ARTICLE" -> Color(0xFF3A7BD5)
    "BLOG"    -> Color(0xFF44B89C)
    "REPORT"  -> Color(0xFFE8915D)
    else      -> AccentGoldDim
}


// ─── Main Screen ─────────────────────────────────────────────────────────────
@Composable
fun SavedItemsScreen(viewModel: SavedViewModel = koinViewModel()) {
    val navigator = LocalNavigator.current
    val state by viewModel.uiState.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    var selectedTab by remember { mutableStateOf<String?>(null) } // null = All

    val tabs = listOf("All", "ARTICLE", "BLOG", "REPORT")

    LaunchedEffect(Unit) {
        viewModel.loadSaved()
    }

    LaunchedEffect(searchQuery, selectedTab) {
        viewModel.updateSearch(searchQuery, type = selectedTab)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            SavedHeader(onBack = { navigator.pop() })

            SavedSearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it }
            )

            Spacer(modifier = Modifier.height(14.dp))

            SavedTabChips(
                tabs = tabs,
                selectedTab = selectedTab,
                onTabSelect = { tab ->
                    selectedTab = if (tab == "All") null else tab
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ─── Content ─────────────────────────────────────────────────────
            Box(modifier = Modifier.fillMaxSize()) {
                if (state.isLoading) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = AccentGold)
                    }
                } else if (state.items.isEmpty()) {
                    SavedEmptyState()
                } else {
                    SavedList(
                        items = state.items,
                        onDelete = { item -> viewModel.toggleSave(item) },
                        onItemClick = { item ->
                            // ✅ Navigate to DetailsScreen with a single-item list
                            navigator.navigate(
                                Screen.DetailsScreen(
                                    ids = listOf(item.id),
                                    types = listOf(stringToType(item.type)),
                                    startIndex = 0
                                    // navKey auto-generates via default value
                                )
                            )
                        }
                    )
                }
            }
        }
    }
}


// ─── Header ──────────────────────────────────────────────────────────────────
@Composable
private fun SavedHeader(onBack: () -> Unit) {
    val notch = rememberNotchHeightDp().value

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = notch, start = 8.dp, end = 16.dp, bottom = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(onClick = onBack) {
            Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = TextPrimary)
        }

        Spacer(modifier = Modifier.width(4.dp))

        Column {
            Text(
                text = "Saved",
                color = TextPrimary,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.3).sp
            )
            Text(
                text = "Your bookmarked collection",
                color = TextTertiary,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}


// ─── Search Bar ──────────────────────────────────────────────────────────────
@Composable
private fun SavedSearchBar(query: String, onQueryChange: (String) -> Unit) {
    val focusRequester = remember { FocusRequester() }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(44.dp)
            .background(SearchBg, RoundedCornerShape(14.dp))
            .clip(RoundedCornerShape(14.dp)),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            Icons.Default.Search,
            contentDescription = null,
            tint = TextTertiary,
            modifier = Modifier.padding(start = 14.dp).size(18.dp)
        )

        Spacer(modifier = Modifier.width(10.dp))

        BasicTextField(
            value = query,
            onValueChange = onQueryChange,
            singleLine = true,
            textStyle = androidx.compose.ui.text.TextStyle(
                color = TextPrimary,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            ),
            decorationBox = { innerTextField ->
                Box(modifier = Modifier.fillMaxWidth()) {
                    if (query.isEmpty()) {
                        Text(
                            "Search saved items...",
                            color = TextTertiary,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    innerTextField()
                }
            },
            modifier = Modifier
                .weight(1f)
                .focusRequester(focusRequester)
        )

        AnimatedVisibility(
            visible = query.isNotEmpty(),
            enter = fadeIn(tween(150)),
            exit = fadeOut(tween(150))
        ) {
            IconButton(
                onClick = { onQueryChange("") },
                modifier = Modifier.size(32.dp)
            ) {
                Icon(Icons.Default.Close, contentDescription = "Clear", tint = TextTertiary, modifier = Modifier.size(16.dp))
            }
        }

        if (query.isEmpty()) Spacer(modifier = Modifier.width(14.dp))
    }
}


// ─── Tab Chips ───────────────────────────────────────────────────────────────
@Composable
private fun SavedTabChips(
    tabs: List<String>,
    selectedTab: String?,
    onTabSelect: (String) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        tabs.forEach { tab ->
            val isSelected = if (tab == "All") selectedTab == null else selectedTab == tab

            FilterChip(
                selected = isSelected,
                onClick = { onTabSelect(tab) },
                label = {
                    Text(
                        text = tab.lowercase().replaceFirstChar { it.uppercase() },
                        fontSize = 12.sp,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        color = if (isSelected) ChipTextSelected else ChipTextUnselected
                    )
                },
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = ChipUnselected,
                    labelColor = ChipTextUnselected,
                    selectedContainerColor = ChipSelected,
                    selectedLabelColor = ChipTextSelected
                ),
                border = null,
                modifier = Modifier.height(34.dp)
            )
        }
    }
}


// ─── Empty State ─────────────────────────────────────────────────────────────
@Composable
private fun SavedEmptyState() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .background(CardBg, shape = RoundedCornerShape(50.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.BookmarkBorder,
                contentDescription = null,
                tint = AccentGoldDim,
                modifier = Modifier.size(32.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Nothing saved yet",
            color = TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Bookmark articles to read them later",
            color = TextTertiary,
            fontSize = 13.sp,
            fontWeight = FontWeight.Medium
        )
    }
}


// ─── Saved List ──────────────────────────────────────────────────────────────
@Composable
private fun SavedList(
    items: List<SavedItem>,
    onDelete: (SavedItem) -> Unit,
    onItemClick: (SavedItem) -> Unit          // ✅ new callback
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(items, key = { it.id }) { item ->
            AnimatedVisibility(
                visible = true,
                enter = fadeIn(tween(300)) + slideInVertically(tween(300)) { it / 3 }
            ) {
                SavedItemCard(
                    item = item,
                    onDelete = { onDelete(item) },
                    onItemClick = { onItemClick(item) }   // ✅ passed down
                )
            }
        }

        item { Spacer(modifier = Modifier.height(24.dp)) }
    }
}


// ─── Saved Item Card (swipeable + tappable) ─────────────────────────────────
@OptIn(ExperimentalMaterialApi::class)
@Composable
private fun SavedItemCard(
    item: SavedItem,
    onDelete: () -> Unit,
    onItemClick: () -> Unit                   // ✅ new callback
) {
    val dismissState = rememberDismissState(
        confirmStateChange = { dismissValue ->
            if (dismissValue == DismissValue.DismissedToStart || dismissValue == DismissValue.DismissedToEnd) {
                onDelete()
                true
            } else false
        }
    )

    SwipeToDismiss(
        state = dismissState,
        directions = setOf(DismissDirection.StartToEnd, DismissDirection.EndToStart),
        background = {
            val progress = dismissState.progress.fraction
            val direction = dismissState.dismissDirection

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .shadow(4.dp, RoundedCornerShape(16.dp))
                    .background(
                        color = DeleteRed.copy(alpha = (0.4f + progress * 0.6f).coerceAtMost(1f)),
                        shape = RoundedCornerShape(16.dp)
                    )
                    .padding(horizontal = 20.dp),
                contentAlignment = if (direction == DismissDirection.StartToEnd) Alignment.CenterStart else Alignment.CenterEnd
            ) {
                Text(
                    text = "Delete",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.5.sp
                )
            }
        },
        dismissContent = {
            // ✅ shrinkClickable wraps the entire card for tap → navigate
            SavedCardContent(
                item = item,
                onClick = onItemClick
            )
        }
    )
}


// ─── Card Content ────────────────────────────────────────────────────────────
@Composable
private fun SavedCardContent(item: SavedItem, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(3.dp, RoundedCornerShape(16.dp))
            .background(CardBg, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .shrinkClickable { onClick() }     // ✅ tap to navigate
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // ─── Thumbnail ───────────────────────────────────────────────────────
        if (item.imageUrl?.isNotEmpty() == true) {
            SubcomposeAsyncImage(
                model = item.imageUrl,
                contentDescription = item.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(10.dp))
            ) {
                val state = painter.state
                if (state is coil.compose.AsyncImagePainter.State.Loading ||
                    state is coil.compose.AsyncImagePainter.State.Error
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(CardBgAlt, RoundedCornerShape(10.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.BookmarkBorder,
                            contentDescription = null,
                            tint = TextTertiary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                } else {
                    SubcomposeAsyncImageContent()
                }
            }
        } else {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .background(CardBgAlt, RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.BookmarkBorder,
                    contentDescription = null,
                    tint = TextTertiary,
                    modifier = Modifier.size(22.dp)
                )
            }
        }

        Spacer(modifier = Modifier.width(14.dp))

        // ─── Text Content ────────────────────────────────────────────────────
        Column(modifier = Modifier.weight(1f)) {

            // Type badge
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .background(
                            color = typeBadgeColor(item.type),
                            shape = RoundedCornerShape(6.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = item.type.lowercase().replaceFirstChar { it.uppercase() },
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.SemiBold,
                        letterSpacing = 0.4.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = item.title,
                color = TextPrimary,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 18.sp
            )

            Spacer(modifier = Modifier.height(4.dp))

            if (item.summary?.isNotEmpty() == true) {
                Text(
                    text = item.summary,
                    color = TextSecondary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    lineHeight = 16.sp
                )
            }
        }
    }
}