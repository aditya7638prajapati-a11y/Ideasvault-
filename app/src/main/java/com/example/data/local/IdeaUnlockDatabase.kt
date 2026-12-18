package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        OpportunityEntity::class,
        SubmissionEntity::class,
        BookmarkEntity::class,
        RecentlyViewedEntity::class,
        RoadmapProgressEntity::class,
        FearProgressEntity::class,
        CollaborationRequestEntity::class,
        SuccessStoryEntity::class,
        CategoryEntity::class,
        NotificationEntity::class,
        UserFeedbackEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class IdeaUnlockDatabase : RoomDatabase() {
    abstract fun opportunityDao(): OpportunityDao
    abstract fun submissionDao(): SubmissionDao
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun recentlyViewedDao(): RecentlyViewedDao
    abstract fun progressDao(): ProgressDao
    abstract fun collaborationDao(): CollaborationDao
    abstract fun successStoryDao(): SuccessStoryDao
    abstract fun categoryDao(): CategoryDao
    abstract fun notificationDao(): NotificationDao
    abstract fun feedbackDao(): FeedbackDao

    suspend fun seedIfEmpty() {
        if (categoryDao().count() == 0) {
            categoryDao().upsertAll(SeedContent.defaultCategories)
        }
        if (opportunityDao().count() == 0) {
            opportunityDao().upsertAll(SeedContent.initialOpportunities)
        }
        if (successStoryDao().count() == 0) {
            successStoryDao().upsertAll(SeedContent.initialSuccessStories)
        }
        if (notificationDao().count() == 0) {
            notificationDao().upsertAll(SeedContent.initialNotifications)
        }
    }

    companion object {
        @Volatile
        private var INSTANCE: IdeaUnlockDatabase? = null

        fun getInstance(context: Context): IdeaUnlockDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    IdeaUnlockDatabase::class.java,
                    "idea_unlock_demo.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
