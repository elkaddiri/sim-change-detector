package com.terragonlabs.familytree.data.local.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.terragonlabs.familytree.domain.model.Location
import com.terragonlabs.familytree.domain.model.Relationship
import com.terragonlabs.familytree.domain.model.RelationshipType
import java.time.LocalDate

@Entity(
    tableName = "relationships",
    foreignKeys = [
        ForeignKey(
            entity = PersonEntity::class,
            parentColumns = ["id"],
            childColumns = ["person1Id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = PersonEntity::class,
            parentColumns = ["id"],
            childColumns = ["person2Id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("person1Id"),
        Index("person2Id")
    ]
)
data class RelationshipEntity(
    @PrimaryKey
    val id: String,
    val person1Id: String,
    val person2Id: String,
    val type: String,
    val marriageDate: String?,
    val marriageCity: String?,
    val marriageState: String?,
    val marriageCountry: String?,
    val marriageLatitude: Double?,
    val marriageLongitude: Double?,
    val divorceDate: String?,
    val endDate: String?,
    val notes: String?
)

fun RelationshipEntity.toDomain(): Relationship {
    return Relationship(
        id = id,
        person1Id = person1Id,
        person2Id = person2Id,
        type = RelationshipType.valueOf(type),
        marriageDate = marriageDate?.let { LocalDate.parse(it) },
        marriagePlace = if (marriageCity != null || marriageState != null || marriageCountry != null) {
            Location(marriageCity, marriageState, marriageCountry, marriageLatitude, marriageLongitude)
        } else null,
        divorceDate = divorceDate?.let { LocalDate.parse(it) },
        endDate = endDate?.let { LocalDate.parse(it) },
        notes = notes
    )
}

fun Relationship.toEntity(): RelationshipEntity {
    return RelationshipEntity(
        id = id,
        person1Id = person1Id,
        person2Id = person2Id,
        type = type.name,
        marriageDate = marriageDate?.toString(),
        marriageCity = marriagePlace?.city,
        marriageState = marriagePlace?.state,
        marriageCountry = marriagePlace?.country,
        marriageLatitude = marriagePlace?.latitude,
        marriageLongitude = marriagePlace?.longitude,
        divorceDate = divorceDate?.toString(),
        endDate = endDate?.toString(),
        notes = notes
    )
}
