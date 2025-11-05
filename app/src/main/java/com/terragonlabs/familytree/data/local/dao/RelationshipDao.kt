package com.terragonlabs.familytree.data.local.dao

import androidx.room.*
import com.terragonlabs.familytree.data.local.entities.RelationshipEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RelationshipDao {
    @Query("SELECT * FROM relationships")
    fun getAllRelationships(): Flow<List<RelationshipEntity>>

    @Query("SELECT * FROM relationships WHERE id = :relationshipId")
    fun getRelationshipById(relationshipId: String): Flow<RelationshipEntity?>

    @Query("""
        SELECT * FROM relationships
        WHERE (person1Id = :personId OR person2Id = :personId)
        AND type = :type
    """)
    fun getRelationshipsByPersonAndType(personId: String, type: String): Flow<List<RelationshipEntity>>

    @Query("""
        SELECT * FROM relationships
        WHERE person1Id = :personId OR person2Id = :personId
    """)
    fun getRelationshipsByPerson(personId: String): Flow<List<RelationshipEntity>>

    @Query("""
        SELECT * FROM relationships
        WHERE (person1Id = :personId OR person2Id = :personId)
        AND type = 'SPOUSE'
    """)
    fun getSpouseRelationships(personId: String): Flow<List<RelationshipEntity>>

    @Query("""
        SELECT * FROM relationships
        WHERE person1Id = :parentId AND type = 'PARENT_CHILD'
    """)
    fun getChildrenRelationships(parentId: String): Flow<List<RelationshipEntity>>

    @Query("""
        SELECT * FROM relationships
        WHERE person2Id = :childId AND type = 'PARENT_CHILD'
    """)
    fun getParentRelationships(childId: String): Flow<List<RelationshipEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRelationship(relationship: RelationshipEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRelationships(relationships: List<RelationshipEntity>)

    @Update
    suspend fun updateRelationship(relationship: RelationshipEntity)

    @Delete
    suspend fun deleteRelationship(relationship: RelationshipEntity)

    @Query("DELETE FROM relationships WHERE id = :relationshipId")
    suspend fun deleteRelationshipById(relationshipId: String)
}
