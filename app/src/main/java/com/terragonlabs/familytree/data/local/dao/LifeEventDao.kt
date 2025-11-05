package com.terragonlabs.familytree.data.local.dao

import androidx.room.*
import com.terragonlabs.familytree.data.local.entities.LifeEventEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LifeEventDao {
    @Query("SELECT * FROM life_events ORDER BY date DESC")
    fun getAllEvents(): Flow<List<LifeEventEntity>>

    @Query("SELECT * FROM life_events WHERE id = :eventId")
    fun getEventById(eventId: String): Flow<LifeEventEntity?>

    @Query("SELECT * FROM life_events WHERE personId = :personId ORDER BY date ASC")
    fun getEventsByPerson(personId: String): Flow<List<LifeEventEntity>>

    @Query("SELECT * FROM life_events WHERE type = :eventType ORDER BY date DESC")
    fun getEventsByType(eventType: String): Flow<List<LifeEventEntity>>

    @Query("""
        SELECT * FROM life_events
        WHERE date BETWEEN :startDate AND :endDate
        ORDER BY date ASC
    """)
    fun getEventsBetweenDates(startDate: String, endDate: String): Flow<List<LifeEventEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEvent(event: LifeEventEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEvents(events: List<LifeEventEntity>)

    @Update
    suspend fun updateEvent(event: LifeEventEntity)

    @Delete
    suspend fun deleteEvent(event: LifeEventEntity)

    @Query("DELETE FROM life_events WHERE id = :eventId")
    suspend fun deleteEventById(eventId: String)

    @Query("SELECT COUNT(*) FROM life_events")
    fun getEventCount(): Flow<Int>
}
