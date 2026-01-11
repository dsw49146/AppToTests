package com.example.apptotests.data
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PersonDao {

    @Insert
    suspend fun insert(person: PersonEntity)

    @Query("SELECT * FROM people ORDER BY lastName ASC, firstName ASC")
    fun observeAll(): Flow<List<PersonEntity>>

    @Query("SELECT * FROM people ORDER BY lastName ASC, firstName ASC")
    suspend fun getAllOnce(): List<PersonEntity>

    @Query("DELETE FROM people WHERE id = :id")
    suspend fun deleteById(id: Long): Int

    @Query("DELETE FROM people")
    suspend fun deleteAll(): Int
}