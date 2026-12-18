package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.CategoryEntity
import com.example.data.local.SeedContent
import com.example.data.model.AiAnalysisReport
import com.example.data.model.AppNotification
import com.example.data.model.CollaborationRequest
import com.example.data.model.CollaboratorRole
import com.example.data.model.DemoUserProfile
import com.example.data.model.DifficultyLevel
import com.example.data.model.FearActionTopic
import com.example.data.model.GrowthRoadmapStep
import com.example.data.model.IdeaSubmission
import com.example.data.model.LearningGuide
import com.example.data.model.MarketResearchGuide
import com.example.data.model.Opportunity
import com.example.data.model.ReelContent
import com.example.data.model.SubmissionStatus
import com.example.data.model.SuccessStory
import com.example.data.model.TechExplorerTopic
import com.example.data.model.UserFeedbackItem
import com.example.data.repository.AiRepository
import com.example.data.repository.IdeaUnlockRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class ExploreSortOption(val label: String) {
    NEWEST("Newest"),
    TRENDING("Trending"),
    FEATURED("Featured"),
    LOWEST_INVESTMENT("Lowest Investment")
}

sealed interface AiUiState {
    data object Idle : AiUiState
    data object Loading : AiUiState
    data class Success(val report: AiAnalysisReport) : AiUiState
    data class Error(val message: String) : AiUiState
}

sealed interface ReelAiState {
    data object Idle : ReelAiState
    data object Loading : ReelAiState
    data class PreviewReady(val reel: ReelContent, val notice: String) : ReelAiState
}

class IdeaUnlockViewModel(
    private val repository: IdeaUnlockRepository,
    private val aiRepository: AiRepository
) : ViewModel() {

    init {
        viewModelScope.launch {
            repository.initializeDemoData()
        }
    }

    val isDarkTheme: StateFlow<Boolean> = repository.isDarkTheme
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    val demoUserProfile: StateFlow<DemoUserProfile> = repository.demoUserProfile
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            DemoUserProfile(
                name = "Aarav Mehta (Demo)",
                email = "founder.demo@ideaunlock.local",
                roleLabel = "Explorer (Local Demo)",
                bio = "Exploring low-investment and AI-assisted opportunities.",
                isSignedIn = true,
                isAdminUnlocked = false
            )
        )

    val allOpportunities: StateFlow<List<Opportunity>> = repository.opportunities
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val publishedOpportunities: StateFlow<List<Opportunity>> = repository.opportunities
        .combine(MutableStateFlow(Unit)) { list, _ -> list.filter { it.isPublished } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val categories: StateFlow<List<String>> = repository.categories
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allCategoriesRaw: StateFlow<List<CategoryEntity>> = repository.allCategoriesRaw
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bookmarkedIds: StateFlow<Set<String>> = repository.bookmarkedIds
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val recentlyViewedIds: StateFlow<List<String>> = repository.recentlyViewedIds
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val submissions: StateFlow<List<IdeaSubmission>> = repository.submissions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val collaborationRequests: StateFlow<List<CollaborationRequest>> = repository.collaborationRequests
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val successStories: StateFlow<List<SuccessStory>> = repository.successStories
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val notifications: StateFlow<List<AppNotification>> = repository.notifications
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val feedbackList: StateFlow<List<UserFeedbackItem>> = repository.feedbackList
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val roadmapSteps: StateFlow<List<GrowthRoadmapStep>> = repository.completedRoadmapSteps
        .combine(MutableStateFlow(SeedContent.roadmapSteps)) { doneSet, steps ->
            steps.map { it.copy(isCompleted = it.stepNumber in doneSet) }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SeedContent.roadmapSteps)

    val fearActionTopics: StateFlow<List<FearActionTopic>> = repository.completedFearTopics
        .combine(MutableStateFlow(SeedContent.fearActionTopics)) { doneSet, topics ->
            topics.map { it.copy(isCompleted = it.id in doneSet) }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SeedContent.fearActionTopics)

    val techExplorerTopics: List<TechExplorerTopic> = SeedContent.techExplorerTopics
    val marketResearchGuides: List<MarketResearchGuide> = SeedContent.marketResearchGuides
    val collaboratorRoles: List<CollaboratorRole> = SeedContent.collaboratorRoles
    val learningGuides: List<LearningGuide> = SeedContent.learningGuides

    // Explore Filter & Sort state
    private val _exploreSearchQuery = MutableStateFlow("")
    val exploreSearchQuery: StateFlow<String> = _exploreSearchQuery.asStateFlow()

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory: StateFlow<String> = _selectedCategory.asStateFlow()

    private val _selectedDifficulty = MutableStateFlow<DifficultyLevel?>(null)
    val selectedDifficulty: StateFlow<DifficultyLevel?> = _selectedDifficulty.asStateFlow()

    private val _selectedSort = MutableStateFlow(ExploreSortOption.NEWEST)
    val selectedSort: StateFlow<ExploreSortOption> = _selectedSort.asStateFlow()

    val filteredOpportunities: StateFlow<List<Opportunity>> = combine(
        publishedOpportunities,
        _exploreSearchQuery,
        _selectedCategory,
        _selectedDifficulty,
        _selectedSort
    ) { opps, query, category, difficulty, sort ->
        val q = query.trim().lowercase()
        val filtered = opps.filter { opp ->
            val matchesQuery = q.isBlank() ||
                opp.title.lowercase().contains(q) ||
                opp.shortSummary.lowercase().contains(q) ||
                opp.category.lowercase().contains(q) ||
                opp.potentialCustomers.lowercase().contains(q)
            val matchesCat = category == "All" || opp.category == category
            val matchesDiff = difficulty == null || opp.difficultyLevel == difficulty
            matchesQuery && matchesCat && matchesDiff
        }
        when (sort) {
            ExploreSortOption.NEWEST -> filtered.sortedByDescending { it.publishDate }
            ExploreSortOption.TRENDING -> filtered.sortedWith(
                compareByDescending<Opportunity> { it.isTrending }.thenByDescending { it.viewsCount }
            )
            ExploreSortOption.FEATURED -> filtered.sortedWith(
                compareByDescending<Opportunity> { it.isFeatured }.thenByDescending { it.publishDate }
            )
            ExploreSortOption.LOWEST_INVESTMENT -> filtered.sortedBy { it.investmentTierAmount }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // AI Analyzer state
    private val _aiUiState = MutableStateFlow<AiUiState>(AiUiState.Idle)
    val aiUiState: StateFlow<AiUiState> = _aiUiState.asStateFlow()

    private val _reelAiState = MutableStateFlow<ReelAiState>(ReelAiState.Idle)
    val reelAiState: StateFlow<ReelAiState> = _reelAiState.asStateFlow()

    private val _lastSubmission = MutableStateFlow<IdeaSubmission?>(null)
    val lastSubmission: StateFlow<IdeaSubmission?> = _lastSubmission.asStateFlow()

    val aiSetupNotice: String = aiRepository.setupNoticeMessage

    fun setExploreSearchQuery(query: String) {
        _exploreSearchQuery.value = query
    }

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun selectDifficulty(level: DifficultyLevel?) {
        _selectedDifficulty.value = level
    }

    fun selectSort(sort: ExploreSortOption) {
        _selectedSort.value = sort
    }

    fun toggleTheme() {
        viewModelScope.launch {
            repository.setDarkTheme(!isDarkTheme.value)
        }
    }

    fun toggleBookmark(opportunityId: String) {
        viewModelScope.launch {
            val isSaved = opportunityId in bookmarkedIds.value
            repository.toggleBookmark(opportunityId, isSaved)
        }
    }

    fun recordOpportunityView(opportunityId: String) {
        viewModelScope.launch {
            repository.recordView(opportunityId)
        }
    }

    fun toggleRoadmapStep(stepNumber: Int, completed: Boolean) {
        viewModelScope.launch {
            repository.toggleRoadmapStep(stepNumber, completed)
        }
    }

    fun toggleFearTopic(topicId: String, completed: Boolean) {
        viewModelScope.launch {
            repository.toggleFearTopic(topicId, completed)
        }
    }

    fun submitIdea(
        name: String,
        email: String,
        title: String,
        category: String,
        problem: String,
        explanation: String,
        targetCustomers: String,
        stage: String,
        expectedSupport: String,
        onSubmitted: (IdeaSubmission) -> Unit
    ) {
        viewModelScope.launch {
            val submission = repository.submitIdea(
                name, email, title, category, problem, explanation, targetCustomers, stage, expectedSupport
            )
            _lastSubmission.value = submission
            onSubmitted(submission)
        }
    }

    fun clearLastSubmission() {
        _lastSubmission.value = null
    }

    fun runAiIdeaAnalysis(
        ideaTitle: String,
        category: String,
        problemSolved: String,
        targetCustomers: String,
        detailedExplanation: String
    ) {
        viewModelScope.launch {
            _aiUiState.value = AiUiState.Loading
            try {
                val report = aiRepository.analyzeIdea(
                    ideaTitle, category, problemSolved, targetCustomers, detailedExplanation
                )
                _aiUiState.value = AiUiState.Success(report)
            } catch (e: Exception) {
                _aiUiState.value = AiUiState.Error(e.localizedMessage ?: "Failed to generate analysis.")
            }
        }
    }

    fun generateAiReelPreview(topicTitle: String, category: String, targetCustomers: String) {
        viewModelScope.launch {
            _reelAiState.value = ReelAiState.Loading
            val preview = aiRepository.generateReelScriptPreview(topicTitle, category, targetCustomers)
            _reelAiState.value = ReelAiState.PreviewReady(preview, aiRepository.setupNoticeMessage)
        }
    }

    fun resetReelAiState() {
        _reelAiState.value = ReelAiState.Idle
    }

    fun signInDemo(name: String, email: String) {
        viewModelScope.launch {
            repository.signInDemo(name.trim(), email.trim())
        }
    }

    fun signOutDemo() {
        viewModelScope.launch {
            repository.signOutDemo()
        }
    }

    fun updateDemoProfile(name: String, email: String, bio: String) {
        viewModelScope.launch {
            repository.updateDemoProfile(name.trim(), email.trim(), bio.trim())
        }
    }

    fun unlockAdminWithPasscode(passcode: String): Boolean {
        val valid = passcode.trim() == "UNLOCK2026"
        if (valid) {
            viewModelScope.launch { repository.setAdminUnlocked(true) }
        }
        return valid
    }

    fun lockAdminSession() {
        viewModelScope.launch { repository.setAdminUnlocked(false) }
    }

    // Admin actions
    fun upsertOpportunity(opportunity: Opportunity) {
        viewModelScope.launch { repository.upsertOpportunity(opportunity) }
    }

    fun deleteOpportunity(id: String) {
        viewModelScope.launch { repository.deleteOpportunity(id) }
    }

    fun toggleOpportunityPublished(opportunity: Opportunity) {
        viewModelScope.launch {
            repository.upsertOpportunity(opportunity.copy(isPublished = !opportunity.isPublished))
        }
    }

    fun toggleOpportunityFeatured(opportunity: Opportunity) {
        viewModelScope.launch {
            repository.upsertOpportunity(opportunity.copy(isFeatured = !opportunity.isFeatured))
        }
    }

    fun toggleOpportunityTrending(opportunity: Opportunity) {
        viewModelScope.launch {
            repository.upsertOpportunity(opportunity.copy(isTrending = !opportunity.isTrending))
        }
    }

    fun updateSubmissionReview(submissionId: String, status: SubmissionStatus, feedback: String) {
        viewModelScope.launch {
            repository.updateSubmissionReview(submissionId, status, feedback)
        }
    }

    fun upsertCategory(name: String, isActive: Boolean) {
        viewModelScope.launch { repository.upsertCategory(name, isActive) }
    }

    fun deleteCategory(name: String) {
        viewModelScope.launch { repository.deleteCategory(name) }
    }

    fun upsertSuccessStory(story: SuccessStory) {
        viewModelScope.launch { repository.upsertSuccessStory(story) }
    }

    fun deleteSuccessStory(id: String) {
        viewModelScope.launch { repository.deleteSuccessStory(id) }
    }

    fun submitCollaborationRequest(
        roleId: String,
        roleTitle: String,
        requesterName: String,
        skillsSummary: String,
        message: String
    ) {
        viewModelScope.launch {
            repository.submitCollaborationRequest(roleId, roleTitle, requesterName, skillsSummary, message)
        }
    }

    fun markAllNotificationsRead() {
        viewModelScope.launch { repository.markAllNotificationsRead() }
    }

    fun submitFeedback(userName: String, rating: Int, comment: String) {
        viewModelScope.launch { repository.submitFeedback(userName, rating, comment) }
    }

    fun saveCustomReelForOpportunity(opportunity: Opportunity, reel: ReelContent) {
        viewModelScope.launch { repository.updateOpportunityReel(opportunity, reel) }
    }

    companion object {
        fun provideFactory(
            repository: IdeaUnlockRepository,
            aiRepository: AiRepository
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return IdeaUnlockViewModel(repository, aiRepository) as T
            }
        }
    }
}
