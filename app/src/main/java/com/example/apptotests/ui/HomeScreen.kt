package com.example.apptotests.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onAdd: () -> Unit,
    onList: () -> Unit,
    onDelete: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Ekran główny", style = MaterialTheme.typography.headlineSmall)
        Button(onClick = onAdd, modifier = Modifier.fillMaxWidth()) { Text("Dodaj osobę") }
        Button(onClick = onList, modifier = Modifier.fillMaxWidth()) { Text("Wyświetl listę danych") }
        Button(onClick = onDelete, modifier = Modifier.fillMaxWidth()) { Text("Usuń osobę") }
    }
}