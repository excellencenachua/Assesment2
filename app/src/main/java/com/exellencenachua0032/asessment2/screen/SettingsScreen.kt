package com.exellencenachua0032.asessment2.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.exellencenachua0032.asessment2.THEME_MODE_DARK
import com.exellencenachua0032.asessment2.THEME_MODE_LIGHT
import com.exellencenachua0032.asessment2.THEME_MODE_SYSTEM
import com.exellencenachua0032.asessment2.util.SettingsDataStore
import kotlinx.coroutines.runBlocking

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(navController: NavHostController) {
    val context = LocalContext.current
    val settingsDataStore = remember { SettingsDataStore(context) }

    var selectedTheme by remember { mutableStateOf(THEME_MODE_SYSTEM) }

    LaunchedEffect(Unit) {
        settingsDataStore.getThemePreference.collect { theme ->
            selectedTheme = theme
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pengaturan") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(text = "Tema", modifier = Modifier.padding(bottom = 8.dp))

            ThemeOption(
                label = "Ikuti Sistem",
                isSelected = selectedTheme == THEME_MODE_SYSTEM,
                onClick = {
                    selectedTheme = THEME_MODE_SYSTEM
                    runBlocking {
                        settingsDataStore.saveThemePreference(THEME_MODE_SYSTEM)
                    }
                }
            )

            ThemeOption(
                label = "Terang",
                isSelected = selectedTheme == THEME_MODE_LIGHT,
                onClick = {
                    selectedTheme = THEME_MODE_LIGHT
                    runBlocking {
                        settingsDataStore.saveThemePreference(THEME_MODE_LIGHT)
                    }
                }
            )

            ThemeOption(
                label = "Gelap",
                isSelected = selectedTheme == THEME_MODE_DARK,
                onClick = {
                    selectedTheme = THEME_MODE_DARK
                    runBlocking {
                        settingsDataStore.saveThemePreference(THEME_MODE_DARK)
                    }
                }
            )
        }
    }
}

@Composable
fun ThemeOption(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = isSelected,
            onClick = onClick
        )
        Text(text = label, modifier = Modifier.padding(start = 8.dp))
    }
}