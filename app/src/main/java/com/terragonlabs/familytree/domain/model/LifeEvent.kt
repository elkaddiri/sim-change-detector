package com.terragonlabs.familytree.domain.model

import java.time.LocalDate

data class LifeEvent(
    val id: String,
    val personId: String,
    val type: EventType,
    val date: LocalDate? = null,
    val place: Location? = null,
    val description: String? = null,
    val sources: List<String> = emptyList(),
    val photoUris: List<String> = emptyList()
)

enum class EventType {
    BIRTH,
    DEATH,
    BAPTISM,
    MARRIAGE,
    DIVORCE,
    GRADUATION,
    OCCUPATION,
    MILITARY_SERVICE,
    IMMIGRATION,
    EMIGRATION,
    RESIDENCE,
    CENSUS,
    BURIAL,
    CUSTOM
}

data class Timeline(
    val events: List<TimelineItem>
)

data class TimelineItem(
    val event: LifeEvent,
    val person: Person,
    val relatedPeople: List<Person> = emptyList()
)
