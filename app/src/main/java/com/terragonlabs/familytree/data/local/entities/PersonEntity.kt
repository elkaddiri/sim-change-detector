package com.terragonlabs.familytree.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.terragonlabs.familytree.domain.model.Gender
import com.terragonlabs.familytree.domain.model.Location
import com.terragonlabs.familytree.domain.model.Person
import java.time.LocalDate

@Entity(tableName = "persons")
data class PersonEntity(
    @PrimaryKey
    val id: String,
    val firstName: String,
    val middleName: String?,
    val lastName: String,
    val maidenName: String?,
    val nickname: String?,
    val gender: String,
    val birthDate: String?,
    val birthCity: String?,
    val birthState: String?,
    val birthCountry: String?,
    val birthLatitude: Double?,
    val birthLongitude: Double?,
    val deathDate: String?,
    val deathCity: String?,
    val deathState: String?,
    val deathCountry: String?,
    val deathLatitude: Double?,
    val deathLongitude: Double?,
    val profilePhotoUri: String?,
    val biography: String?,
    val createdAt: Long,
    val updatedAt: Long
)

fun PersonEntity.toDomain(): Person {
    return Person(
        id = id,
        firstName = firstName,
        middleName = middleName,
        lastName = lastName,
        maidenName = maidenName,
        nickname = nickname,
        gender = Gender.valueOf(gender),
        birthDate = birthDate?.let { LocalDate.parse(it) },
        birthPlace = if (birthCity != null || birthState != null || birthCountry != null) {
            Location(birthCity, birthState, birthCountry, birthLatitude, birthLongitude)
        } else null,
        deathDate = deathDate?.let { LocalDate.parse(it) },
        deathPlace = if (deathCity != null || deathState != null || deathCountry != null) {
            Location(deathCity, deathState, deathCountry, deathLatitude, deathLongitude)
        } else null,
        profilePhotoUri = profilePhotoUri,
        biography = biography,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun Person.toEntity(): PersonEntity {
    return PersonEntity(
        id = id,
        firstName = firstName,
        middleName = middleName,
        lastName = lastName,
        maidenName = maidenName,
        nickname = nickname,
        gender = gender.name,
        birthDate = birthDate?.toString(),
        birthCity = birthPlace?.city,
        birthState = birthPlace?.state,
        birthCountry = birthPlace?.country,
        birthLatitude = birthPlace?.latitude,
        birthLongitude = birthPlace?.longitude,
        deathDate = deathDate?.toString(),
        deathCity = deathPlace?.city,
        deathState = deathPlace?.state,
        deathCountry = deathPlace?.country,
        deathLatitude = deathPlace?.latitude,
        deathLongitude = deathPlace?.longitude,
        profilePhotoUri = profilePhotoUri,
        biography = biography,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}
