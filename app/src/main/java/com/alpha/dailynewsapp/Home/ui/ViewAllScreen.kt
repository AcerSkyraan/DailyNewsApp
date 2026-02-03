package com.alpha.dailynewsapp.Home.ui

import android.service.autofill.OnClickAction
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import coil.compose.SubcomposeAsyncImageContent
import com.alpha.dailynewsapp.AppNavigation.LocalNavigator
import com.alpha.dailynewsapp.AppNavigation.Screen
import com.alpha.dailynewsapp.Articles.ui.ArticlesEmptyState
import com.alpha.dailynewsapp.Articles.ui.ArticlesLoadingState
import com.alpha.dailynewsapp.Articles.ui.ArticlesNoSearchResults
import com.alpha.dailynewsapp.ContainerIcon
import com.alpha.dailynewsapp.Home.di.HomeFeedItem
import com.alpha.dailynewsapp.Home.di.HomeViewModel
import com.alpha.dailynewsapp.NetworkStatus
import com.alpha.dailynewsapp.ids
import com.alpha.dailynewsapp.imageUrl
import com.alpha.dailynewsapp.rememberNetworkStatus
import com.alpha.dailynewsapp.rememberNotchHeightDp
import com.alpha.dailynewsapp.shrinkClickable
import com.alpha.dailynewsapp.subtitle
import com.alpha.dailynewsapp.title
import com.alpha.dailynewsapp.type
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun ViewAllTopAppBar(
    query: String,
    onQueryChange: (String) -> Unit
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = { Text("Search articles, blogs, reports") },
        shape = RoundedCornerShape(24.dp),
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true
    )
}

@Composable
fun ViewAllResultList(
    items: List<HomeFeedItem>,
    isLoading: Boolean,
    isPaging: Boolean,
    onLoadMore: () -> Unit
) {
    val navigator = LocalNavigator.current

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (items.isEmpty() && isLoading) {
            item {
                Box(
                    modifier = Modifier
                        .fillParentMaxWidth()
                        .fillParentMaxHeight()
                    , contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
        }
        else {
            itemsIndexed(items) { index , item ->
                RecommendationCardVA(
                    title = item.title(),
                    subtitle = item.subtitle(),
                    imageUrl = item.imageUrl() ?:"",
                    onClickAction = {
                        navigator.navigate(Screen.DetailsScreen(
                            ids = items.map { it.ids() },
                            types = items.map { it.type() },
                            startIndex = index
                        ))
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // --- Pagination Trigger ---
            item {
                LaunchedEffect(items.size) {
                    if (items.isNotEmpty()) onLoadMore()
                }
            }

            // --- Pagination Loader ---
            if (isPaging) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            strokeWidth = 2.dp,
                            modifier = Modifier.height(24.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ViewAllScreen(viewModel: HomeViewModel = koinViewModel()) {
    val navigator = LocalNavigator.current
    val state by viewModel.uiState.collectAsState()
    val network by rememberNetworkStatus() // Track network status

    var selectedCategory by remember { mutableStateOf<String?>(null) }

    // Initial load
    LaunchedEffect(Unit) {
        if (state.recommendations.isEmpty()) {
            viewModel.loadHome(isViewAll = true)
        }
    }

    Column(
        modifier = Modifier
            .padding(top = rememberNotchHeightDp().value)
            .fillMaxSize()
            .padding(horizontal = 12.dp)
    ) {
        Spacer(modifier = Modifier.padding(12.dp))

        // --- Back Button ---
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.CenterStart
        ) {
            ContainerIcon(
                icon = Icons.Default.ArrowBack,
                onClickAction = { navigator.pop() }
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // --- Title ---
        Text(
            text = "Discover",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "Search articles, blogs & reports",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- Search Bar ---
        ViewAllTopAppBar(
            query = state.searchQuery.orEmpty(),
            onQueryChange = { query ->
                viewModel.loadHome(
                    isViewAll = true,
                    search = query
                )
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- Categories ---
        ViewAllContent(
            selectedCategory = selectedCategory,
            onCategorySelect = { category ->
                val newCategory = if (selectedCategory == category) null else category
                selectedCategory = newCategory
                viewModel.loadHome(
                    isViewAll = true,
                    search = newCategory
                )
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- Main Content ---
        when {
            network == NetworkStatus.Offline -> {
                // Show offline UI
                ArticlesEmptyState(onRetry = { viewModel.loadHome(isViewAll = true) })
            }

            state.isLoading && state.recommendations.isEmpty() -> {
                // Show loading UI
                ArticlesLoadingState()
            }

            state.recommendations.isEmpty() && !state.isLoading -> {
                if (!state.searchQuery.isNullOrEmpty()) {
                    ArticlesNoSearchResults(searchQuery = state.searchQuery.orEmpty())
                } else {
                    ArticlesEmptyState(onRetry = { viewModel.loadHome(isViewAll = true) })
                }
            }

            else -> {
                ViewAllResultList(
                    items = state.recommendations,
                    isLoading = state.isLoading,
                    isPaging = state.isPaginating,
                    onLoadMore = {
                        viewModel.loadHome(
                            isViewAll = true,
                            search = state.searchQuery,
                            loadMore = true
                        )
                    }
                )
            }
        }
    }
}


@Composable
fun ViewAllContent(
    selectedCategory: String?,
    onCategorySelect: (String) -> Unit
) {
    val categories = listOf("All", "Launches", "Missions", "SpaceX", "Science", "Events")

    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(categories) { category ->
            val isSelected = if (category == "All") selectedCategory == null else selectedCategory == category

            FakeCategoryChip(
                title = category,
                isSelected = isSelected,
                onSelected = {
                    // "All" clears the filter
                    if (category == "All") onCategorySelect(null.toString())
                    else onCategorySelect(category)
                }
            )
        }
    }
}

@Composable
fun FakeCategoryChip(
    title: String,
    isSelected: Boolean,
    onSelected: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        tonalElevation = if (isSelected) 4.dp else 2.dp,
        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            1.dp,
            if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        ),
        onClick = onSelected
    ) {
        Text(
            text = title,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            style = MaterialTheme.typography.labelLarge,
            color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
        )
    }
}

// --- RecommendationCard Placeholder ---
// Replace with your actual implementation
@Composable
fun RecommendationCardVA(
    title: String
    , subtitle: String
    , imageUrl: String,onClickAction: () -> Unit
    ,  modifier: Modifier = Modifier
) {


    Card(
        modifier = modifier.fillMaxWidth().shrinkClickable {
            onClickAction()
        },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp,
            pressedElevation = 4.dp
        )
    )
    {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
        ) {
            // Image with fixed size
            Box(
                modifier = Modifier
                    .width(100.dp)
                    .fillMaxHeight()
            ) {
                SubcomposeAsyncImage(
                    model = imageUrl,
                    contentDescription = title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                ) {
                    val state = painter.state
                    when (state) {
                        is coil.compose.AsyncImagePainter.State.Loading -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(MaterialTheme.colorScheme.surfaceVariant),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(24.dp),
                                    strokeWidth = 2.dp
                                )
                            }
                        }
                        is coil.compose.AsyncImagePainter.State.Error -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Default.BookmarkBorder,
                                    contentDescription = null,
                                    modifier = Modifier.size(32.dp),
                                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f)
                                )
                            }
                        }
                        else -> {
                            SubcomposeAsyncImageContent()
                        }
                    }
                }
            }

            // Content
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.SemiBold
                    ),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
