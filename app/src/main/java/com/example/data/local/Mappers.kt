package com.example.data.local

import com.example.data.model.AppNotification
import com.example.data.model.CollaborationRequest
import com.example.data.model.DifficultyLevel
import com.example.data.model.IdeaSubmission
import com.example.data.model.Opportunity
import com.example.data.model.ReelContent
import com.example.data.model.SubmissionStatus
import com.example.data.model.SuccessStory
import com.example.data.model.UserFeedbackItem
import com.example.data.model.VerificationStatus

fun OpportunityEntity.toDomain(): Opportunity {
    val difficulty = DifficultyLevel.entries.firstOrNull { it.name == difficultyLevel } ?: DifficultyLevel.BEGINNER
    val verification = VerificationStatus.entries.firstOrNull { it.name == verificationStatus } ?: VerificationStatus.ESTIMATE
    return Opportunity(
        id = id,
        title = title,
        shortSummary = shortSummary,
        description = description,
        category = category,
        requiredInvestment = requiredInvestment,
        investmentTierAmount = investmentTierAmount,
        potentialCustomers = potentialCustomers,
        difficultyLevel = difficulty,
        benefits = SeedContent.split(benefitsJoined),
        risks = SeedContent.split(risksJoined),
        howToStart = SeedContent.split(howToStartJoined),
        growthStrategy = SeedContent.split(growthStrategyJoined),
        verifiedFacts = SeedContent.split(verifiedFactsJoined),
        estimatedClaims = SeedContent.split(estimatedClaimsJoined),
        verificationStatus = verification,
        relevantLinks = SeedContent.split(relevantLinksJoined),
        publishDate = publishDate,
        isFeatured = isFeatured,
        isTrending = isTrending,
        isPublished = isPublished,
        isBusinessPlan = isBusinessPlan,
        isTechDiscovery = isTechDiscovery,
        viewsCount = viewsCount,
        reelContent = ReelContent(
            videoTitle = reelVideoTitle,
            hook = reelHook,
            script30Sec = reelScript30,
            script60Sec = reelScript60,
            caption = reelCaption,
            hashtags = SeedContent.split(reelHashtagsJoined),
            callToAction = reelCta,
            suggestedScenes = SeedContent.split(reelScenesJoined),
            thumbnailText = reelThumbnailText
        )
    )
}

fun Opportunity.toEntity(): OpportunityEntity = OpportunityEntity(
    id = id,
    title = title,
    shortSummary = shortSummary,
    description = description,
    category = category,
    requiredInvestment = requiredInvestment,
    investmentTierAmount = investmentTierAmount,
    potentialCustomers = potentialCustomers,
    difficultyLevel = difficultyLevel.name,
    benefitsJoined = SeedContent.join(benefits),
    risksJoined = SeedContent.join(risks),
    howToStartJoined = SeedContent.join(howToStart),
    growthStrategyJoined = SeedContent.join(growthStrategy),
    verifiedFactsJoined = SeedContent.join(verifiedFacts),
    estimatedClaimsJoined = SeedContent.join(estimatedClaims),
    verificationStatus = verificationStatus.name,
    relevantLinksJoined = SeedContent.join(relevantLinks),
    publishDate = publishDate,
    isFeatured = isFeatured,
    isTrending = isTrending,
    isPublished = isPublished,
    isBusinessPlan = isBusinessPlan,
    isTechDiscovery = isTechDiscovery,
    viewsCount = viewsCount,
    reelVideoTitle = reelContent.videoTitle,
    reelHook = reelContent.hook,
    reelScript30 = reelContent.script30Sec,
    reelScript60 = reelContent.script60Sec,
    reelCaption = reelContent.caption,
    reelHashtagsJoined = SeedContent.join(reelContent.hashtags),
    reelCta = reelContent.callToAction,
    reelScenesJoined = SeedContent.join(reelContent.suggestedScenes),
    reelThumbnailText = reelContent.thumbnailText
)

fun SubmissionEntity.toDomain(): IdeaSubmission = IdeaSubmission(
    submissionId = submissionId,
    submitterName = submitterName,
    submitterEmail = submitterEmail,
    ideaTitle = ideaTitle,
    category = category,
    problemSolved = problemSolved,
    detailedExplanation = detailedExplanation,
    targetCustomers = targetCustomers,
    developmentStage = developmentStage,
    expectedSupport = expectedSupport,
    status = SubmissionStatus.entries.firstOrNull { it.name == status } ?: SubmissionStatus.PENDING,
    adminFeedback = adminFeedback,
    submittedAt = submittedAt,
    isPrivate = isPrivate
)

fun IdeaSubmission.toEntity(): SubmissionEntity = SubmissionEntity(
    submissionId = submissionId,
    submitterName = submitterName,
    submitterEmail = submitterEmail,
    ideaTitle = ideaTitle,
    category = category,
    problemSolved = problemSolved,
    detailedExplanation = detailedExplanation,
    targetCustomers = targetCustomers,
    developmentStage = developmentStage,
    expectedSupport = expectedSupport,
    status = status.name,
    adminFeedback = adminFeedback,
    submittedAt = submittedAt,
    isPrivate = isPrivate
)

fun CollaborationRequestEntity.toDomain(): CollaborationRequest = CollaborationRequest(
    id = id,
    roleId = roleId,
    roleTitle = roleTitle,
    requesterName = requesterName,
    skillsSummary = skillsSummary,
    message = message,
    status = status,
    createdAt = createdAt
)

fun SuccessStoryEntity.toDomain(): SuccessStory = SuccessStory(
    id = id,
    title = title,
    storyType = storyType,
    companyOrSubject = companyOrSubject,
    summary = summary,
    keyTakeaways = SeedContent.split(keyTakeawaysJoined),
    sourceNote = sourceNote,
    publishDate = publishDate,
    isPublished = isPublished
)

fun NotificationEntity.toDomain(): AppNotification = AppNotification(
    id = id,
    title = title,
    message = message,
    timestampLabel = timestampLabel,
    isRead = isRead
)

fun UserFeedbackEntity.toDomain(): UserFeedbackItem = UserFeedbackItem(
    id = id,
    userName = userName,
    rating = rating,
    comment = comment,
    createdAt = createdAt
)
