package com.example.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.data.model.IdeaSubmission
import com.example.ui.components.IdeaUnlockLogoMark
import com.example.ui.screens.AdminDashboardScreen
import com.example.ui.screens.AiAnalyzerScreen
import com.example.ui.screens.CollaboratorsScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.FearToActionScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LearningCenterScreen
import com.example.ui.screens.LegalScreen
import com.example.ui.screens.MarketResearchScreen
import com.example.ui.screens.OpportunityDetailScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.ReelStudioScreen
import com.example.ui.screens.RoadmapScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.screens.SubmitIdeaScreen
import com.example.ui.screens.SuccessStoriesScreen
import com.example.ui.screens.TechExplorerScreen
import com.example.ui.theme.ElectricCyan
import com.example.ui.viewmodel.IdeaUnlockViewModel

private data class BottomTabItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IdeaUnlockApp(viewModel: IdeaUnlockViewModel) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val isDarkTheme by viewModel.isDarkTheme.collectAsStateWithLifecycle()
    val profile by viewModel.demoUserProfile.collectAsStateWithLifecycle()
    val allOpportunities by viewModel.allOpportunities.collectAsStateWithLifecycle()
    val publishedOpportunities by viewModel.publishedOpportunities.collectAsStateWithLifecycle()
    val filteredOpportunities by viewModel.filteredOpportunities.collectAsStateWithLifecycle()
    val categories by viewModel.categories.collectAsStateWithLifecycle()
    val allCategoriesRaw by viewModel.allCategoriesRaw.collectAsStateWithLifecycle()
    val bookmarkedIds by viewModel.bookmarkedIds.collectAsStateWithLifecycle()
    val recentlyViewedIds by viewModel.recentlyViewedIds.collectAsStateWithLifecycle()
    val submissions by viewModel.submissions.collectAsStateWithLifecycle()
    val collabRequests by viewModel.collaborationRequests.collectAsStateWithLifecycle()
    val successStories by viewModel.successStories.collectAsStateWithLifecycle()
    val notifications by viewModel.notifications.collectAsStateWithLifecycle()
    val feedbackList by viewModel.feedbackList.collectAsStateWithLifecycle()
    val roadmapSteps by viewModel.roadmapSteps.collectAsStateWithLifecycle()
    val fearActionTopics by viewModel.fearActionTopics.collectAsStateWithLifecycle()
    val searchQuery by viewModel.exploreSearchQuery.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val selectedDifficulty by viewModel.selectedDifficulty.collectAsStateWithLifecycle()
    val selectedSort by viewModel.selectedSort.collectAsStateWithLifecycle()
    val aiUiState by viewModel.aiUiState.collectAsStateWithLifecycle()
    val reelAiState by viewModel.reelAiState.collectAsStateWithLifecycle()
    val lastSubmission by viewModel.lastSubmission.collectAsStateWithLifecycle()

    var showGlobalSearch by remember { mutableStateOf(false) }
    var showNotifications by remember { mutableStateOf(false) }
    var showFirebaseInfo by remember { mutableStateOf(false) }
    var analyzerPrefill by remember { mutableStateOf<IdeaSubmission?>(null) }

    val bottomTabs = listOf(
        BottomTabItem("home", stringResource(R.string.nav_home), Icons.Filled.Home, Icons.Outlined.Home),
        BottomTabItem("explore", stringResource(R.string.nav_explore), Icons.Filled.Explore, Icons.Outlined.Explore),
        BottomTabItem("submit", stringResource(R.string.nav_submit), Icons.Filled.Lightbulb, Icons.Outlined.Lightbulb),
        BottomTabItem("saved", stringResource(R.string.nav_saved), Icons.Filled.Bookmark, Icons.Outlined.BookmarkBorder),
        BottomTabItem("profile", stringResource(R.string.nav_profile), Icons.Filled.Person, Icons.Outlined.Person)
    )
    val showPrimaryChrome = currentRoute in bottomTabs.map { it.route }
    val unreadCount = notifications.count { !it.isRead }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavigationRail = maxWidth >= 840.dp

        Scaffold(
            topBar = {
                if (showPrimaryChrome) {
                    TopAppBar(
                        title = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IdeaUnlockLogoMark(size = 32.dp)
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = "IDEA UNLOCK",
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        maxLines = 1
                                    )
                                    Text(
                                        text = stringResource(R.string.demo_mode_badge),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = ElectricCyan
                                    )
                                }
                            }
                        },
                        actions = {
                            IconButton(
                                onClick = { showGlobalSearch = true },
                                modifier = Modifier.testTag("global_search_btn")
                            ) {
                                Icon(Icons.Default.Search, contentDescription = stringResource(R.string.cd_search))
                            }
                            IconButton(
                                onClick = { showNotifications = true },
                                modifier = Modifier.testTag("notifications_btn")
                            ) {
                                BadgedBox(
                                    badge = {
                                        if (unreadCount > 0) {
                                            Badge { Text(unreadCount.toString()) }
                                        }
                                    }
                                ) {
                                    Icon(Icons.Default.Notifications, contentDescription = stringResource(R.string.cd_notifications))
                                }
                            }
                            IconButton(
                                onClick = { viewModel.toggleTheme() },
                                modifier = Modifier.testTag("theme_toggle_btn")
                            ) {
                                Icon(
                                    imageVector = if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                                    contentDescription = stringResource(R.string.cd_toggle_theme)
                                )
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    )
                }
            },
            bottomBar = {
                if (showPrimaryChrome && !useNavigationRail) {
                    NavigationBar(modifier = Modifier.testTag("bottom_nav_bar")) {
                        bottomTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = {
                                    navController.navigate(tab.route) {
                                        popUpTo("home") { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                                modifier = Modifier.testTag("nav_tab_${tab.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
                if (showPrimaryChrome && useNavigationRail) {
                    NavigationRail {
                        bottomTabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = {
                                    navController.navigate(tab.route) {
                                        popUpTo("home") { saveState = true }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) }
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = "home",
                    modifier = Modifier.weight(1f)
                ) {
                    composable("home") {
                        HomeScreen(
                            opportunities = publishedOpportunities,
                            bookmarkedIds = bookmarkedIds,
                            techTopics = viewModel.techExplorerTopics,
                            stories = successStories,
                            onExploreClick = {
                                navController.navigate("explore") {
                                    popUpTo("home") { saveState = true }
                                    launchSingleTop = true
                                }
                            },
                            onSubmitIdeaClick = {
                                navController.navigate("submit") {
                                    popUpTo("home") { saveState = true }
                                    launchSingleTop = true
                                }
                            },
                            onOpportunityClick = { id -> navController.navigate("detail/$id") },
                            onBookmarkToggle = { viewModel.toggleBookmark(it) },
                            onNavigateModule = { route ->
                                if (route == "ai_analyzer") {
                                    analyzerPrefill = null
                                }
                                navController.navigate(route)
                            },
                            onOpenFirebaseInfo = { showFirebaseInfo = true },
                            onOpenLegal = { doc -> navController.navigate("legal/$doc") }
                        )
                    }

                    composable("explore") {
                        ExploreScreen(
                            opportunities = filteredOpportunities,
                            categories = categories,
                            bookmarkedIds = bookmarkedIds,
                            searchQuery = searchQuery,
                            selectedCategory = selectedCategory,
                            selectedDifficulty = selectedDifficulty,
                            selectedSort = selectedSort,
                            onSearchQueryChange = viewModel::setExploreSearchQuery,
                            onSelectCategory = viewModel::selectCategory,
                            onSelectDifficulty = viewModel::selectDifficulty,
                            onSelectSort = viewModel::selectSort,
                            onOpportunityClick = { id -> navController.navigate("detail/$id") },
                            onBookmarkToggle = viewModel::toggleBookmark
                        )
                    }

                    composable("submit") {
                        SubmitIdeaScreen(
                            categories = categories,
                            defaultName = profile.name,
                            defaultEmail = profile.email,
                            lastSubmission = lastSubmission,
                            onSubmitIdea = { n, e, t, c, p, ex, tc, st, sup ->
                                viewModel.submitIdea(n, e, t, c, p, ex, tc, st, sup) {}
                            },
                            onAnalyzeSubmission = { sub ->
                                analyzerPrefill = sub
                                viewModel.runAiIdeaAnalysis(
                                    sub.ideaTitle, sub.category, sub.problemSolved, sub.targetCustomers, sub.detailedExplanation
                                )
                                navController.navigate("ai_analyzer")
                            },
                            onResetSubmission = viewModel::clearLastSubmission
                        )
                    }

                    composable("saved") {
                        SavedScreen(
                            opportunities = publishedOpportunities,
                            bookmarkedIds = bookmarkedIds,
                            recentlyViewedIds = recentlyViewedIds,
                            onOpportunityClick = { id -> navController.navigate("detail/$id") },
                            onBookmarkToggle = viewModel::toggleBookmark,
                            onExploreClick = {
                                navController.navigate("explore") {
                                    popUpTo("home") { saveState = true }
                                    launchSingleTop = true
                                }
                            }
                        )
                    }

                    composable("profile") {
                        ProfileScreen(
                            profile = profile,
                            submissions = submissions,
                            savedCount = bookmarkedIds.size,
                            isDarkTheme = isDarkTheme,
                            onToggleTheme = viewModel::toggleTheme,
                            onSignInDemo = viewModel::signInDemo,
                            onSignOutDemo = viewModel::signOutDemo,
                            onUpdateProfile = viewModel::updateDemoProfile,
                            onUnlockAdmin = viewModel::unlockAdminWithPasscode,
                            onOpenAdminDashboard = { navController.navigate("admin") },
                            onOpenFirebaseInfo = { showFirebaseInfo = true },
                            onSubmitFeedback = viewModel::submitFeedback,
                            onOpenLegal = { doc -> navController.navigate("legal/$doc") }
                        )
                    }

                    composable(
                        route = "detail/{id}",
                        arguments = listOf(navArgument("id") { type = NavType.StringType })
                    ) { entry ->
                        val id = entry.arguments?.getString("id").orEmpty()
                        val opp = publishedOpportunities.firstOrNull { it.id == id }
                            ?: allOpportunities.firstOrNull { it.id == id }
                        val related = publishedOpportunities.filter {
                            it.id != id && (it.category == opp?.category || it.isFeatured)
                        }.take(4)
                        OpportunityDetailScreen(
                            opportunity = opp,
                            relatedOpportunities = related,
                            isBookmarked = id in bookmarkedIds,
                            onBack = { navController.popBackStack() },
                            onBookmarkToggle = { viewModel.toggleBookmark(id) },
                            onOpenReelStudio = { oppId -> navController.navigate("reel_studio?oppId=$oppId") },
                            onRelatedClick = { relId -> navController.navigate("detail/$relId") },
                            onRecordedView = { viewModel.recordOpportunityView(id) }
                        )
                    }

                    composable(
                        route = "reel_studio?oppId={oppId}",
                        arguments = listOf(navArgument("oppId") {
                            type = NavType.StringType
                            nullable = true
                            defaultValue = null
                        })
                    ) { entry ->
                        val oppId = entry.arguments?.getString("oppId")
                        ReelStudioScreen(
                            opportunities = publishedOpportunities,
                            initialOpportunityId = oppId,
                            reelAiState = reelAiState,
                            aiSetupNotice = viewModel.aiSetupNotice,
                            onGenerateCustomPreview = viewModel::generateAiReelPreview,
                            onResetCustomPreview = viewModel::resetReelAiState,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable("ai_analyzer") {
                        AiAnalyzerScreen(
                            prefillSubmission = analyzerPrefill,
                            aiUiState = aiUiState,
                            aiSetupNotice = viewModel.aiSetupNotice,
                            onAnalyze = viewModel::runAiIdeaAnalysis,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable("roadmap") {
                        RoadmapScreen(
                            steps = roadmapSteps,
                            onToggleStep = viewModel::toggleRoadmapStep,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable("fear_to_action") {
                        FearToActionScreen(
                            topics = fearActionTopics,
                            onToggleTopic = viewModel::toggleFearTopic,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable("tech_explorer") {
                        TechExplorerScreen(
                            topics = viewModel.techExplorerTopics,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable("market_research") {
                        MarketResearchScreen(
                            guides = viewModel.marketResearchGuides,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable("collaborators") {
                        CollaboratorsScreen(
                            roles = viewModel.collaboratorRoles,
                            requests = collabRequests,
                            defaultName = profile.name,
                            onSendRequest = viewModel::submitCollaborationRequest,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable("success_stories") {
                        SuccessStoriesScreen(
                            stories = successStories,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable("learning_center") {
                        LearningCenterScreen(
                            guides = viewModel.learningGuides,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable("admin") {
                        AdminDashboardScreen(
                            isAdminUnlocked = profile.isAdminUnlocked,
                            opportunities = allOpportunities,
                            submissions = submissions,
                            categories = allCategoriesRaw,
                            stories = successStories,
                            collabRequests = collabRequests,
                            feedbackList = feedbackList,
                            demoUser = profile,
                            bookmarkedCount = bookmarkedIds.size,
                            onUpsertOpportunity = viewModel::upsertOpportunity,
                            onDeleteOpportunity = viewModel::deleteOpportunity,
                            onTogglePublished = viewModel::toggleOpportunityPublished,
                            onToggleFeatured = viewModel::toggleOpportunityFeatured,
                            onToggleTrending = viewModel::toggleOpportunityTrending,
                            onUpdateSubmissionReview = viewModel::updateSubmissionReview,
                            onUpsertCategory = viewModel::upsertCategory,
                            onDeleteCategory = viewModel::deleteCategory,
                            onUpsertStory = viewModel::upsertSuccessStory,
                            onDeleteStory = viewModel::deleteSuccessStory,
                            onLockAdmin = viewModel::lockAdminSession,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(
                        route = "legal/{docType}",
                        arguments = listOf(navArgument("docType") { type = NavType.StringType })
                    ) { entry ->
                        LegalScreen(
                            docType = entry.arguments?.getString("docType") ?: "privacy",
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }

    if (showGlobalSearch) {
        var globalQuery by remember { mutableStateOf("") }
        val results = publishedOpportunities.filter {
            globalQuery.isBlank() ||
                it.title.contains(globalQuery, ignoreCase = true) ||
                it.category.contains(globalQuery, ignoreCase = true) ||
                it.shortSummary.contains(globalQuery, ignoreCase = true)
        }.take(6)

        AlertDialog(
            onDismissRequest = { showGlobalSearch = false },
            title = { Text("Global Search") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = globalQuery,
                        onValueChange = { globalQuery = it },
                        label = { Text("Search opportunities & categories") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    LazyColumn(modifier = Modifier.height(240.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(results, key = { it.id }) { opp ->
                            Card(
                                modifier = Modifier.fillMaxWidth().clickable {
                                    showGlobalSearch = false
                                    navController.navigate("detail/${opp.id}")
                                },
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text(opp.category, style = MaterialTheme.typography.labelSmall, color = ElectricCyan)
                                    Text(opp.title, style = MaterialTheme.typography.titleSmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = { TextButton(onClick = { showGlobalSearch = false }) { Text("Close") } }
        )
    }

    if (showNotifications) {
        AlertDialog(
            onDismissRequest = { showNotifications = false },
            title = { Text("Notifications") },
            text = {
                LazyColumn(modifier = Modifier.height(260.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(notifications, key = { it.id }) { notif ->
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (notif.isRead) MaterialTheme.colorScheme.surfaceContainer else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                            )
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text("${notif.title} • ${notif.timestampLabel}", style = MaterialTheme.typography.titleSmall)
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(notif.message, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    viewModel.markAllNotificationsRead()
                    showNotifications = false
                }) { Text("Mark All Read") }
            },
            dismissButton = { TextButton(onClick = { showNotifications = false }) { Text("Close") } }
        )
    }

    if (showFirebaseInfo) {
        AlertDialog(
            onDismissRequest = { showFirebaseInfo = false },
            title = { Text("Local Demo Mode & Firebase Setup") },
            text = {
                Text(
                    "IDEA UNLOCK is currently running in Local Demo Mode using on-device Room SQLite and DataStore because Firebase setup was declined.\n\n" +
                        "• Data is saved only on this device (not synced across devices).\n" +
                        "• AI Idea Analyzer & custom Reel previews show clearly labeled template previews.\n\n" +
                        "To enable cloud Firestore sync, Google Sign-In, and live Gemini AI via Firebase AI Logic, ask me to enable Firebase setup in AI Studio.",
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = { TextButton(onClick = { showFirebaseInfo = false }) { Text("Got It") } }
        )
    }
}
