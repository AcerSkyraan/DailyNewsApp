package com.alpha.dailynewsapp.Details.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImagePainter
import coil.compose.SubcomposeAsyncImage
import coil.compose.SubcomposeAsyncImageContent
import com.alpha.dailynewsapp.AppNavigation.LocalNavigator
import com.alpha.dailynewsapp.ContainerIcon
import com.alpha.dailynewsapp.Database.NewsDb.data.SavedItem
import com.alpha.dailynewsapp.Database.NewsDb.di.SavedViewModel
import com.alpha.dailynewsapp.Details.di.DetailsViewModel
import com.alpha.dailynewsapp.Home.di.HomeFeedItem
import com.alpha.dailynewsapp.R
import com.alpha.dailynewsapp.rememberNotchHeightDp
import org.koin.compose.viewmodel.koinViewModel
import kotlin.math.min

import androidx.compose.runtime.mutableStateOf
import kotlinx.coroutines.flow.flowOf

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Surface
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import com.alpha.dailynewsapp.NetworkStatus
import com.alpha.dailynewsapp.rememberNetworkStatus


@Composable
fun DetailsScreen(
    ids: List<Int>,
    types: List<HomeFeedItem.Type>,
    startIndex: Int,
    navKey: String,                                          // ✅ received but only used to bust the cache
    viewModel: DetailsViewModel = koinViewModel(),
    dbViewModel: SavedViewModel = koinViewModel()
) {
    val navigator = LocalNavigator.current
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val network by rememberNetworkStatus()

    val imageHeight = 300.dp
    val imageHeightPx = with(LocalDensity.current) { imageHeight.toPx() }

    val pagerState = rememberPagerState(
        initialPage = startIndex,
        pageCount = { ids.size }
    )

    // ── Initial load (fires once per fresh composable instance thanks to navKey) ──
    LaunchedEffect(Unit) {                                   // ✅ Unit, not ids — navKey already guarantees freshness
        viewModel.initPages(ids.size)
        viewModel.loadPage(
            index = startIndex,
            id = ids[startIndex].toString(),
            type = types[startIndex]
        )
    }

    // ── Load adjacent pages on scroll ──
    LaunchedEffect(pagerState.currentPage) {
        val page = pagerState.currentPage
        if (viewModel.pages.getOrNull(page) == null) {
            viewModel.loadPage(
                index = page,
                id = ids[page].toString(),
                type = types[page]
            )
        }
    }

    // ── Bookmark state for current page ──
    val currentPage = pagerState.currentPage
    val currentDetails = state.pages[currentPage]
    val currentType = types.getOrNull(currentPage)

    val isSavedFlow = remember(currentDetails?.id) {
        if (currentDetails != null) dbViewModel.isItemSaved(currentDetails.id.toInt())
        else flowOf(false)
    }


    val isSaved by isSavedFlow.collectAsState(initial = false)

    // ────────────────────────────────────────────────────────────────────────────
    // OFFLINE FULL-SCREEN BLOCK  (no pages loaded at all + no network)
    // ────────────────────────────────────────────────────────────────────────────
    if (network == NetworkStatus.Offline && state.pages.isEmpty()) {
        DetailsOfflineState(onBack = { navigator.pop() })
        return
    }

    // ────────────────────────────────────────────────────────────────────────────
    // MAIN LAYOUT
    // ────────────────────────────────────────────────────────────────────────────
    Box(modifier = Modifier.fillMaxSize()) {

        HorizontalPager(state = pagerState) { page ->
            val details = state.pages[page]
            val scrollState = rememberLazyListState()
            val scrollOffset = min(scrollState.firstVisibleItemScrollOffset.toFloat(), imageHeightPx)
            val blurProgress = (scrollOffset / imageHeightPx).coerceIn(0f, 1f)

            Box(modifier = Modifier.fillMaxSize()) {

                // ── Per-page state: loading / error / success ──
                when {
                    // ─── Page failed & we have an error for THIS page ───────
                    details == null && state.error != null && state.pages.size < ids.size -> {
                        DetailsPageErrorState(
                            error = state.error ?: "Unknown error",
                            onRetry = {
                                viewModel.loadPage(
                                    index = page,
                                    id = ids[page].toString(),
                                    type = types[page]
                                )
                            }
                        )
                    }

                    // ─── Page still loading ──────────────────────────────────
                    details == null -> {
                        DetailsPageLoadingState()
                    }

                    // ─── Page loaded successfully ────────────────────────────
                    else -> {
                        // Parallax image
                        Box(
                            modifier = Modifier
                                .height(imageHeight)
                                .fillMaxWidth()
                                .graphicsLayer {
                                    translationY = -scrollOffset * 0.5f
                                    scaleX = 1f + (scrollOffset / imageHeightPx) * 0.1f
                                    scaleY = scaleX
                                }
                        ) {
                            SubcomposeAsyncImage(
                                model = details.imageUrl,
                                modifier = Modifier.fillMaxSize(),
                                contentDescription = details.title,
                                contentScale = ContentScale.FillBounds
                            ) {
                                val imgState = painter.state
                                if (imgState is AsyncImagePainter.State.Loading ||
                                    imgState is AsyncImagePainter.State.Error
                                ) {
                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Image(
                                            painter = painterResource(R.drawable.ic_launcher_foreground),
                                            contentDescription = null
                                        )
                                    }
                                } else {
                                    SubcomposeAsyncImageContent()
                                }
                            }

                            // Gradient overlay that fades in on scroll
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                Color.Transparent,
                                                Color.White.copy(alpha = 0.6f * blurProgress),
                                                Color.White.copy(alpha = 0.9f * blurProgress)
                                            )
                                        )
                                    )
                            )
                        }

                        // Scrollable content underneath the parallax image
                        LazyColumn(
                            state = scrollState,
                            contentPadding = PaddingValues(top = imageHeight),
                            modifier = Modifier.clip(
                                RoundedCornerShape(topStart = 36.dp, topEnd = 36.dp)
                            )
                        ) {
                            item { DetailsContent(details) }
                        }
                    }
                }
            }
        }

        // ── Floating top-bar: back + bookmark (always on top of pager) ──
        Box(modifier = Modifier.padding(top = 12.dp).fillMaxSize()) {
            ContainerIcon(
                icon = Icons.Default.ArrowBack,
                onClickAction = { navigator.pop() },
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = rememberNotchHeightDp().value, start = 12.dp)
            )

            currentDetails?.let { details ->
                ContainerIcon(
                    icon = if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                    onClickAction = {
                        currentType?.let { type ->
                            dbViewModel.toggleSave(
                                SavedItem(
                                    id = details.id.toInt(),
                                    type = type.name,
                                    title = details.title,
                                    summary = details.summary ?: "",
                                    imageUrl = details.imageUrl ?: "",
                                    url = details.url ?: ""
                                )
                            )
                        }
                    },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = rememberNotchHeightDp().value, end = 12.dp)
                )
            }
        }

        // ── Small offline banner if we already have SOME pages cached ──
        if (network == NetworkStatus.Offline && state.pages.isNotEmpty()) {
            AnimatedVisibility(
                visible = true,
                enter = fadeIn()
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Surface(
                        modifier = Modifier.padding(top = 48.dp),
                        color = MaterialTheme.colorScheme.errorContainer,
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.CloudOff,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "You're offline — some pages may not load",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                        }
                    }
                }
            }
        }
    }
}


// ─────────────────────────────────────────────────────────────────────────────
// SUB-COMPOSABLES
// ─────────────────────────────────────────────────────────────────────────────

@Composable
fun DetailsContent(details: HomeFeedItem.Details) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = details.title,
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        details.summary?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 24.sp
            )
        }
    }
}

/** Full-screen state shown when the device is offline and zero pages are cached. */
@Composable
fun DetailsOfflineState(onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            Icons.Default.CloudOff,
            contentDescription = null,
            modifier = Modifier.size(96.dp),
            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.25f)
        )

        Spacer(Modifier.height(24.dp))

        Text(
            "You're Offline",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))

        Text(
            "Connect to the internet to view this content",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 32.dp)
        )

        Spacer(Modifier.height(28.dp))

        FilledTonalButton(
            onClick = onBack,
            shape = RoundedCornerShape(12.dp)
        ) {
            Icon(Icons.Default.ArrowBack, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Go Back")
        }
    }
}

/** Per-page loading indicator (shown while a single page's API call is in flight). */
@Composable
fun DetailsPageLoadingState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            CircularProgressIndicator(strokeWidth = 3.dp)
            Spacer(Modifier.height(16.dp))
            Text(
                "Loading...",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
        }
    }
}

/** Per-page error state with a retry button that re-fires loadPage for that index. */
@Composable
fun DetailsPageErrorState(error: String, onRetry: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(32.dp)
        ) {
            Text(
                "⚠️",
                style = MaterialTheme.typography.displayLarge
            )

            Spacer(Modifier.height(16.dp))

            Text(
                "Failed to Load",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = error,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(24.dp))

            FilledTonalButton(
                onClick = onRetry,
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Refresh, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Retry")
            }
        }
    }
}
/*

@Composable
fun DetailsScreen(
    ids: List<Int>,
    types: List<HomeFeedItem.Type>,
    startIndex: Int,
    viewModel: DetailsViewModel = koinViewModel()
    ,dbViewModel : SavedViewModel = koinViewModel()
) {
    val navigator = LocalNavigator.current
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val imageHeight = 300.dp
    val imageHeightPx = with(LocalDensity.current) { imageHeight.toPx() }

    val pagerState = rememberPagerState(
        initialPage = startIndex,
        pageCount = { ids.size }
    )



    // 🔥 Load API when page changes
//    LaunchedEffect(pagerState.currentPage) {
//        val page = pagerState.currentPage
//        viewModel.loadPage(
//            index = page,
//            id = ids[page].toString(),
//            type = types[page]
//        )
//    }

    // Pre-fill pages and load clicked item
    LaunchedEffect(ids) {
        viewModel.initPages(ids.size)
        viewModel.loadPage(
            index = startIndex,
            id = ids[startIndex].toString(),
            type = types[startIndex]
        )
    }

// Load other pages on scroll if not loaded
    LaunchedEffect(pagerState.currentPage) {
        val page = pagerState.currentPage
        if (viewModel.pages.getOrNull(page) == null) {
            viewModel.loadPage(
                index = page,
                id = ids[page].toString(),
                type = types[page]
            )
        }
    }


    val currentPage = pagerState.currentPage
    val currentDetails = state.pages[currentPage]
    val currentType = types.getOrNull(currentPage)

    val isSavedFlow = remember(currentDetails?.id) {
        if (currentDetails != null) {
            dbViewModel.isItemSaved(currentDetails.id.toInt())
        } else {
            flowOf(false)
        }
    }

    val isSaved by isSavedFlow.collectAsState(initial = false)
    Box(modifier = Modifier.fillMaxSize()) {

        HorizontalPager(state = pagerState) { page ->

            val details = state.pages[page]
            val scrollState = rememberLazyListState()

            val scrollOffset =
                min(scrollState.firstVisibleItemScrollOffset.toFloat(), imageHeightPx)

            val blurProgress = (scrollOffset / imageHeightPx).coerceIn(0f, 1f)

            Box(modifier = Modifier.fillMaxSize()) {

                // ---------- PARALLAX IMAGE ----------
                Box(
                    modifier = Modifier
                        .height(imageHeight)
                        .fillMaxWidth()
                        .graphicsLayer {
                            translationY = -scrollOffset * 0.5f
                            scaleX = 1f + (scrollOffset / imageHeightPx) * 0.1f
                            scaleY = scaleX
                        }
                ) {
//                    Image(
//                        painter = painterResource(R.drawable.ic_launcher_background),
//                        contentDescription = null,
//                        contentScale = ContentScale.Crop,
//                        modifier = Modifier.fillMaxSize()
//                    )

                    println("Image -- ${details?.imageUrl}")

                    SubcomposeAsyncImage(
                        model = details?.imageUrl,
                        modifier = Modifier
                            .fillMaxSize()
                        , contentDescription = ""
                        , contentScale = ContentScale.FillBounds
                    )
                    {
                        val state = painter.state
                        if (state is AsyncImagePainter.State.Loading || state is AsyncImagePainter.State.Error) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                   // .background(primaryGray)
                                , contentAlignment = Alignment.Center
                            ){
                                // place holder
                                Image(painter = painterResource(R.drawable.ic_launcher_foreground) , "")
                            }
                        } else {
                            SubcomposeAsyncImageContent()
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color.Transparent,
                                        Color.White.copy(alpha = 0.6f * blurProgress),
                                        Color.White.copy(alpha = 0.9f * blurProgress)
                                    )
                                )
                            )
                    )
                }

                // ---------- CONTENT ----------
                LazyColumn(
                    state = scrollState,
                    contentPadding = PaddingValues(top = imageHeight),
                    modifier = Modifier
                        .clip(RoundedCornerShape(topStart = 36.dp, topEnd = 36.dp))
                ) {
                    item {
                        if (details == null) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                , contentAlignment = Alignment.Center
                            ){
                                CircularProgressIndicator()
                            }
                        } else {
                            DetailsContent(details)
                        }
                    }
                }
            }
        }
        Box(
            modifier = Modifier.padding(top = 12.dp).fillMaxSize()
        ) {
            // Back
            ContainerIcon(
                icon = Icons.Default.ArrowBack,
                onClickAction = { navigator.pop() },
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(top = rememberNotchHeightDp().value, start = 12.dp)
            )

//            val currentDetails = state.pages[pagerState.currentPage]
//            val currentType = types.getOrNull(pagerState.currentPage)

            currentDetails?.let { details ->
//                val isSaved by dbViewModel.isItemSaved(details.id.toInt())
//                    .collectAsState(initial = false)

                ContainerIcon(
                    icon = if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                    onClickAction = {
                        currentType?.let { type ->
                            dbViewModel.toggleSave(
                                SavedItem(
                                    id = details.id.toInt(),
                                    type = type.name,
                                    title = details.title,
                                    summary = details.summary ?: "",
                                    imageUrl = details.imageUrl ?: "",
                                    url = details.url ?: ""
                                )
                            )
                        }
                    },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = rememberNotchHeightDp().value, end = 12.dp)
                )
            }


        }




    }
}



@Composable
fun DetailsContent(details: HomeFeedItem.Details) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {

        Text(
            text = details.title,
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        details.summary?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.bodyLarge,
                lineHeight = 24.sp
            )
        }
    }
}


*/
