package com.example.apptotests

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.apptotests.ui.PeopleViewModel
import com.example.apptotests.ui.PeopleViewModelFactory
import com.example.apptotests.ui.AppRoot
import com.example.apptotests.ui.theme.PeopleStoreTheme

class MainActivity : ComponentActivity() {

    private val vm: PeopleViewModel by viewModels { PeopleViewModelFactory(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PeopleStoreTheme {
                AppRoot(vm = vm)
            }
        }
    }
}