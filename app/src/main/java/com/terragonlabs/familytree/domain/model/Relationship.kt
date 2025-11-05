package com.terragonlabs.familytree.domain.model

import java.time.LocalDate

data class Relationship(
    val id: String,
    val person1Id: String,
    val person2Id: String,
    val type: RelationshipType,
    val marriageDate: LocalDate? = null,
    val marriagePlace: Location? = null,
    val divorceDate: LocalDate? = null,
    val endDate: LocalDate? = null,
    val notes: String? = null
)

enum class RelationshipType {
    SPOUSE,
    PARENT_CHILD,
    SIBLING
}

data class FamilyRelations(
    val parents: List<Person> = emptyList(),
    val siblings: List<Person> = emptyList(),
    val spouses: List<Spouse> = emptyList(),
    val children: List<Person> = emptyList()
)

data class Spouse(
    val person: Person,
    val marriageDate: LocalDate? = null,
    val marriagePlace: Location? = null,
    val divorceDate: LocalDate? = null,
    val isCurrentSpouse: Boolean = false
)
