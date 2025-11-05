package com.terragonlabs.familytree.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.terragonlabs.familytree.data.local.dao.*
import com.terragonlabs.familytree.data.local.entities.*

@Database(
    entities = [
        PersonEntity::class,
        RelationshipEntity::class,
        LifeEventEntity::class,
        PhotoEntity::class,
        AlbumEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class FamilyTreeDatabase : RoomDatabase() {
    abstract fun personDao(): PersonDao
    abstract fun relationshipDao(): RelationshipDao
    abstract fun lifeEventDao(): LifeEventDao
    abstract fun photoDao(): PhotoDao

    companion object {
        const val DATABASE_NAME = "family_tree_db"
    }
}
