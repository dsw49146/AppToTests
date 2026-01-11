package com.example.apptotests.domain

import com.example.apptotests.data.PersonDao
import com.example.apptotests.data.PersonEntity
import kotlinx.coroutines.flow.Flow

class PeopleRepository(private val dao: PersonDao) {
    fun observeAll(): Flow<List<PersonEntity>> = dao.observeAll()
    suspend fun add(person: PersonEntity) = dao.insert(person)
    suspend fun deleteById(id: Long): Int = dao.deleteById(id)
    suspend fun deleteAll(): Int = dao.deleteAll()
}