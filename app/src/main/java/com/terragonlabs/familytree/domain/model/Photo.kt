package com.terragonlabs.familytree.domain.model

import java.time.LocalDate

data class Photo(
    val id: String,
    val uri: String,
    val title: String? = null,
    val description: String? = null,
    val dateTaken: LocalDate? = null,
    val location: Location? = null,
    val taggedPeople: List<String> = emptyList(),
    val albumIds: List<String> = emptyList(),
    val uploadedAt: Long = System.currentTimeMillis()
)

data class Album(
    val id: String,
    val name: String,
    val description: String? = null,
    val coverPhotoUri: String? = null,
    val photoCount: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)

data class PhotoGalleryFilter(
    val personId: String? = null,
    val albumId: String? = null,
    val startDate: LocalDate? = null,
    val endDate: LocalDate? = null,
    val location: Location? = null
)
