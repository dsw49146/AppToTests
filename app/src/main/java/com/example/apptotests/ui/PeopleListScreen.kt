package com.example.apptotests.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.apptotests.R

@Composable
fun PeopleListScreen(vm: PeopleViewModel) {
    val people by vm.people.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.people_list_title),
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(12.dp))

        if (people.isEmpty()) {
            Text(stringResource(R.string.people_list_empty))
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(people) { p ->
                    ElevatedCard(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "${p.firstName} ${p.lastName}",
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = stringResource(
                                    R.string.people_list_item_id,
                                    p.id
                                )
                            )

                            Text(
                                text = stringResource(
                                    R.string.people_list_item_birth_date,
                                    p.birthDate
                                )
                            )

                            Text(
                                text = stringResource(
                                    R.string.people_list_item_phone,
                                    p.phone
                                )
                            )

                            Text(
                                text = stringResource(
                                    R.string.people_list_item_email,
                                    p.email
                                )
                            )

                            Text(
                                text = stringResource(
                                    R.string.people_list_item_address,
                                    p.address
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}
