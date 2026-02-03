package com.alpha.dailynewsapp

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Build
import android.service.autofill.OnClickAction
import android.view.MotionEvent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInteropFilter
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.alpha.dailynewsapp.Home.di.HomeFeedItem
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody

@Composable
fun ContainerIcon(
    icon : ImageVector
    , onClickAction: () -> Unit
    ,modifier: Modifier = Modifier
){
    Box(
        modifier = modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(Color.Gray.copy(.4f))
            .shrinkClickable {
                onClickAction()
            }
        , contentAlignment = Alignment.Center
    ){
        Icon(imageVector = icon , "")
    }
}


@SuppressLint("ClickableViewAccessibility")
fun Modifier.shrinkClickable(
    enabled: Boolean = true,
    shrinkFactor: Float = 0.99f,
    onClick: () -> Unit
): Modifier = composed {

    var pressed by remember { mutableStateOf(false) }
    var widthPx by remember { mutableStateOf(0f) }
    var heightPx by remember { mutableStateOf(0f) }

    val scale by animateFloatAsState(
        targetValue = if (pressed) shrinkFactor else 1f,
        label = "shrink_animation"
    )

    this
        .onSizeChanged { size ->
            widthPx = size.width.toFloat()
            heightPx = size.height.toFloat()
        }
        .graphicsLayer {
            scaleX = scale
            scaleY = scale
        }
        .pointerInteropFilter { event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    pressed = true
                }

                MotionEvent.ACTION_MOVE -> {
                    // If finger moves outside the composable → release animation
                    pressed = event.x in 0f..widthPx && event.y in 0f..heightPx
                }

                MotionEvent.ACTION_UP -> {
                    val clickedInside = event.x in 0f..widthPx &&
                            event.y in 0f..heightPx
                    pressed = false
                    if (clickedInside && enabled) onClick()
                }

                MotionEvent.ACTION_CANCEL -> {
                    pressed = false
                }
            }
            true
        }
}



@Composable
fun rememberNotchHeightDp(): State<Dp> {
    val context = LocalContext.current
    val density = LocalDensity.current

    val notchHeight = remember { mutableStateOf(0.dp) }

    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P && context is Activity) {
            val insets = context.window.decorView.rootWindowInsets
            val cutout = insets?.displayCutout
            val notchPx = cutout?.safeInsetTop ?: 0

            notchHeight.value = with(density) { notchPx.toDp() } // ✅ convert px to dp
        }
    }

    return notchHeight
}


fun HomeFeedItem.title(): String = when (this) {
    is HomeFeedItem.ArticleItem -> article.title
    is HomeFeedItem.BlogItem -> blog.title
    is HomeFeedItem.ReportItem -> report.title
}

fun HomeFeedItem.subtitle(): String = when (this) {
    is HomeFeedItem.ArticleItem -> article.news_site
    is HomeFeedItem.BlogItem -> blog.news_site
    is HomeFeedItem.ReportItem -> report.news_site
}

fun HomeFeedItem.ids(): Int = when (this) {
    is HomeFeedItem.ArticleItem -> article.id
    is HomeFeedItem.BlogItem -> blog.id
    is HomeFeedItem.ReportItem -> report.id
}

fun HomeFeedItem.imageUrl(): String? = when (this) {
    is HomeFeedItem.ArticleItem -> article.image_url
    is HomeFeedItem.BlogItem -> blog.image_url
    is HomeFeedItem.ReportItem -> report.image_url
}


fun HomeFeedItem.type(): HomeFeedItem.Type = when (this) {
    is HomeFeedItem.ArticleItem -> HomeFeedItem.Type.ARTICLE
    is HomeFeedItem.BlogItem -> HomeFeedItem.Type.BLOG
    is HomeFeedItem.ReportItem -> HomeFeedItem.Type.REPORT
}


@Composable
fun PaginationLoader(
    isLoadingMore: Boolean,
    onLoadMore: () -> Unit
) {
    LaunchedEffect(Unit) {
        onLoadMore()
    }

    if (isLoadingMore) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(strokeWidth = 2.dp)
        }
    }
}


@Composable
fun ModernSearchBar(
    query: String,
    hint: String,
    onQueryChange: (String) -> Unit
) {
    TextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp)),
        placeholder = { Text(hint) },
        singleLine = true,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}


