package com.alpha.dailynewsapp.Report.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.alpha.dailynewsapp.AppNavigation.LocalNavigator
import com.alpha.dailynewsapp.AppNavigation.Screen
import com.alpha.dailynewsapp.Home.di.HomeFeedItem
import com.alpha.dailynewsapp.Home.domain.model.NewsItem
import com.alpha.dailynewsapp.ModernSearchBar
import com.alpha.dailynewsapp.NetworkStatus
import com.alpha.dailynewsapp.Report.di.ReportsViewModel
import com.alpha.dailynewsapp.rememberNetworkStatus
import com.alpha.dailynewsapp.shrinkClickable
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ReportsScreen(
    viewModel: ReportsViewModel = koinViewModel()
) {
    val navigator = LocalNavigator.current                   // ✅

    val reports by viewModel.reports.collectAsState()
    val loading by viewModel.loading.collectAsState()
    val loadingMore by viewModel.loadingMore.collectAsState()

    var search by remember { mutableStateOf("") }
    val network by rememberNetworkStatus()

    LaunchedEffect(Unit) {
        if (reports.isEmpty()) {
            viewModel.loadReports(initial = true)
        }
    }

    // Local filter for search
    val filteredReports = remember(reports, search) {
        if (search.isBlank()) reports
        else reports.filter { it.title.contains(search, ignoreCase = true) }
    }

    Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        Column(Modifier.fillMaxSize()) {
            // Header
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 2.dp
            ) {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Reports",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = (-0.5).dp.value.sp
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (reports.isNotEmpty()) {
                            Surface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                                Text("${reports.size}", modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                    style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer)
                            }
                        }
                    }
                    Spacer(Modifier.height(16.dp))
                    ModernSearchBar(query = search, hint = "Search reports", onQueryChange = { search = it })

                    AnimatedVisibility(visible = network == NetworkStatus.Offline, enter = fadeIn(), exit = fadeOut()) {
                        Surface(
                            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                            color = MaterialTheme.colorScheme.errorContainer,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.CloudOff, contentDescription = null, modifier = Modifier.size(18.dp),
                                    tint = MaterialTheme.colorScheme.onErrorContainer)
                                Spacer(Modifier.width(8.dp))
                                Text("You're offline", style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onErrorContainer)
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(4.dp))

            when {
                loading && reports.isEmpty() -> ReportsLoadingState()

                filteredReports.isEmpty() && search.isNotEmpty() -> ReportsNoSearchResults(searchQuery = search)

                reports.isEmpty() -> ReportsEmptyState(onRetry = { viewModel.loadReports(initial = true) })

                else -> {
                    LazyColumn(
                        contentPadding = PaddingValues(bottom = 120.dp, top = 8.dp, start = 16.dp, end = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        // ✅ itemsIndexed on filteredReports + navigate
                        itemsIndexed(filteredReports, key = { _, it -> it.id }) { index, report ->
                            ReportPremiumRow(
                                report = report,
                                onClick = {
                                    // When searching we only have filtered subset — use that as the swipeable list
                                    val listForDetails = filteredReports
                                    navigator.navigate(
                                        Screen.DetailsScreen(
                                            ids = listForDetails.map { it.id },
                                            types = listForDetails.map { HomeFeedItem.Type.REPORT },
                                            startIndex = index
                                        )
                                    )
                                }
                            )
                        }

                        // Pagination only when not searching
                        if (search.isBlank()) {
                            item {
                                ReportPaginationLoader(
                                    isLoadingMore = loadingMore,
                                    onLoadMore = { viewModel.loadReports() }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}


// ─── Row ─────────────────────────────────────────────────────────────────────
@Composable
fun ReportPremiumRow(
    report: NewsItem,
    onClick: () -> Unit                                      // ✅ new parameter
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shrinkClickable { onClick() },                  // ✅ tappable
        color = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 1.dp
    ) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        report.title,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.SemiBold,
                            lineHeight = 22.sp
                        ),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(shape = RoundedCornerShape(6.dp), color = MaterialTheme.colorScheme.secondaryContainer) {
                            Text(report.news_site,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                        }
                        Text("•", style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f))
                        Text("Report", style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
                    }
                }

                IconButton(onClick = { /* future: bookmark/share */ }, modifier = Modifier.size(40.dp)) {
                    Icon(Icons.Default.MoreVert, contentDescription = "More options",
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
                }
            }
        }
    }

    Spacer(Modifier.height(8.dp))
}


// ─── Reusable states (unchanged) ─────────────────────────────────────────────
@Composable
fun ReportsLoadingState() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            val infiniteTransition = rememberInfiniteTransition(label = "loading")
            val offsetY by infiniteTransition.animateFloat(
                initialValue = 0f, targetValue = -10f,
                animationSpec = infiniteRepeatable(animation = tween(1000, easing = FastOutSlowInEasing), repeatMode = RepeatMode.Reverse),
                label = "offsetY"
            )
            Box {
                repeat(3) { index ->
                    Surface(
                        modifier = Modifier.size(80.dp).offset(x = (index * 4).dp, y = (index * 4 + offsetY).dp),
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 1f - (index * 0.3f))
                    ) {}
                }
                Box(modifier = Modifier.size(80.dp).offset(y = offsetY.dp), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Description, contentDescription = null, modifier = Modifier.size(40.dp),
                        tint = MaterialTheme.colorScheme.primary)
                }
            }
            Spacer(Modifier.height(32.dp))
            CircularProgressIndicator(strokeWidth = 3.dp)
            Spacer(Modifier.height(16.dp))
            Text("Loading reports...", style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
        }
    }
}

@Composable
fun ReportsEmptyState(onRetry: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(32.dp)) {
            Box(
                modifier = Modifier.size(140.dp).clip(RoundedCornerShape(35.dp))
                    .background(Brush.linearGradient(colors = listOf(
                        MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.surface))),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Description, contentDescription = null, modifier = Modifier.size(70.dp),
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f))
            }
            Spacer(Modifier.height(28.dp))
            Text("No Reports Available", style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            Spacer(Modifier.height(12.dp))
            Text("Reports will appear here when available", style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            Spacer(Modifier.height(28.dp))
            FilledTonalButton(onClick = onRetry, shape = RoundedCornerShape(12.dp)) {
                Icon(Icons.Default.Refresh, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Refresh")
            }
        }
    }
}

@Composable
fun ReportsNoSearchResults(searchQuery: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(32.dp)) {
            Icon(Icons.Default.SearchOff, contentDescription = null, modifier = Modifier.size(100.dp),
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.25f))
            Spacer(Modifier.height(24.dp))
            Text("No Matches Found", style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            Spacer(Modifier.height(12.dp))
            Text(
                buildString { append("We couldn't find any reports matching\n"); append("\"$searchQuery\"") },
                style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f))
            Spacer(Modifier.height(8.dp))
            Text("Try using different keywords", style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f))
        }
    }
}

@Composable
fun ReportPaginationLoader(isLoadingMore: Boolean, onLoadMore: () -> Unit) {
    LaunchedEffect(Unit) { if (!isLoadingMore) onLoadMore() }
    AnimatedVisibility(visible = isLoadingMore, enter = fadeIn(), exit = fadeOut()) {
        Box(modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(strokeWidth = 3.dp)
        }
    }
}