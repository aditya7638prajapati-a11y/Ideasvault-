package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "opportunities")
data class OpportunityEntity(
    @PrimaryKey val id: String,
    val title: String,
    val shortSummary: String,
    val description: String,
    val category: String,
    val requiredInvestment: String,
    val investmentTierAmount: Long,
    val potentialCustomers: String,
    val difficultyLevel: String,
    val benefitsJoined: String,
    val risksJoined: String,
    val howToStartJoined: String,
    val growthStrategyJoined: String,
    val verifiedFactsJoined: String,
    val estimatedClaimsJoined: String,
    val verificationStatus: String,
    val relevantLinksJoined: String,
    val publishDate: String,
    val isFeatured: Boolean,
    val isTrending: Boolean,
    val isPublished: Boolean,
    val isBusinessPlan: Boolean,
    val isTechDiscovery: Boolean,
    val viewsCount: Int,
    val reelVideoTitle: String,
    val reelHook: String,
    val reelScript30: String,
    val reelScript60: String,
    val reelCaption: String,
    val reelHashtagsJoined: String,
    val reelCta: String,
    val reelScenesJoined: String,
    val reelThumbnailText: String
)

@Entity(tableName = "submissions")
data class SubmissionEntity(
    @PrimaryKey val submissionId: String,
    val submitterName: String,
    val submitterEmail: String,
    val ideaTitle: String,
    val category: String,
    val problemSolved: String,
    val detailedExplanation: String,
    val targetCustomers: String,
    val developmentStage: String,
    val expectedSupport: String,
    val status: String,
    val adminFeedback: String,
    val submittedAt: Long,
    val isPrivate: Boolean
)

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val opportunityId: String,
    val savedAt: Long
)

@Entity(tableName = "recently_viewed")
data class RecentlyViewedEntity(
    @PrimaryKey val opportunityId: String,
    val viewedAt: Long
)

@Entity(tableName = "roadmap_progress")
data class RoadmapProgressEntity(
    @PrimaryKey val stepNumber: Int,
    val isCompleted: Boolean
)

@Entity(tableName = "fear_progress")
data class FearProgressEntity(
    @PrimaryKey val topicId: String,
    val isCompleted: Boolean
)

@Entity(tableName = "collaboration_requests")
data class CollaborationRequestEntity(
    @PrimaryKey val id: String,
    val roleId: String,
    val roleTitle: String,
    val requesterName: String,
    val skillsSummary: String,
    val message: String,
    val status: String,
    val createdAt: Long
)

@Entity(tableName = "success_stories")
data class SuccessStoryEntity(
    @PrimaryKey val id: String,
    val title: String,
    val storyType: String,
    val companyOrSubject: String,
    val summary: String,
    val keyTakeawaysJoined: String,
    val sourceNote: String,
    val publishDate: String,
    val isPublished: Boolean
)

@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey val name: String,
    val isActive: Boolean
)

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey val id: String,
    val title: String,
    val message: String,
    val timestampLabel: String,
    val isRead: Boolean
)

@Entity(tableName = "user_feedback")
data class UserFeedbackEntity(
    @PrimaryKey val id: String,
    val userName: String,
    val rating: Int,
    val comment: String,
    val createdAt: Long
)
