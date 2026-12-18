package com.example.data.repository

import com.example.data.local.BookmarkEntity
import com.example.data.local.CategoryEntity
import com.example.data.local.CollaborationRequestEntity
import com.example.data.local.FearProgressEntity
import com.example.data.local.IdeaUnlockDatabase
import com.example.data.local.RecentlyViewedEntity
import com.example.data.local.RoadmapProgressEntity
import com.example.data.local.SeedContent
import com.example.data.local.SuccessStoryEntity
import com.example.data.local.UserFeedbackEntity
import com.example.data.local.UserPreferencesDataStore
import com.example.data.local.toDomain
import com.example.data.local.toEntity
import com.example.data.model.AppNotification
import com.example.data.model.CollaborationRequest
import com.example.data.model.DemoUserProfile
import com.example.data.model.IdeaSubmission
import com.example.data.model.Opportunity
import com.example.data.model.ReelContent
import com.example.data.model.SubmissionStatus
import com.example.data.model.SuccessStory
import com.example.data.model.UserFeedbackItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

class IdeaUnlockRepository(
    private val db: IdeaUnlockDatabase,
    private val prefs: UserPreferencesDataStore
) {
    suspend fun initializeDemoData() {
        db.seedIfEmpty()
    }

    val isDarkTheme: Flow<Boolean> = prefs.isDarkTheme
    val demoUserProfile: Flow<DemoUserProfile> = prefs.demoUserProfile

    val opportunities: Flow<List<Opportunity>> = db.opportunityDao().observeAll()
        .map { list -> list.map { it.toDomain() } }

    val submissions: Flow<List<IdeaSubmission>> = db.submissionDao().observeAll()
        .map { list -> list.map { it.toDomain() } }

    val bookmarkedIds: Flow<Set<String>> = db.bookmarkDao().observeAll()
        .map { list -> list.map { it.opportunityId }.toSet() }

    val recentlyViewedIds: Flow<List<String>> = db.recentlyViewedDao().observeRecent()
        .map { list -> list.map { it.opportunityId } }

    val completedRoadmapSteps: Flow<Set<Int>> = db.progressDao().observeRoadmapProgress()
        .map { list -> list.filter { it.isCompleted }.map { it.stepNumber }.toSet() }

    val completedFearTopics: Flow<Set<String>> = db.progressDao().observeFearProgress()
        .map { list -> list.filter { it.isCompleted }.map { it.topicId }.toSet() }

    val collaborationRequests: Flow<List<CollaborationRequest>> = db.collaborationDao().observeAll()
        .map { list -> list.map { it.toDomain() } }

    val successStories: Flow<List<SuccessStory>> = db.successStoryDao().observeAll()
        .map { list -> list.map { it.toDomain() } }

    val categories: Flow<List<String>> = db.categoryDao().observeAll()
        .map { list -> list.filter { it.isActive }.map { it.name } }

    val allCategoriesRaw: Flow<List<CategoryEntity>> = db.categoryDao().observeAll()

    val notifications: Flow<List<AppNotification>> = db.notificationDao().observeAll()
        .map { list -> list.map { it.toDomain() } }

    val feedbackList: Flow<List<UserFeedbackItem>> = db.feedbackDao().observeAll()
        .map { list -> list.map { it.toDomain() } }

    suspend fun setDarkTheme(enabled: Boolean) = prefs.setDarkTheme(enabled)

    suspend fun signInDemo(name: String, email: String) = prefs.signInDemo(name, email)

    suspend fun signOutDemo() = prefs.signOutDemo()

    suspend fun updateDemoProfile(name: String, email: String, bio: String) =
        prefs.updateDemoProfile(name, email, bio)

    suspend fun setAdminUnlocked(unlocked: Boolean) = prefs.setAdminUnlocked(unlocked)

    suspend fun toggleBookmark(opportunityId: String, currentlyBookmarked: Boolean) {
        if (currentlyBookmarked) {
            db.bookmarkDao().remove(opportunityId)
        } else {
            db.bookmarkDao().save(BookmarkEntity(opportunityId, System.currentTimeMillis()))
        }
    }

    suspend fun recordView(opportunityId: String) {
        db.recentlyViewedDao().recordView(
            RecentlyViewedEntity(opportunityId = opportunityId, viewedAt = System.currentTimeMillis())
        )
        db.opportunityDao().incrementViews(opportunityId)
    }

    suspend fun toggleRoadmapStep(stepNumber: Int, completed: Boolean) {
        db.progressDao().upsertRoadmapProgress(RoadmapProgressEntity(stepNumber, completed))
    }

    suspend fun toggleFearTopic(topicId: String, completed: Boolean) {
        db.progressDao().upsertFearProgress(FearProgressEntity(topicId, completed))
    }

    suspend fun submitIdea(
        name: String,
        email: String,
        title: String,
        category: String,
        problem: String,
        explanation: String,
        targetCustomers: String,
        stage: String,
        expectedSupport: String
    ): IdeaSubmission {
        val code = "IU-" + UUID.randomUUID().toString().take(6).uppercase()
        val submission = IdeaSubmission(
            submissionId = code,
            submitterName = name.trim(),
            submitterEmail = email.trim(),
            ideaTitle = title.trim(),
            category = category,
            problemSolved = problem.trim(),
            detailedExplanation = explanation.trim(),
            targetCustomers = targetCustomers.trim(),
            developmentStage = stage,
            expectedSupport = expectedSupport.trim(),
            status = SubmissionStatus.PENDING,
            adminFeedback = "",
            submittedAt = System.currentTimeMillis(),
            isPrivate = true
        )
        db.submissionDao().upsert(submission.toEntity())
        return submission
    }

    suspend fun updateSubmissionReview(
        submissionId: String,
        status: SubmissionStatus,
        feedback: String
    ) {
        db.submissionDao().updateReview(submissionId, status.name, feedback.trim())
    }

    suspend fun upsertOpportunity(opportunity: Opportunity) {
        db.opportunityDao().upsert(opportunity.toEntity())
    }

    suspend fun updateOpportunityReel(opportunity: Opportunity, newReel: ReelContent) {
        db.opportunityDao().upsert(opportunity.copy(reelContent = newReel).toEntity())
    }

    suspend fun deleteOpportunity(id: String) {
        db.opportunityDao().deleteById(id)
    }

    suspend fun upsertCategory(name: String, isActive: Boolean) {
        db.categoryDao().upsert(CategoryEntity(name.trim(), isActive))
    }

    suspend fun deleteCategory(name: String) {
        db.categoryDao().deleteByName(name)
    }

    suspend fun upsertSuccessStory(story: SuccessStory) {
        db.successStoryDao().upsert(
            SuccessStoryEntity(
                id = story.id,
                title = story.title,
                storyType = story.storyType,
                companyOrSubject = story.companyOrSubject,
                summary = story.summary,
                keyTakeawaysJoined = SeedContent.join(story.keyTakeaways),
                sourceNote = story.sourceNote,
                publishDate = story.publishDate,
                isPublished = story.isPublished
            )
        )
    }

    suspend fun deleteSuccessStory(id: String) {
        db.successStoryDao().deleteById(id)
    }

    suspend fun submitCollaborationRequest(
        roleId: String,
        roleTitle: String,
        requesterName: String,
        skillsSummary: String,
        message: String
    ) {
        db.collaborationDao().insert(
            CollaborationRequestEntity(
                id = "collab_req_" + UUID.randomUUID().toString().take(6),
                roleId = roleId,
                roleTitle = roleTitle,
                requesterName = requesterName.trim(),
                skillsSummary = skillsSummary.trim(),
                message = message.trim(),
                status = "Request Logged (Local Demo)",
                createdAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun markAllNotificationsRead() {
        db.notificationDao().markAllRead()
    }

    suspend fun submitFeedback(userName: String, rating: Int, comment: String) {
        db.feedbackDao().insert(
            UserFeedbackEntity(
                id = "fb_" + UUID.randomUUID().toString().take(6),
                userName = userName.trim(),
                rating = rating.coerceIn(1, 5),
                comment = comment.trim(),
                createdAt = System.currentTimeMillis()
            )
        )
    }
}
