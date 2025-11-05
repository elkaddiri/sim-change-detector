package com.terragonlabs.familytree.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.terragonlabs.familytree.data.local.Converters
import com.terragonlabs.familytree.domain.model.Location
import com.terragonlabs.familytree.domain.model.Photo
import java.time.LocalDate

@Entity(tableName = "photos")
@TypeConverters(Converters::class)
data class PhotoEntity(
    @PrimaryKey
    val id: String,
    val uri: String,
    val title: String?,
    val description: String?,
    val dateTaken: String?,
    val locationCity: String?,
    val locationState: String?,
    val locationCountry: String?,
    val locationLatitude: Double?,
    val locationLongitude: Double?,
    val taggedPeople: List<String>,
    val albumIds: List<String>,
    val uploadedAt: Long
)

fun PhotoEntity.toDomain(): Photo {
    return Photo(
        id = id,
        uri = uri,
        title = title,
        description = description,
        dateTaken = dateTaken?.let { LocalDate.parse(it) },
        location = if (locationCity != null || locationState != null || locationCountry != null) {
            Location(locationCity, locationState, locationCountry, locationLatitude, locationLongitude)
        } else null,
        taggedPeople = taggedPeople,
        albumIds = albumIds,
        uploadedAt = uploadedAt
    )
}

fun Photo.toEntity(): PhotoEntity {
    return PhotoEntity(
        id = id,
        uri = uri,
        title = title,
        description = description,
        dateTaken = dateTaken?.toString(),
        locationCity = location?.city,
        locationState = location?.state,
        locationCountry = location?.country,
        locationLatitude = location?.latitude,
        locationLongitude = location?.longitude,
        taggedPeople = taggedPeople,
        albumIds = albumIds,
        uploadedAt = uploadedAt
    )
}

@Entity(tableName = "albums")
data class AlbumEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String?,
    val coverPhotoUri: String?,
    val photoCount: Int,
    val createdAt: Long
)
