package com.terragonlabs.familytree.data.local.dao

import androidx.room.*
import com.terragonlabs.familytree.data.local.entities.PersonEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PersonDao {
    @Query("SELECT * FROM persons ORDER BY lastName, firstName")
    fun getAllPersons(): Flow<List<PersonEntity>>

    @Query("SELECT * FROM persons WHERE id = :personId")
    fun getPersonById(personId: String): Flow<PersonEntity?>

    @Query("SELECT * FROM persons WHERE id = :personId")
    suspend fun getPersonByIdSync(personId: String): PersonEntity?

    @Query("""
        SELECT * FROM persons
        WHERE LOWER(firstName || ' ' || lastName) LIKE '%' || LOWER(:query) || '%'
        OR LOWER(nickname) LIKE '%' || LOWER(:query) || '%'
        OR LOWER(maidenName) LIKE '%' || LOWER(:query) || '%'
    """)
    fun searchPersons(query: String): Flow<List<PersonEntity>>

    @Query("SELECT * FROM persons WHERE deathDate IS NULL")
    fun getLivingPersons(): Flow<List<PersonEntity>>

    @Query("SELECT * FROM persons WHERE deathDate IS NOT NULL")
    fun getDeceasedPersons(): Flow<List<PersonEntity>>

    @Query("""
        SELECT * FROM persons
        WHERE birthCity = :city OR deathCity = :city
    """)
    fun getPersonsByCity(city: String): Flow<List<PersonEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPerson(person: PersonEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPersons(persons: List<PersonEntity>)

    @Update
    suspend fun updatePerson(person: PersonEntity)

    @Delete
    suspend fun deletePerson(person: PersonEntity)

    @Query("DELETE FROM persons WHERE id = :personId")
    suspend fun deletePersonById(personId: String)

    @Query("SELECT COUNT(*) FROM persons")
    fun getPersonCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM persons WHERE deathDate IS NULL")
    fun getLivingPersonCount(): Flow<Int>
}
