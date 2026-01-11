package com.example.apptotests.ui

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.apptotests.data.DatabaseProvider
import com.example.apptotests.domain.PeopleRepository

class PeopleViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val db = DatabaseProvider.get(context)
        val repo = PeopleRepository(db.personDao())
        return PeopleViewModel(repo) as T
    }
}