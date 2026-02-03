package com.alpha.dailynewsapp.PreferencesInfo.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.alpha.dailynewsapp.AppNavigation.LocalNavigator
import com.alpha.dailynewsapp.ContainerIcon
import com.alpha.dailynewsapp.Database.ChannelPrefs.di.InfoViewModel
import org.koin.compose.viewmodel.koinViewModel


@Composable
fun NewsPreferencesScreen(
    viewModel: InfoViewModel = koinViewModel()
) {
    val navigator = LocalNavigator.current
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadInfo()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        // -------- Top Bar --------
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            ContainerIcon(Icons.Default.ArrowBack, {
                navigator.pop()
            })

            Spacer(Modifier.width(12.dp))

            Text(
                text = "News channel preferences",
                style = MaterialTheme.typography.titleLarge
            )
        }

        // -------- Search --------
        SearchBar(
            query = state.searchQuery,
            onQueryChange = viewModel::onSearch,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        Spacer(Modifier.height(12.dp))

        // -------- Content --------
        when {
            state.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            state.filteredSites.isEmpty() -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No results found")
                }
            }

            else -> {
                Column(modifier = Modifier.weight(1f)) {

                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        items(state.filteredSites) { site ->
                            PreferenceItem(
                                site = site,
                                selected = state.selectedSites.contains(site),
                                onClick = { viewModel.onSiteToggle(site) }
                            )
                        }
                    }

                    ConfirmButton(
                        enabled = state.selectedSites.isNotEmpty(),
                        onClick = {
                            viewModel.onConfirmClick()
                            navigator.pop()
                        }
                    )
                }
            }
        }
    }
}



@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier,
        singleLine = true,
        placeholder = { Text("Search news sites") },
        leadingIcon = {
            Icon(Icons.Default.Search, contentDescription = null)
        }
    )
}


@Composable
fun PreferenceItem(
    site: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Checkbox(
            checked = selected,
            onCheckedChange = { onClick() }
        )

        Spacer(Modifier.width(12.dp))

        Text(
            text = site,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}



@Composable
fun ConfirmButton(
    enabled: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text("Confirm")
    }
}



@Composable
fun LoadingView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}


@Composable
fun EmptyView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("No results found")
    }
}

