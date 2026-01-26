package com.example.apptotests.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.apptotests.R

@Composable
fun DeletePersonScreen(vm: PeopleViewModel) {
    var idText by remember { mutableStateOf("") }
    var message by remember { mutableStateOf<String?>(null) }
    var isError by remember { mutableStateOf(false) }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = stringResource(R.string.delete_record_title),
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = idText,
            onValueChange = { idText = it },
            label = { Text(stringResource(R.string.delete_record_id_label)) },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val id = idText.trim().toLongOrNull()
                if (id == null) {
                    isError = true
                    message = context.getString(R.string.error_invalid_id_number)
                } else {
                    vm.deleteById(id) { ok, msg ->
                        isError = !ok
                        message = msg
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.action_delete_by_id))
        }

        OutlinedButton(
            onClick = { vm.deleteAll { msg -> isError = false; message = msg } },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(stringResource(R.string.action_delete_all))
        }

        if (message != null) {
            val color =
                if (isError) MaterialTheme.colorScheme.error
                else MaterialTheme.colorScheme.primary

            Text(
                text = message!!,
                color = color
            )
        }

        Spacer(Modifier.height(10.dp))
        Text(stringResource(R.string.delete_hint_id_on_list))
    }
}
