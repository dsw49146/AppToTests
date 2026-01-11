package com.example.apptotests.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DeletePersonScreen(vm: PeopleViewModel) {
    var idText by remember { mutableStateOf("") }
    var message by remember { mutableStateOf<String?>(null) }
    var isError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Usuń rekord", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = idText,
            onValueChange = { idText = it },
            label = { Text("ID rekordu do usunięcia") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val id = idText.trim().toLongOrNull()
                if (id == null) {
                    isError = true
                    message = "Podaj poprawne ID (liczba)."
                } else {
                    vm.deleteById(id) { ok, msg ->
                        isError = !ok
                        message = msg
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Usuń po ID") }

        OutlinedButton(
            onClick = { vm.deleteAll { msg -> isError = false; message = msg } },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Usuń wszystko") }

        if (message != null) {
            val color = if (isError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
            Text(message!!, color = color)
        }

        Spacer(Modifier.height(10.dp))
        Text("Podpowiedź: ID zobaczysz na ekranie Listy.")
    }
}