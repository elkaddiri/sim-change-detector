package com.terragonlabs.familytree.data.local.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.terragonlabs.familytree.data.local.Converters
import com.terragonlabs.familytree.domain.model.EventType
import com.terragonlabs.familytree.domain.model.LifeEvent
import com.terragonlabs.familytree.domain.model.Location
import java.time.LocalDate

@Entity(
    tableName = "life_events",
    foreignKeys = [
        ForeignKey(
            entity = PersonEntity::class,
            parentColumns = ["id"],
            childColumns = ["personId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("personId")]
)
@TypeConverters(Converters::class)
data class LifeEventEntity(
    @PrimaryKey
    val id: String,
    val personId: String,
    val type: String,
    val date: String?,
    val placeCity: String?,
    val placeState: String?,
    val placeCountry: String?,
    val placeLatitude: Double?,
    val placeLongitude: Double?,
    val description: String?,
    val sources: List<String>,
    val photoUris: List<String>
)

fun LifeEventEntity.toDomain(): LifeEvent {
    return LifeEvent(
        id = id,
        personId = personId,
        type = EventType.valueOf(type),
        date = date?.let { LocalDate.parse(it) },
        place = if (placeCity != null || placeState != null || placeCountry != null) {
            Location(placeCity, placeState, placeCountry, placeLatitude, placeLongitude)
        } else null,
        description = description,
        sources = sources,
        photoUris = photoUris
    )
}

fun LifeEvent.toEntity(): LifeEventEntity {
    return LifeEventEntity(
        id = id,
        personId = personId,
        type = type.name,
        date = date?.toString(),
        placeCity = place?.city,
        placeState = place?.state,
        placeCountry = place?.country,
        placeLatitude = place?.latitude,
        placeLongitude = place?.longitude,
        description = description,
        sources = sources,
        photoUris = photoUris
    )
}
