package com.alpha.dailynewsapp.MainScreen.ui


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Article
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Preview
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.alpha.dailynewsapp.Additional.RollScreen
import com.alpha.dailynewsapp.AppNavigation.LocalNavigator
import com.alpha.dailynewsapp.AppNavigation.Screen
import com.alpha.dailynewsapp.Articles.ui.ArticlesScreen
import com.alpha.dailynewsapp.Blogs.ui.BlogsScreen
import com.alpha.dailynewsapp.Home.ui.HomeScreen
import com.alpha.dailynewsapp.Report.ui.ReportsScreen
import com.alpha.dailynewsapp.rememberNotchHeightDp


enum class BottomAction {
    HOME,
    ARTICLES,
    BLOG,
    INFO
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    var selectedAction by remember { mutableStateOf(BottomAction.HOME) }

//    Scaffold(
//        content = { padding ->

            Box(){
//    RollScreen()

                ArticlesScreen()
               /* Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = rememberNotchHeightDp().value)
                    , contentAlignment = Alignment.Center
                )
                {
                    when (selectedAction) {
                        BottomAction.HOME -> HomeScreen()
                        BottomAction.ARTICLES -> ArticlesScreen()
                        BottomAction.BLOG -> BlogsScreen()
                        BottomAction.INFO -> ReportsScreen()
                    }


                    FloatingBottomBar(
                        modifier = Modifier.align(Alignment.BottomCenter),
                        selectedAction = selectedAction,
                        onActionSelected = { selectedAction = it }
                    )
                }*/
            }
//        },
//    )
}

@Composable
fun FloatingBottomBar(
    modifier: Modifier,
    selectedAction: BottomAction,
    onActionSelected: (BottomAction) -> Unit
) {

    val navigator = LocalNavigator.current

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 32.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier
                    .weight(1f) // Use weight instead of fillMaxWidth
                    .shadow(8.dp, RoundedCornerShape(50.dp))
                    .clip(RoundedCornerShape(50.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(horizontal = 12.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                BottomBarIcon(
                    selected = selectedAction == BottomAction.HOME,
                    icon = Icons.Default.Home,
                    onClick = { onActionSelected(BottomAction.HOME) }
                )

                BottomBarIcon(
                    selected = selectedAction == BottomAction.ARTICLES,
                    icon = Icons.Default.Article,
                    onClick = { onActionSelected(BottomAction.ARTICLES) }
                )

                BottomBarIcon(
                    selected = selectedAction == BottomAction.BLOG,
                    icon = Icons.Default.Event,
                    onClick = { onActionSelected(BottomAction.BLOG) }
                )

                BottomBarIcon(
                    selected = selectedAction == BottomAction.INFO,
                    icon = Icons.Default.Preview,
                    onClick = { onActionSelected(BottomAction.INFO) }
                )
            }

            FloatingActionButton(
                onClick = {
                    // Handle save action
                    navigator.navigate(Screen.SavedItemsScreen)
                },
                shape = CircleShape,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Bookmark, contentDescription = "Save")
            }
        }
    }
}


@Composable
fun BottomBarIcon(
    selected: Boolean,
    icon: ImageVector,
    onClick: () -> Unit
) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .size(48.dp)
            .background(
                color = if (selected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
                shape = CircleShape
            )
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = if (selected)
                MaterialTheme.colorScheme.onPrimaryContainer
            else
                MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}