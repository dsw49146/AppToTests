package com.example.apptotests.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PeopleListScreen(vm: PeopleViewModel) {
    val people by vm.people.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Lista osób", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(12.dp))

        if (people.isEmpty()) {
            Text("Brak zapisanych danych.")
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(people) { p ->
                    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text("${p.firstName} ${p.lastName}", style = MaterialTheme.typography.titleMedium)
                            Text("ID: ${p.id}")
                            Text("Data ur.: ${p.birthDate}")
                            Text("Tel: ${p.phone}")
                            Text("Email: ${p.email}")
                            Text("Adres: ${p.address}")
                        }
                    }
                }
            }
        }
    }
}