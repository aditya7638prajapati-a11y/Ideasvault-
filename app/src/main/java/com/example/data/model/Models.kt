package com.example.data.model

enum class IdeaCategory(val label: String) {
    BUSINESS("Business Ideas"),
    STARTUP("Startup Ideas"),
    TECHNOLOGY("Technology Ideas"),
    AI("AI Ideas"),
    ONLINE_BUSINESS("Online Business"),
    OFFLINE_BUSINESS("Offline Business"),
    LOW_INVESTMENT("Low-Investment Ideas"),
    RURAL_BUSINESS("Rural Business"),
    STUDENT_IDEAS("Student Ideas"),
    FUTURE_OPPORTUNITIES("Future Opportunities")
}

enum class DifficultyLevel(val label: String) {
    BEGINNER("Beginner"),
    INTERMEDIATE("Intermediate"),
    ADVANCED("Advanced")
}

enum class SubmissionStatus(val label: String) {
    PENDING("Pending"),
    UNDER_REVIEW("Under Review"),
    ACCEPTED_FOR_EXPLORATION("Accepted for Exploration"),
    FEEDBACK_SENT("Feedback Sent"),
    REJECTED("Rejected")
}

enum class VerificationStatus(val label: String) {
    VERIFIED("Verified Information"),
    ESTIMATE("Analyst Estimate"),
    MIXED("Verified Core + Estimates")
}

data class Opportunity(
    val id: String,
    val title: String,
    val shortSummary: String,
    val description: String,
    val category: String,
    val requiredInvestment: String,
    val investmentTierAmount: Long, // used for sorting by lowest investment
    val potentialCustomers: String,
    val difficultyLevel: DifficultyLevel,
    val benefits: List<String>,
    val risks: List<String>,
    val howToStart: List<String>,
    val growthStrategy: List<String>,
    val verifiedFacts: List<String>,
    val estimatedClaims: List<String>,
    val verificationStatus: VerificationStatus,
    val relevantLinks: List<String>,
    val publishDate: String,
    val isFeatured: Boolean,
    val isTrending: Boolean,
    val isPublished: Boolean,
    val isBusinessPlan: Boolean,
    val isTechDiscovery: Boolean,
    val viewsCount: Int,
    val reelContent: ReelContent
)

data class ReelContent(
    val videoTitle: String,
    val hook: String,
    val script30Sec: String,
    val script60Sec: String,
    val caption: String,
    val hashtags: List<String>,
    val callToAction: String,
    val suggestedScenes: List<String>,
    val thumbnailText: String
)

data class IdeaSubmission(
    val submissionId: String,
    val submitterName: String,
    val submitterEmail: String,
    val ideaTitle: String,
    val category: String,
    val problemSolved: String,
    val detailedExplanation: String,
    val targetCustomers: String,
    val developmentStage: String,
    val expectedSupport: String,
    val status: SubmissionStatus,
    val adminFeedback: String,
    val submittedAt: Long,
    val isPrivate: Boolean = true
)

data class AiAnalysisReport(
    val isDemoPreview: Boolean = true,
    val setupNotice: String,
    val ideaTitle: String,
    val problemBeingSolved: String,
    val targetAudience: String,
    val marketDemandAssessment: String,
    val competitionOverview: String,
    val businessPotential: String,
    val possibleRevenueModels: List<String>,
    val requiredResources: List<String>,
    val challenges: List<String>,
    val risks: List<String>,
    val firstFiveSteps: List<String>,
    val growthPossibilities: List<String>,
    val assumptionsRequiringResearch: List<String>
)

data class GrowthRoadmapStep(
    val stepNumber: Int,
    val title: String,
    val summary: String,
    val keyActions: List<String>,
    val milestoneQuestion: String,
    val isCompleted: Boolean = false
)

data class FearActionTopic(
    val id: String,
    val title: String,
    val mindsetShift: String,
    val practicalExercise: String,
    val actionPlanToday: String,
    val isCompleted: Boolean = false
)

data class TechExplorerTopic(
    val id: String,
    val domain: String,
    val title: String,
    val hindiExplanation: String,
    val englishSummary: String,
    val realWorldUseCases: List<String>,
    val starterTools: List<String>
)

data class MarketResearchGuide(
    val id: String,
    val title: String,
    val subtitle: String,
    val checklist: List<String>,
    val keyQuestions: List<String>,
    val templateNotes: String
)

data class CollaboratorRole(
    val id: String,
    val roleTitle: String,
    val opportunityArea: String,
    val skillsNeeded: List<String>,
    val commitment: String,
    val region: String
)

data class CollaborationRequest(
    val id: String,
    val roleId: String,
    val roleTitle: String,
    val requesterName: String,
    val skillsSummary: String,
    val message: String,
    val status: String,
    val createdAt: Long
)

data class SuccessStory(
    val id: String,
    val title: String,
    val storyType: String, // Startup Journey, Innovative Business, Small Business Growth, Lesson from Failure
    val companyOrSubject: String,
    val summary: String,
    val keyTakeaways: List<String>,
    val sourceNote: String,
    val publishDate: String,
    val isPublished: Boolean = true
)

data class LearningGuide(
    val id: String,
    val pillar: String,
    val title: String,
    val readTimeMinutes: Int,
    val keyTakeaways: List<String>,
    val fullGuide: String
)

data class AppNotification(
    val id: String,
    val title: String,
    val message: String,
    val timestampLabel: String,
    val isRead: Boolean = false
)

data class UserFeedbackItem(
    val id: String,
    val userName: String,
    val rating: Int,
    val comment: String,
    val createdAt: Long
)

data class DemoUserProfile(
    val name: String,
    val email: String,
    val roleLabel: String,
    val bio: String,
    val isSignedIn: Boolean,
    val isAdminUnlocked: Boolean
)
