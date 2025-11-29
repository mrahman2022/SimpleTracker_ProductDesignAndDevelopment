package com.student.simpletracker.ui.theme.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen() {
    Scaffold(topBar = { TopAppBar(title = { Text("Settings") }) }) { p ->
        Column(modifier = Modifier.padding(p).padding(16.dp)) {
            var dark by remember { mutableStateOf(false) } // placeholder for DataStore
            Text("Dark mode (demo)")
            Switch(checked = dark, onCheckedChange = { dark = it })
        }
    }
}