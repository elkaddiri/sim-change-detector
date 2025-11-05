package com.terragonlabs.familytree.domain.repository

import com.terragonlabs.familytree.domain.model.Person
import kotlinx.coroutines.flow.Flow

interface PersonRepository {
    fun getAllPersons(): Flow<List<Person>>
    fun getPersonById(personId: String): Flow<Person?>
    suspend fun getPersonByIdSync(personId: String): Person?
    fun searchPersons(query: String): Flow<List<Person>>
    fun getLivingPersons(): Flow<List<Person>>
    fun getDeceasedPersons(): Flow<List<Person>>
    fun getPersonsByCity(city: String): Flow<List<Person>>
    suspend fun insertPerson(person: Person)
    suspend fun insertPersons(persons: List<Person>)
    suspend fun updatePerson(person: Person)
    suspend fun deletePerson(person: Person)
    suspend fun deletePersonById(personId: String)
    fun getPersonCount(): Flow<Int>
    fun getLivingPersonCount(): Flow<Int>
}
