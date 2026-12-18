package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface OpportunityDao {
    @Query("SELECT * FROM opportunities ORDER BY publishDate DESC")
    fun observeAll(): Flow<List<OpportunityEntity>>

    @Query("SELECT COUNT(*) FROM opportunities")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: OpportunityEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<OpportunityEntity>)

    @Query("DELETE FROM opportunities WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("UPDATE opportunities SET viewsCount = viewsCount + 1 WHERE id = :id")
    suspend fun incrementViews(id: String)
}

@Dao
interface SubmissionDao {
    @Query("SELECT * FROM submissions ORDER BY submittedAt DESC")
    fun observeAll(): Flow<List<SubmissionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: SubmissionEntity)

    @Query("UPDATE submissions SET status = :status, adminFeedback = :feedback WHERE submissionId = :submissionId")
    suspend fun updateReview(submissionId: String, status: String, feedback: String)
}

@Dao
interface BookmarkDao {
    @Query("SELECT * FROM bookmarks ORDER BY savedAt DESC")
    fun observeAll(): Flow<List<BookmarkEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(item: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE opportunityId = :opportunityId")
    suspend fun remove(opportunityId: String)
}

@Dao
interface RecentlyViewedDao {
    @Query("SELECT * FROM recently_viewed ORDER BY viewedAt DESC LIMIT 12")
    fun observeRecent(): Flow<List<RecentlyViewedEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun recordView(item: RecentlyViewedEntity)
}

@Dao
interface ProgressDao {
    @Query("SELECT * FROM roadmap_progress")
    fun observeRoadmapProgress(): Flow<List<RoadmapProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertRoadmapProgress(item: RoadmapProgressEntity)

    @Query("SELECT * FROM fear_progress")
    fun observeFearProgress(): Flow<List<FearProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFearProgress(item: FearProgressEntity)
}

@Dao
interface CollaborationDao {
    @Query("SELECT * FROM collaboration_requests ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<CollaborationRequestEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: CollaborationRequestEntity)
}

@Dao
interface SuccessStoryDao {
    @Query("SELECT * FROM success_stories ORDER BY publishDate DESC")
    fun observeAll(): Flow<List<SuccessStoryEntity>>

    @Query("SELECT COUNT(*) FROM success_stories")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: SuccessStoryEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<SuccessStoryEntity>)

    @Query("DELETE FROM success_stories WHERE id = :id")
    suspend fun deleteById(id: String)
}

@Dao
interface CategoryDao {
    @Query("SELECT * FROM categories ORDER BY name ASC")
    fun observeAll(): Flow<List<CategoryEntity>>

    @Query("SELECT COUNT(*) FROM categories")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(item: CategoryEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<CategoryEntity>)

    @Query("DELETE FROM categories WHERE name = :name")
    suspend fun deleteByName(name: String)
}

@Dao
interface NotificationDao {
    @Query("SELECT * FROM notifications")
    fun observeAll(): Flow<List<NotificationEntity>>

    @Query("SELECT COUNT(*) FROM notifications")
    suspend fun count(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(items: List<NotificationEntity>)

    @Query("UPDATE notifications SET isRead = 1")
    suspend fun markAllRead()
}

@Dao
interface FeedbackDao {
    @Query("SELECT * FROM user_feedback ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<UserFeedbackEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: UserFeedbackEntity)
}
