package com.terragonlabs.familytree.data.repository

import com.terragonlabs.familytree.data.local.dao.PersonDao
import com.terragonlabs.familytree.data.local.entities.toDomain
import com.terragonlabs.familytree.data.local.entities.toEntity
import com.terragonlabs.familytree.domain.model.Person
import com.terragonlabs.familytree.domain.repository.PersonRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class PersonRepositoryImpl @Inject constructor(
    private val personDao: PersonDao
) : PersonRepository {

    override fun getAllPersons(): Flow<List<Person>> {
        return personDao.getAllPersons().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getPersonById(personId: String): Flow<Person?> {
        return personDao.getPersonById(personId).map { it?.toDomain() }
    }

    override suspend fun getPersonByIdSync(personId: String): Person? {
        return personDao.getPersonByIdSync(personId)?.toDomain()
    }

    override fun searchPersons(query: String): Flow<List<Person>> {
        return personDao.searchPersons(query).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getLivingPersons(): Flow<List<Person>> {
        return personDao.getLivingPersons().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getDeceasedPersons(): Flow<List<Person>> {
        return personDao.getDeceasedPersons().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getPersonsByCity(city: String): Flow<List<Person>> {
        return personDao.getPersonsByCity(city).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun insertPerson(person: Person) {
        personDao.insertPerson(person.toEntity())
    }

    override suspend fun insertPersons(persons: List<Person>) {
        personDao.insertPersons(persons.map { it.toEntity() })
    }

    override suspend fun updatePerson(person: Person) {
        personDao.updatePerson(person.toEntity())
    }

    override suspend fun deletePerson(person: Person) {
        personDao.deletePerson(person.toEntity())
    }

    override suspend fun deletePersonById(personId: String) {
        personDao.deletePersonById(personId)
    }

    override fun getPersonCount(): Flow<Int> {
        return personDao.getPersonCount()
    }

    override fun getLivingPersonCount(): Flow<Int> {
        return personDao.getLivingPersonCount()
    }
}
