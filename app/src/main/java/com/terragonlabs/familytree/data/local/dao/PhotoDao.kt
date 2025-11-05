package com.terragonlabs.familytree.data.local.dao

import androidx.room.*
import com.terragonlabs.familytree.data.local.entities.AlbumEntity
import com.terragonlabs.familytree.data.local.entities.PhotoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PhotoDao {
    @Query("SELECT * FROM photos ORDER BY uploadedAt DESC")
    fun getAllPhotos(): Flow<List<PhotoEntity>>

    @Query("SELECT * FROM photos WHERE id = :photoId")
    fun getPhotoById(photoId: String): Flow<PhotoEntity?>

    @Query("SELECT * FROM photos WHERE :personId IN (SELECT value FROM json_each(taggedPeople))")
    fun getPhotosByPerson(personId: String): Flow<List<PhotoEntity>>

    @Query("""
        SELECT * FROM photos
        WHERE dateTaken BETWEEN :startDate AND :endDate
        ORDER BY dateTaken ASC
    """)
    fun getPhotosBetweenDates(startDate: String, endDate: String): Flow<List<PhotoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPhoto(photo: PhotoEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPhotos(photos: List<PhotoEntity>)

    @Update
    suspend fun updatePhoto(photo: PhotoEntity)

    @Delete
    suspend fun deletePhoto(photo: PhotoEntity)

    @Query("DELETE FROM photos WHERE id = :photoId")
    suspend fun deletePhotoById(photoId: String)

    @Query("SELECT COUNT(*) FROM photos")
    fun getPhotoCount(): Flow<Int>

    // Album operations
    @Query("SELECT * FROM albums ORDER BY createdAt DESC")
    fun getAllAlbums(): Flow<List<AlbumEntity>>

    @Query("SELECT * FROM albums WHERE id = :albumId")
    fun getAlbumById(albumId: String): Flow<AlbumEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlbum(album: AlbumEntity)

    @Update
    suspend fun updateAlbum(album: AlbumEntity)

    @Delete
    suspend fun deleteAlbum(album: AlbumEntity)
}
