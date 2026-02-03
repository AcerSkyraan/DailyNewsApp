package com.alpha.dailynewsapp.Blogs.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alpha.dailynewsapp.AppNavigation.LocalNavigator
import com.alpha.dailynewsapp.AppNavigation.Screen
import com.alpha.dailynewsapp.Blogs.di.BlogApiViewModel
import com.alpha.dailynewsapp.Home.di.HomeFeedItem
import com.alpha.dailynewsapp.Home.domain.model.NewsItem
import com.alpha.dailynewsapp.ModernSearchBar
import com.alpha.dailynewsapp.NetworkStatus
import com.alpha.dailynewsapp.rememberNetworkStatus
import com.alpha.dailynewsapp.shrinkClickable
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun BlogsScreen(
    viewModel: BlogApiViewModel = koinViewModel()
) {
    val navigator = LocalNavigator.current                   // ✅

    val blogs by viewModel.blogs.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val loadingMore by viewModel.loadingMore.collectAsState()

    var search by remember { mutableStateOf("") }
    val network by rememberNetworkStatus()

    LaunchedEffect(Unit) {
        if (blogs.isEmpty()) {
            viewModel.loadBlogs(initial = true)
        }
    }

    LaunchedEffect(search) {
        kotlinx.coroutines.delay(300)
        viewModel.loadBlogs(initial = true, search = search.takeIf { it.isNotBlank() })
    }

    Box(
        Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.surface,
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                    )
                )
            )
    ) {
        Column(Modifier.fillMaxSize()) {
            // Header
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 4.dp
            ) {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
                    Text(
                        "Discover Blogs",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = (-0.5).dp.value.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(12.dp))
                    ModernSearchBar(query = search, hint = "Search blogs", onQueryChange = { search = it })

                    AnimatedVisibility(
                        visible = network == NetworkStatus.Offline,
                        enter = fadeIn() + scaleIn(),
                        exit = fadeOut() + scaleOut()
                    ) { NetworkStatusBanner() }
                }
            }

            Spacer(Modifier.height(8.dp))

            when {
                loading && blogs.isEmpty() -> PremiumLoadingState()

                blogs.isEmpty() && search.isNotEmpty() -> NoSearchResultsState(searchQuery = search)

                blogs.isEmpty() -> EmptyState(
                    message = "No blogs available",
                    onRetry = { viewModel.loadBlogs(initial = true) }
                )

                else -> {
                    LazyColumn(
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 120.dp, top = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        // ✅ itemsIndexed + navigate
                        itemsIndexed(blogs, key = { _, it -> it.id }) { index, blog ->
                            BlogPremiumCard(
                                blog = blog,
                                onClick = {
                                    navigator.navigate(
                                        Screen.DetailsScreen(
                                            ids = blogs.map { it.id },
                                            types = blogs.map { HomeFeedItem.Type.BLOG },
                                            startIndex = index
                                        )
                                    )
                                }
                            )
                        }

                        item {
                            PremiumPaginationLoader(
                                isLoadingMore = loadingMore,
                                onLoadMore = { viewModel.loadBlogs() }
                            )
                        }
                    }
                }
            }
        }
    }
}


// ─── Card ────────────────────────────────────────────────────────────────────
@Composable
fun BlogPremiumCard(
    blog: NewsItem,
    onClick: () -> Unit                                      // ✅ new parameter
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shrinkClickable { onClick() },                  // ✅ tappable
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 2.dp,
        tonalElevation = 1.dp
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primaryContainer,
                                MaterialTheme.colorScheme.secondaryContainer
                            )
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = blog.title.take(1).uppercase(),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    blog.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.SemiBold,
                        lineHeight = 22.sp
                    ),
                    maxLines = 2,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(6.dp).clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        blog.news_site,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}


// ─── Reusable states (unchanged) ─────────────────────────────────────────────
@Composable
fun NetworkStatusBanner() {
    Surface(
        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
        color = MaterialTheme.colorScheme.errorContainer,
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.WifiOff, contentDescription = null,
                tint = MaterialTheme.colorScheme.onErrorContainer, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(8.dp))
            Text("No internet connection", style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onErrorContainer)
        }
    }
}

@Composable
fun PremiumLoadingState() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            val infiniteTransition = rememberInfiniteTransition(label = "loading")
            val scale by infiniteTransition.animateFloat(
                initialValue = 0.8f, targetValue = 1.2f,
                animationSpec = infiniteRepeatable(animation = tween(1000, easing = FastOutSlowInEasing), repeatMode = RepeatMode.Reverse),
                label = "scale"
            )
            Box(
                modifier = Modifier.size(80.dp).scale(scale).clip(RoundedCornerShape(20.dp))
                    .background(Brush.linearGradient(colors = listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.tertiary))),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(modifier = Modifier.size(40.dp), color = MaterialTheme.colorScheme.onPrimary, strokeWidth = 3.dp)
            }
            Spacer(Modifier.height(24.dp))
            Text("Loading blogs...", style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        }
    }
}

@Composable
fun EmptyState(message: String, onRetry: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(32.dp)) {
            Box(
                modifier = Modifier.size(120.dp).clip(RoundedCornerShape(30.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.SearchOff, contentDescription = null, modifier = Modifier.size(60.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f))
            }
            Spacer(Modifier.height(24.dp))
            Text(message, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurface)
            Spacer(Modifier.height(8.dp))
            Text("Try refreshing or check back later", style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            Spacer(Modifier.height(24.dp))
            FilledTonalButton(onClick = onRetry, shape = RoundedCornerShape(12.dp)) { Text("Retry") }
        }
    }
}

@Composable
fun NoSearchResultsState(searchQuery: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(32.dp)) {
            Box(
                modifier = Modifier.size(100.dp).clip(RoundedCornerShape(25.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.SearchOff, contentDescription = null, modifier = Modifier.size(50.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f))
            }
            Spacer(Modifier.height(20.dp))
            Text("No results found", style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
            Spacer(Modifier.height(8.dp))
            Text("We couldn't find any blogs matching \"$searchQuery\"", style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
    }
}

@Composable
fun PremiumPaginationLoader(isLoadingMore: Boolean, onLoadMore: () -> Unit) {
    LaunchedEffect(Unit) { if (!isLoadingMore) onLoadMore() }
    Box(modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp), contentAlignment = Alignment.Center) {
        AnimatedVisibility(visible = isLoadingMore, enter = fadeIn(), exit = fadeOut()) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                val infiniteTransition = rememberInfiniteTransition(label = "pagination")
                val rotation by infiniteTransition.animateFloat(
                    initialValue = 0f, targetValue = 360f,
                    animationSpec = infiniteRepeatable(animation = tween(2000, easing = LinearEasing), repeatMode = RepeatMode.Restart),
                    label = "rotation"
                )
                Box(
                    modifier = Modifier.size(48.dp).clip(CircleShape)
                        .background(Brush.sweepGradient(colors = listOf(
                            MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.tertiary, MaterialTheme.colorScheme.primary))),
                    contentAlignment = Alignment.Center
                ) {
                    Box(modifier = Modifier.size(42.dp).clip(CircleShape).background(MaterialTheme.colorScheme.surface))
                }
                Spacer(Modifier.height(12.dp))
                Text("Loading more...", style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            }
        }
    }
}