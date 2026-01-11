package com.example.apptotests.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AddPersonScreen(vm: PeopleViewModel) {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var birthDate by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }

    var message by remember { mutableStateOf<String?>(null) }
    var isError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Dodaj osobę", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(firstName, { firstName = it }, label = { Text("Imię") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(lastName, { lastName = it }, label = { Text("Nazwisko") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(birthDate, { birthDate = it }, label = { Text("Data urodzenia (YYYY-MM-DD)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(phone, { phone = it }, label = { Text("Numer telefonu") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(email, { email = it }, label = { Text("E-mail") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(address, { address = it }, label = { Text("Adres") }, modifier = Modifier.fillMaxWidth())

        Button(
            onClick = {
                vm.addPerson(firstName, lastName, birthDate, phone, email, address) { ok, msg ->
                    isError = !ok
                    message = msg
                    if (ok) {
                        firstName = ""; lastName = ""; birthDate = ""; phone = ""; email = ""; address = ""
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Zapisz") }

        if (message != null) {
            val color = if (isError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
            Text(message!!, color = color)
        }
    }
}