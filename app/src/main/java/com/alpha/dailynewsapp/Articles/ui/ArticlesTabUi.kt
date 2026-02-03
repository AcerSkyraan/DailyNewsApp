package com.alpha.dailynewsapp.Articles.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.SubcomposeAsyncImage
import coil.compose.SubcomposeAsyncImageContent
import com.alpha.dailynewsapp.AppNavigation.LocalNavigator
import com.alpha.dailynewsapp.AppNavigation.Screen
import com.alpha.dailynewsapp.Articles.di.ArticlesViewModel
import com.alpha.dailynewsapp.Articles.domain.model.Article
import com.alpha.dailynewsapp.Home.di.HomeFeedItem
import com.alpha.dailynewsapp.ModernSearchBar
import com.alpha.dailynewsapp.NetworkStatus
import com.alpha.dailynewsapp.rememberNetworkStatus
import com.alpha.dailynewsapp.shrinkClickable
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ArticlesScreen(
    viewModel: ArticlesViewModel = koinViewModel()
) {
    val navigator = LocalNavigator.current                   // ✅ get navigator here

    val articles by viewModel.articles.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val loadingMore by viewModel.loadingMore.collectAsState()

    var search by remember { mutableStateOf("") }
    val network by rememberNetworkStatus()

    LaunchedEffect(Unit) {
        if (articles.isEmpty()) {
            viewModel.loadArticles(initial = true)
        }
    }

    LaunchedEffect(search) {
        kotlinx.coroutines.delay(300)
        viewModel.loadArticles(initial = true, search = search.takeIf { it.isNotBlank() })
    }

    Box(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(Modifier.fillMaxSize()) {
            // Header
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.Transparent
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f),
                                    Color.Transparent
                                )
                            )
                        )
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    "Latest Articles",
                                    style = MaterialTheme.typography.headlineLarge.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        letterSpacing = (-1).dp.value.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    "Stay informed with trending news",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }

                            if (network == NetworkStatus.Offline) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.errorContainer
                                ) {
                                    Icon(
                                        Icons.Default.WifiOff,
                                        contentDescription = "Offline",
                                        modifier = Modifier.padding(8.dp).size(20.dp),
                                        tint = MaterialTheme.colorScheme.onErrorContainer
                                    )
                                }
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        ModernSearchBar(
                            query = search,
                            hint = "Search articles",
                            onQueryChange = { search = it }
                        )
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            when {
                loading && articles.isEmpty() -> {
                    ArticlesLoadingState()
                }
                articles.isEmpty() && search.isNotEmpty() -> {
                    ArticlesNoSearchResults(searchQuery = search)
                }
                articles.isEmpty() -> {
                    ArticlesEmptyState(
                        onRetry = { viewModel.loadArticles(initial = true) }
                    )
                }
                else -> {
                    LazyColumn(
                        contentPadding = PaddingValues(
                            bottom = 120.dp,
                            top = 8.dp,
                            start = 16.dp,
                            end = 16.dp
                        ),
                        verticalArrangement = Arrangement.spacedBy(20.dp)
                    ) {
                        // ✅ itemsIndexed so we have the index for navigation
                        itemsIndexed(articles, key = { _, it -> it.id }) { index, article ->
                            ArticlePremiumCard(
                                article = article,
                                onClick = {
                                    navigator.navigate(
                                        Screen.DetailsScreen(
                                            ids = articles.map { it.id },
                                            types = articles.map { HomeFeedItem.Type.ARTICLE },
                                            startIndex = index
                                        )
                                    )
                                }
                            )
                        }

                        item {
                            ArticlePaginationLoader(
                                isLoadingMore = loadingMore,
                                onLoadMore = { viewModel.loadArticles() }
                            )
                        }
                    }
                }
            }
        }
    }
}


/// offline cahing ui example


/*@Composable
fun ArticlesScreen(
    viewModel: ArticlesViewModel = koinViewModel()
) {
    val articles = viewModel.articles.collectAsLazyPagingItems()

    Box(modifier = Modifier.fillMaxSize()) {

        LazyColumn {
            items(articles.itemCount) { index ->
                articles[index]?.let { article ->
                    Text(
                        text = article.title,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    )
                }
            }

            // FOOTER LOADER
            if (articles.loadState.append is LoadState.Loading) {
                item {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .padding(16.dp)
                            .wrapContentSize(Alignment.Center)
                    )
                }
            }

            // FOOTER ERROR
            if (articles.loadState.append is LoadState.Error) {
                item {
                    Button(onClick = { articles.retry() }) {
                        Text("Retry")
                    }
                }
            }
        }

        // FULL LOADER
        if (articles.loadState.refresh is LoadState.Loading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )
        }

        // FULL ERROR
        if (articles.loadState.refresh is LoadState.Error) {
            Column(
                modifier = Modifier.align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Failed to load")
                Button(onClick = { articles.retry() }) {
                    Text("Retry")
                }
            }
        }
    }
}*/



// ─── Card ────────────────────────────────────────────────────────────────────
@Composable
fun ArticlePremiumCard(
    article: Article,
    onClick: () -> Unit                                      // ✅ new parameter
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shrinkClickable { onClick() },                  // ✅ tappable
        shape = RoundedCornerShape(28.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp,
            pressedElevation = 8.dp
        )
    ) {
        Column {
            // Hero image
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            ) {
                SubcomposeAsyncImage(
                    model = article.image_url,
                    contentDescription = article.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                ) {
                    val state = painter.state
                    when (state) {
                        is coil.compose.AsyncImagePainter.State.Loading -> ArticleImagePlaceholder(isLoading = true)
                        is coil.compose.AsyncImagePainter.State.Error  -> ArticleImagePlaceholder(isLoading = false)
                        else -> SubcomposeAsyncImageContent()
                    }
                }

                // Gradient overlay
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.3f)
                                ),
                                startY = 0f,
                                endY = Float.POSITIVE_INFINITY
                            )
                        )
                )
            }

            // Content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(20.dp)
            ) {
                Text(
                    article.title,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        lineHeight = 28.sp
                    ),
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(Modifier.height(12.dp))

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        article.news_site,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                    )
                }
            }
        }
    }
}


// ─── Reusable states (unchanged) ─────────────────────────────────────────────
@Composable
fun ArticleImagePlaceholder(isLoading: Boolean) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                if (isLoading) MaterialTheme.colorScheme.surfaceVariant
                else MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.3f)
            ),
        contentAlignment = Alignment.Center
    ) {
        if (isLoading) {
            CircularProgressIndicator(modifier = Modifier.size(40.dp), strokeWidth = 3.dp)
        } else {
            Icon(
                Icons.Default.BrokenImage,
                contentDescription = null,
                modifier = Modifier.size(60.dp),
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
            )
        }
    }
}

@Composable
fun ArticlesLoadingState() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            val infiniteTransition = rememberInfiniteTransition(label = "loading")
            val scale by infiniteTransition.animateFloat(
                initialValue = 0.9f, targetValue = 1.1f,
                animationSpec = infiniteRepeatable(
                    animation = tween(1000, easing = FastOutSlowInEasing),
                    repeatMode = RepeatMode.Reverse
                ), label = "scale"
            )
            Icon(
                Icons.Default.Article, contentDescription = null,
                modifier = Modifier.size(80.dp).scale(scale),
                tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
            )
            Spacer(Modifier.height(24.dp))
            CircularProgressIndicator(strokeWidth = 3.dp)
            Spacer(Modifier.height(16.dp))
            Text("Loading articles...", style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
    }
}

@Composable
fun ArticlesEmptyState(onRetry: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(32.dp)) {
            Icon(Icons.Default.Article, contentDescription = null, modifier = Modifier.size(120.dp),
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.2f))
            Spacer(Modifier.height(24.dp))
            Text("No Articles Yet", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            Text("Check back later for new content", style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            Spacer(Modifier.height(24.dp))
            FilledTonalButton(onClick = onRetry, shape = RoundedCornerShape(12.dp)) { Text("Refresh") }
        }
    }
}

@Composable
fun ArticlesNoSearchResults(searchQuery: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(32.dp)) {
            Icon(Icons.Default.SearchOff, contentDescription = null, modifier = Modifier.size(100.dp),
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f))
            Spacer(Modifier.height(20.dp))
            Text("No Articles Found", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text("No results for \"$searchQuery\"", style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            Spacer(Modifier.height(4.dp))
            Text("Try different keywords", style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
        }
    }
}

@Composable
fun ArticlePaginationLoader(isLoadingMore: Boolean, onLoadMore: () -> Unit) {
    LaunchedEffect(Unit) { if (!isLoadingMore) onLoadMore() }
    androidx.compose.animation.AnimatedVisibility(
        visible = isLoadingMore,
        enter = androidx.compose.animation.fadeIn(),
        exit = androidx.compose.animation.fadeOut()
    ) {
        Box(modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(strokeWidth = 3.dp)
        }
    }
}