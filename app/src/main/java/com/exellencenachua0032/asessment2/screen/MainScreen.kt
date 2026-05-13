package com.exellencenachua0032.asessment2.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.exellencenachua0032.asessment2.model.WishlistItem
import com.exellencenachua0032.asessment2.navigation.Screen
import com.exellencenachua0032.asessment2.util.SettingsDataStore
import com.exellencenachua0032.asessment2.util.ViewModelFactory
import kotlinx.coroutines.runBlocking

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavHostController) {
    val context = LocalContext.current
    val factory = ViewModelFactory(context)
    val viewModel: MainViewModel = viewModel(factory = factory)
    val wishlist by viewModel.data.collectAsStateWithLifecycle()
    val settingsDataStore = remember { SettingsDataStore(context) }

    var isListLayout by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        settingsDataStore.getLayout.collect { isList ->
            isListLayout = isList
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Wishlist") },
                actions = {
                    IconButton(onClick = {
                        navController.navigate(Screen.Settings.route)
                    }) {
                        Icon(Icons.Default.Settings, contentDescription = "Pengaturan")
                    }

                    IconButton(onClick = {
                        isListLayout = !isListLayout
                        runBlocking {
                            settingsDataStore.saveLayout(isListLayout)
                        }
                    }) {
                        Icon(
                            imageVector = if (isListLayout) Icons.Default.GridView else Icons.Default.List,
                            contentDescription = if (isListLayout) "Switch to Grid" else "Switch to List"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(Screen.FormBaru.route)
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Wishlist")
            }
        }
    ) { innerPadding ->
        ScreenContent(
            isListLayout = isListLayout,
            wishlist = wishlist,
            modifier = Modifier.padding(innerPadding),
            navController = navController,
            context = context
        )
    }
}

@Composable
fun ScreenContent(
    isListLayout: Boolean,
    wishlist: List<WishlistItem>,
    modifier: Modifier,
    navController: NavHostController,
    context: android.content.Context
) {
    if (wishlist.isEmpty()) {
        Column(
            modifier = modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Belum ada barang di wishlist")
        }
    } else {
        if (isListLayout) {
            LazyColumn(modifier = modifier.fillMaxSize()) {
                items(wishlist) { item ->
                    ListItem(
                        item = item,
                        onClick = {
                            navController.navigate(Screen.FormUbah.withId(item.id))
                        }
                    )
                    HorizontalDivider()
                }
            }
        } else {
            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Fixed(2),
                modifier = modifier.fillMaxSize(),
                verticalItemSpacing = 8.dp,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(wishlist) { item ->
                    GridItem(
                        item = item,
                        onClick = {
                            navController.navigate(Screen.FormUbah.withId(item.id))
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ListItem(item: WishlistItem, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = item.namaBarang,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = "Rp ${item.harga}",
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = item.catatan,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun GridItem(item: WishlistItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = item.namaBarang,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "Rp ${item.harga}",
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = item.catatan,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}