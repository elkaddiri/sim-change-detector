package com.terragonlabs.familytree.di

import android.content.Context
import androidx.room.Room
import com.terragonlabs.familytree.data.local.FamilyTreeDatabase
import com.terragonlabs.familytree.data.local.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideFamilyTreeDatabase(
        @ApplicationContext context: Context
    ): FamilyTreeDatabase {
        return Room.databaseBuilder(
            context,
            FamilyTreeDatabase::class.java,
            FamilyTreeDatabase.DATABASE_NAME
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun providePersonDao(database: FamilyTreeDatabase): PersonDao {
        return database.personDao()
    }

    @Provides
    @Singleton
    fun provideRelationshipDao(database: FamilyTreeDatabase): RelationshipDao {
        return database.relationshipDao()
    }

    @Provides
    @Singleton
    fun provideLifeEventDao(database: FamilyTreeDatabase): LifeEventDao {
        return database.lifeEventDao()
    }

    @Provides
    @Singleton
    fun providePhotoDao(database: FamilyTreeDatabase): PhotoDao {
        return database.photoDao()
    }
}
