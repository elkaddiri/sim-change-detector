package com.terragonlabs.familytree.domain.model

import java.time.LocalDate

data class Person(
    val id: String,
    val firstName: String,
    val middleName: String? = null,
    val lastName: String,
    val maidenName: String? = null,
    val nickname: String? = null,
    val gender: Gender,
    val birthDate: LocalDate? = null,
    val birthPlace: Location? = null,
    val deathDate: LocalDate? = null,
    val deathPlace: Location? = null,
    val profilePhotoUri: String? = null,
    val biography: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
) {
    val fullName: String
        get() = listOfNotNull(firstName, middleName, lastName).joinToString(" ")

    val displayName: String
        get() = if (nickname != null) "$firstName \"$nickname\" $lastName" else fullName

    val lifeSpan: String
        get() {
            val birth = birthDate?.year?.toString() ?: "?"
            val death = deathDate?.year?.toString() ?: if (deathDate == null && birthDate != null) "present" else "?"
            return "$birth - $death"
        }

    val isLiving: Boolean
        get() = deathDate == null

    val age: Int?
        get() = birthDate?.let { birth ->
            val endDate = deathDate ?: LocalDate.now()
            endDate.year - birth.year
        }
}

enum class Gender {
    MALE,
    FEMALE,
    OTHER,
    UNKNOWN
}

data class Location(
    val city: String? = null,
    val state: String? = null,
    val country: String? = null,
    val latitude: Double? = null,
    val longitude: Double? = null
) {
    val displayName: String
        get() = listOfNotNull(city, state, country).joinToString(", ")

    val hasCoordinates: Boolean
        get() = latitude != null && longitude != null
}
