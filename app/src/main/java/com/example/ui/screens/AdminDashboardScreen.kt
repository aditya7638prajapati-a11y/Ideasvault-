package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecondaryScrollableTabRow
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.CategoryEntity
import com.example.data.model.CollaborationRequest
import com.example.data.model.DemoUserProfile
import com.example.data.model.DifficultyLevel
import com.example.data.model.IdeaSubmission
import com.example.data.model.Opportunity
import com.example.data.model.ReelContent
import com.example.data.model.SubmissionStatus
import com.example.data.model.SuccessStory
import com.example.data.model.UserFeedbackItem
import com.example.data.model.VerificationStatus
import com.example.ui.theme.DangerRose
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.VerifiedEmerald
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen(
    isAdminUnlocked: Boolean,
    opportunities: List<Opportunity>,
    submissions: List<IdeaSubmission>,
    categories: List<CategoryEntity>,
    stories: List<SuccessStory>,
    collabRequests: List<CollaborationRequest>,
    feedbackList: List<UserFeedbackItem>,
    demoUser: DemoUserProfile,
    bookmarkedCount: Int,
    onUpsertOpportunity: (Opportunity) -> Unit,
    onDeleteOpportunity: (String) -> Unit,
    onTogglePublished: (Opportunity) -> Unit,
    onToggleFeatured: (Opportunity) -> Unit,
    onToggleTrending: (Opportunity) -> Unit,
    onUpdateSubmissionReview: (String, SubmissionStatus, String) -> Unit,
    onUpsertCategory: (String, Boolean) -> Unit,
    onDeleteCategory: (String) -> Unit,
    onUpsertStory: (SuccessStory) -> Unit,
    onDeleteStory: (String) -> Unit,
    onLockAdmin: () -> Unit,
    onBack: () -> Unit
) {
    if (!isAdminUnlocked) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Restricted Access") },
                    navigationIcon = {
                        IconButton(onClick = onBack) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                        }
                    }
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(innerPadding).padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(Icons.Default.Lock, contentDescription = null, tint = DangerRose)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Admin authentication required.", style = MaterialTheme.typography.titleMedium)
            }
        }
        return
    }

    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Analytics", "Opportunities", "Submissions", "Stories & Cats", "Users")

    var editingOpp by remember { mutableStateOf<Opportunity?>(null) }
    var showNewOppDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Admin Dashboard") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                },
                actions = {
                    TextButton(onClick = {
                        onLockAdmin()
                        onBack()
                    }) { Text("Lock") }
                }
            )
        },
        floatingActionButton = {
            if (selectedTab == 1) {
                FloatingActionButton(
                    onClick = { showNewOppDialog = true },
                    containerColor = ElectricBlue,
                    modifier = Modifier.testTag("admin_add_opportunity_fab")
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Opportunity")
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("admin_dashboard_screen")
        ) {
            SecondaryScrollableTabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }

            when (selectedTab) {
                0 -> AdminAnalyticsTab(opportunities, submissions, stories, collabRequests, bookmarkedCount)
                1 -> AdminOpportunitiesTab(
                    opportunities = opportunities,
                    onEdit = { editingOpp = it },
                    onDelete = onDeleteOpportunity,
                    onTogglePublished = onTogglePublished,
                    onToggleFeatured = onToggleFeatured,
                    onToggleTrending = onToggleTrending
                )
                2 -> AdminSubmissionsTab(submissions, onUpdateSubmissionReview)
                3 -> AdminStoriesAndCategoriesTab(
                    categories = categories,
                    stories = stories,
                    onUpsertCategory = onUpsertCategory,
                    onDeleteCategory = onDeleteCategory,
                    onUpsertStory = onUpsertStory,
                    onDeleteStory = onDeleteStory
                )
                4 -> AdminUsersTab(demoUser, collabRequests, feedbackList)
            }
        }
    }

    if (showNewOppDialog || editingOpp != null) {
        OpportunityEditorDialog(
            initial = editingOpp,
            categories = categories.map { it.name }.ifEmpty { listOf("Business Ideas", "Startup Ideas", "AI Ideas") },
            onDismiss = {
                showNewOppDialog = false
                editingOpp = null
            },
            onSave = { saved ->
                onUpsertOpportunity(saved)
                showNewOppDialog = false
                editingOpp = null
            }
        )
    }
}

@Composable
private fun AdminAnalyticsTab(
    opportunities: List<Opportunity>,
    submissions: List<IdeaSubmission>,
    stories: List<SuccessStory>,
    collabRequests: List<CollaborationRequest>,
    bookmarkedCount: Int
) {
    val totalViews = opportunities.sumOf { it.viewsCount }
    val publishedCount = opportunities.count { it.isPublished }
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text("Platform Analytics (Local Demo Telemetry)", style = MaterialTheme.typography.titleMedium, color = ElectricCyan)
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                StatCard("Opportunities", "${opportunities.size} ($publishedCount live)", Modifier.weight(1f))
                StatCard("Total Views", "$totalViews", Modifier.weight(1f))
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                StatCard("Submissions", "${submissions.size}", Modifier.weight(1f))
                StatCard("Bookmarks", "$bookmarkedCount", Modifier.weight(1f))
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                StatCard("Case Studies", "${stories.size}", Modifier.weight(1f))
                StatCard("Collab Reqs", "${collabRequests.size}", Modifier.weight(1f))
            }
        }
        item {
            Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Submissions by Status", style = MaterialTheme.typography.titleSmall)
                    SubmissionStatus.entries.forEach { st ->
                        val count = submissions.count { it.status == st }
                        Text("• ${st.label}: $count", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.height(4.dp))
            Text(value, style = MaterialTheme.typography.headlineMedium, color = ElectricCyan)
        }
    }
}

@Composable
private fun AdminOpportunitiesTab(
    opportunities: List<Opportunity>,
    onEdit: (Opportunity) -> Unit,
    onDelete: (String) -> Unit,
    onTogglePublished: (Opportunity) -> Unit,
    onToggleFeatured: (Opportunity) -> Unit,
    onToggleTrending: (Opportunity) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(opportunities, key = { it.id }) { opp ->
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(opp.title, style = MaterialTheme.typography.titleMedium)
                            Text("${opp.category} • ${opp.publishDate}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        IconButton(onClick = { onEdit(opp) }) {
                            Icon(Icons.Default.Edit, contentDescription = "Edit Opportunity")
                        }
                        IconButton(onClick = { onDelete(opp.id) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete Opportunity", tint = DangerRose)
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(selected = opp.isPublished, onClick = { onTogglePublished(opp) }, label = { Text(if (opp.isPublished) "Published" else "Draft") })
                        FilterChip(selected = opp.isFeatured, onClick = { onToggleFeatured(opp) }, label = { Text("Featured") })
                        FilterChip(selected = opp.isTrending, onClick = { onToggleTrending(opp) }, label = { Text("Trending") })
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(64.dp)) }
    }
}

@Composable
private fun AdminSubmissionsTab(
    submissions: List<IdeaSubmission>,
    onUpdateReview: (String, SubmissionStatus, String) -> Unit
) {
    var reviewing by remember { mutableStateOf<IdeaSubmission?>(null) }

    if (submissions.isEmpty()) {
        Column(modifier = Modifier.fillMaxSize().padding(32.dp), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
            Text("No user idea submissions yet.", style = MaterialTheme.typography.titleMedium)
        }
        return
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        items(submissions, key = { it.submissionId }) { sub ->
            Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("${sub.submissionId} • ${sub.status.label}", style = MaterialTheme.typography.labelSmall, color = ElectricCyan)
                    Text(sub.ideaTitle, style = MaterialTheme.typography.titleMedium)
                    Text("By ${sub.submitterName} • ${sub.category}", style = MaterialTheme.typography.bodySmall)
                    Text("Problem: ${sub.problemSolved}", style = MaterialTheme.typography.bodySmall)
                    if (sub.adminFeedback.isNotBlank()) {
                        Text("Feedback: ${sub.adminFeedback}", style = MaterialTheme.typography.bodySmall, color = NeonPurple)
                    }
                    OutlinedButton(onClick = { reviewing = sub }) {
                        Text("Review & Update Status")
                    }
                }
            }
        }
    }

    if (reviewing != null) {
        var selectedStatus by remember(reviewing) { mutableStateOf(reviewing!!.status) }
        var feedback by remember(reviewing) { mutableStateOf(reviewing!!.adminFeedback) }
        AlertDialog(
            onDismissRequest = { reviewing = null },
            title = { Text("Review ${reviewing!!.submissionId}") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(reviewing!!.ideaTitle, style = MaterialTheme.typography.titleSmall)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(SubmissionStatus.entries) { st ->
                            FilterChip(selected = selectedStatus == st, onClick = { selectedStatus = st }, label = { Text(st.label) })
                        }
                    }
                    OutlinedTextField(value = feedback, onValueChange = { feedback = it }, label = { Text("Admin Feedback") }, minLines = 3)
                }
            },
            confirmButton = {
                Button(onClick = {
                    onUpdateReview(reviewing!!.submissionId, selectedStatus, feedback)
                    reviewing = null
                }) { Text("Save Review") }
            },
            dismissButton = { TextButton(onClick = { reviewing = null }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun AdminStoriesAndCategoriesTab(
    categories: List<CategoryEntity>,
    stories: List<SuccessStory>,
    onUpsertCategory: (String, Boolean) -> Unit,
    onDeleteCategory: (String) -> Unit,
    onUpsertStory: (SuccessStory) -> Unit,
    onDeleteStory: (String) -> Unit
) {
    var newCategory by remember { mutableStateOf("") }
    var newStoryTitle by remember { mutableStateOf("") }
    var newStorySummary by remember { mutableStateOf("") }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Manage Categories", style = MaterialTheme.typography.titleMedium)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = newCategory, onValueChange = { newCategory = it }, label = { Text("New Category") }, modifier = Modifier.weight(1f), singleLine = true)
                Button(onClick = {
                    if (newCategory.isNotBlank()) {
                        onUpsertCategory(newCategory, true)
                        newCategory = ""
                    }
                }) { Text("Add") }
            }
        }
        items(categories, key = { it.name }) { cat ->
            Card(shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
                Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(cat.name, modifier = Modifier.weight(1f))
                    Switch(checked = cat.isActive, onCheckedChange = { onUpsertCategory(cat.name, it) })
                    IconButton(onClick = { onDeleteCategory(cat.name) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete Category", tint = DangerRose)
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(6.dp))
            Text("Manage Success Stories", style = MaterialTheme.typography.titleMedium)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(value = newStoryTitle, onValueChange = { newStoryTitle = it }, label = { Text("Story Title") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(value = newStorySummary, onValueChange = { newStorySummary = it }, label = { Text("Story Summary") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
                Button(onClick = {
                    if (newStoryTitle.isNotBlank() && newStorySummary.isNotBlank()) {
                        onUpsertStory(
                            SuccessStory(
                                id = "story_" + UUID.randomUUID().toString().take(6),
                                title = newStoryTitle.trim(),
                                storyType = "Startup Journey",
                                companyOrSubject = "Admin Published Case Study",
                                summary = newStorySummary.trim(),
                                keyTakeaways = listOf("Customer validation first", "Sustainable unit economics"),
                                sourceNote = "Added via IDEA UNLOCK Admin Dashboard",
                                publishDate = "2026-12-18",
                                isPublished = true
                            )
                        )
                        newStoryTitle = ""
                        newStorySummary = ""
                    }
                }) { Text("Publish Story") }
            }
        }

        items(stories, key = { it.id }) { story ->
            Card(shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
                Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(story.title, style = MaterialTheme.typography.titleSmall)
                        Text(story.storyType, style = MaterialTheme.typography.bodySmall, color = ElectricCyan)
                    }
                    IconButton(onClick = { onDeleteStory(story.id) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete Story", tint = DangerRose)
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminUsersTab(
    demoUser: DemoUserProfile,
    collabRequests: List<CollaborationRequest>,
    feedbackList: List<UserFeedbackItem>
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Demo User Account", style = MaterialTheme.typography.titleMedium)
            Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(demoUser.name, style = MaterialTheme.typography.titleSmall)
                    Text(demoUser.email, style = MaterialTheme.typography.bodySmall)
                    Text("Session: ${if (demoUser.isSignedIn) "Active" else "Signed Out"} • ${demoUser.roleLabel}", style = MaterialTheme.typography.labelSmall, color = VerifiedEmerald)
                }
            }
        }
        item { Text("Collaboration Requests (${collabRequests.size})", style = MaterialTheme.typography.titleMedium) }
        items(collabRequests, key = { it.id }) { req ->
            Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("${req.requesterName} -> ${req.roleTitle}", style = MaterialTheme.typography.titleSmall)
                    Text("Skills: ${req.skillsSummary}", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
        item { Text("User Feedback (${feedbackList.size})", style = MaterialTheme.typography.titleMedium) }
        items(feedbackList, key = { it.id }) { fb ->
            Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("${fb.userName} • ${fb.rating}★", style = MaterialTheme.typography.titleSmall)
                    Text(fb.comment, style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
private fun OpportunityEditorDialog(
    initial: Opportunity?,
    categories: List<String>,
    onDismiss: () -> Unit,
    onSave: (Opportunity) -> Unit
) {
    var title by remember { mutableStateOf(initial?.title.orEmpty()) }
    var summary by remember { mutableStateOf(initial?.shortSummary.orEmpty()) }
    var description by remember { mutableStateOf(initial?.description.orEmpty()) }
    var category by remember { mutableStateOf(initial?.category ?: categories.first()) }
    var investment by remember { mutableStateOf(initial?.requiredInvestment ?: "₹10,000 – ₹25,000") }
    var customers by remember { mutableStateOf(initial?.potentialCustomers ?: "Local SMBs & Students") }
    var reelHook by remember { mutableStateOf(initial?.reelContent?.hook ?: "Here's an overlooked opportunity you can validate this week.") }
    var reelScript30 by remember { mutableStateOf(initial?.reelContent?.script30Sec ?: "[0-4s] HOOK: ...\n[4-24s] VALUE: ...\n[24-30s] CTA: Follow IDEA UNLOCK.") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initial == null) "Publish New Opportunity" else "Edit Opportunity") },
        text = {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                item { OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Title *") }, singleLine = true) }
                item { OutlinedTextField(value = summary, onValueChange = { summary = it }, label = { Text("Short Summary *") }, minLines = 2) }
                item { OutlinedTextField(value = description, onValueChange = { description = it }, label = { Text("Full Description") }, minLines = 2) }
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(categories) { cat ->
                            FilterChip(selected = category == cat, onClick = { category = cat }, label = { Text(cat) })
                        }
                    }
                }
                item { OutlinedTextField(value = investment, onValueChange = { investment = it }, label = { Text("Required Investment") }, singleLine = true) }
                item { OutlinedTextField(value = customers, onValueChange = { customers = it }, label = { Text("Potential Customers") }, singleLine = true) }
                item { OutlinedTextField(value = reelHook, onValueChange = { reelHook = it }, label = { Text("Reel Hook") }, minLines = 2) }
                item { OutlinedTextField(value = reelScript30, onValueChange = { reelScript30 = it }, label = { Text("30s Reel Script") }, minLines = 3) }
            }
        },
        confirmButton = {
            Button(onClick = {
                if (title.isNotBlank() && summary.isNotBlank()) {
                    val opp = Opportunity(
                        id = initial?.id ?: "opp_" + UUID.randomUUID().toString().take(6),
                        title = title.trim(),
                        shortSummary = summary.trim(),
                        description = description.ifBlank { summary }.trim(),
                        category = category,
                        requiredInvestment = investment.trim(),
                        investmentTierAmount = initial?.investmentTierAmount ?: 10000L,
                        potentialCustomers = customers.trim(),
                        difficultyLevel = initial?.difficultyLevel ?: DifficultyLevel.BEGINNER,
                        benefits = initial?.benefits ?: listOf("Lean startup validation", "Clear customer pain point"),
                        risks = initial?.risks ?: listOf("Requires local demand validation before scaling"),
                        howToStart = initial?.howToStart ?: listOf("Interview 5 customers", "Launch small pilot"),
                        growthStrategy = initial?.growthStrategy ?: listOf("Use educational Reels and local referrals"),
                        verifiedFacts = initial?.verifiedFacts ?: listOf("Admin curated opportunity framework"),
                        estimatedClaims = initial?.estimatedClaims ?: listOf("Estimated investment & ROI depend on city and execution."),
                        verificationStatus = initial?.verificationStatus ?: VerificationStatus.ESTIMATE,
                        relevantLinks = initial?.relevantLinks ?: emptyList(),
                        publishDate = initial?.publishDate ?: "2026-12-18",
                        isFeatured = initial?.isFeatured ?: false,
                        isTrending = initial?.isTrending ?: false,
                        isPublished = initial?.isPublished ?: true,
                        isBusinessPlan = initial?.isBusinessPlan ?: true,
                        isTechDiscovery = initial?.isTechDiscovery ?: false,
                        viewsCount = initial?.viewsCount ?: 1,
                        reelContent = ReelContent(
                            videoTitle = title.trim(),
                            hook = reelHook.trim(),
                            script30Sec = reelScript30.trim(),
                            script60Sec = initial?.reelContent?.script60Sec ?: reelScript30.trim(),
                            caption = initial?.reelContent?.caption ?: "${summary.trim()}\n\nExplore more on IDEA UNLOCK.",
                            hashtags = initial?.reelContent?.hashtags ?: listOf("#IdeaUnlock", "#StartupIdeas"),
                            callToAction = initial?.reelContent?.callToAction ?: "Save this idea on IDEA UNLOCK.",
                            suggestedScenes = initial?.reelContent?.suggestedScenes ?: listOf("Hook shot", "Demo overlay"),
                            thumbnailText = title.trim().take(22).uppercase()
                        )
                    )
                    onSave(opp)
                }
            }) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
