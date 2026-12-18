package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RateReview
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.DemoUserProfile
import com.example.data.model.IdeaSubmission
import com.example.data.model.SubmissionStatus
import com.example.ui.components.DemoModeBanner
import com.example.ui.theme.DangerRose
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.EstimateAmber
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.VerifiedEmerald

@Composable
fun ProfileScreen(
    profile: DemoUserProfile,
    submissions: List<IdeaSubmission>,
    savedCount: Int,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onSignInDemo: (String, String) -> Unit,
    onSignOutDemo: () -> Unit,
    onUpdateProfile: (String, String, String) -> Unit,
    onUnlockAdmin: (String) -> Boolean,
    onOpenAdminDashboard: () -> Unit,
    onOpenFirebaseInfo: () -> Unit,
    onSubmitFeedback: (String, Int, String) -> Unit,
    onOpenLegal: (String) -> Unit
) {
    var showEditProfile by remember { mutableStateOf(false) }
    var showAdminGate by remember { mutableStateOf(false) }
    var showFeedbackDialog by remember { mutableStateOf(false) }
    var feedbackSubmittedBanner by remember { mutableStateOf(false) }

    var loginName by remember { mutableStateOf("") }
    var loginEmail by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("profile_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            DemoModeBanner(onLearnMoreClick = onOpenFirebaseInfo)
        }

        if (!profile.isSignedIn) {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Local Demo Sign-In / Registration", style = MaterialTheme.typography.titleLarge)
                        Text(
                            "Firebase Auth is not enabled. Create a local demo session on this device to personalize your profile and submissions.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        OutlinedTextField(value = loginName, onValueChange = { loginName = it }, label = { Text("Full Name") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                        OutlinedTextField(value = loginEmail, onValueChange = { loginEmail = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                        Button(
                            onClick = {
                                if (loginName.isNotBlank()) {
                                    onSignInDemo(loginName, loginEmail.ifBlank { "demo@ideaunlock.local" })
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Continue in Local Demo Mode")
                        }
                    }
                }
            }
        } else {
            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(1.dp, ElectricBlue.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Person, contentDescription = null, tint = ElectricCyan, modifier = Modifier.size(32.dp))
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(profile.name, style = MaterialTheme.typography.titleLarge)
                                Text(profile.email, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(profile.roleLabel, style = MaterialTheme.typography.labelSmall, color = NeonPurple)
                            }
                        }
                        Text(profile.bio, style = MaterialTheme.typography.bodyMedium)
                        Text("Saved Opportunities: $savedCount • Submitted Ideas: ${submissions.size}", style = MaterialTheme.typography.labelMedium, color = ElectricCyan)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = { showEditProfile = true }, modifier = Modifier.weight(1f)) {
                                Text("Edit Profile")
                            }
                            OutlinedButton(onClick = onSignOutDemo, modifier = Modifier.weight(1f)) {
                                Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Demo Logout")
                            }
                        }
                    }
                }
            }
        }

        // Appearance & Admin Panel Entry
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.DarkMode, contentDescription = null, tint = ElectricCyan)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Dark Navy Mode", style = MaterialTheme.typography.titleMedium)
                        }
                        Switch(checked = isDarkTheme, onCheckedChange = { onToggleTheme() })
                    }

                    Button(
                        onClick = {
                            if (profile.isAdminUnlocked) onOpenAdminDashboard() else showAdminGate = true
                        },
                        modifier = Modifier.fillMaxWidth().testTag("open_admin_dashboard_btn"),
                        colors = ButtonDefaults.buttonColors(containerColor = NeonPurple)
                    ) {
                        Icon(Icons.Default.AdminPanelSettings, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (profile.isAdminUnlocked) "Open Admin Dashboard" else "Admin Dashboard (Auth Required)")
                    }

                    OutlinedButton(
                        onClick = { showFeedbackDialog = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.RateReview, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Send App Feedback")
                    }
                    if (feedbackSubmittedBanner) {
                        Text("Thank you! Feedback saved locally in Demo Mode.", style = MaterialTheme.typography.bodySmall, color = VerifiedEmerald)
                    }
                }
            }
        }

        // My Submitted Ideas & Status Tracking
        item {
            Text("My Submitted Ideas & Status Tracking", style = MaterialTheme.typography.titleLarge)
        }

        if (submissions.isEmpty()) {
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                ) {
                    Text(
                        "You haven't submitted any ideas yet. Tap 'Submit Idea' in the bottom bar to share an idea privately.",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(16.dp),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            items(submissions, key = { it.submissionId }) { sub ->
                val statusColor = when (sub.status) {
                    SubmissionStatus.PENDING -> EstimateAmber
                    SubmissionStatus.UNDER_REVIEW -> ElectricBlue
                    SubmissionStatus.ACCEPTED_FOR_EXPLORATION -> VerifiedEmerald
                    SubmissionStatus.FEEDBACK_SENT -> NeonPurple
                    SubmissionStatus.REJECTED -> DangerRose
                }
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(sub.submissionId, style = MaterialTheme.typography.labelSmall, color = ElectricCyan)
                            Surface(shape = RoundedCornerShape(8.dp), color = statusColor.copy(alpha = 0.18f)) {
                                Text(
                                    text = sub.status.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = statusColor,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                        Text(sub.ideaTitle, style = MaterialTheme.typography.titleMedium)
                        Text("${sub.category} • Stage: ${sub.developmentStage}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        if (sub.adminFeedback.isNotBlank()) {
                            Surface(shape = RoundedCornerShape(10.dp), color = NeonPurple.copy(alpha = 0.12f)) {
                                Text(
                                    text = "Admin Feedback: ${sub.adminFeedback}",
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Legal links
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                TextButton(onClick = { onOpenLegal("privacy") }) { Text("Privacy Policy") }
                TextButton(onClick = { onOpenLegal("terms") }) { Text("Terms of Use") }
            }
        }
    }

    if (showEditProfile) {
        var name by remember { mutableStateOf(profile.name) }
        var email by remember { mutableStateOf(profile.email) }
        var bio by remember { mutableStateOf(profile.bio) }
        AlertDialog(
            onDismissRequest = { showEditProfile = false },
            title = { Text("Edit Local Demo Profile") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") }, singleLine = true)
                    OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, singleLine = true)
                    OutlinedTextField(value = bio, onValueChange = { bio = it }, label = { Text("Bio") }, minLines = 2)
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (name.isNotBlank()) {
                        onUpdateProfile(name, email, bio)
                        showEditProfile = false
                    }
                }) { Text("Save") }
            },
            dismissButton = { TextButton(onClick = { showEditProfile = false }) { Text("Cancel") } }
        )
    }

    if (showAdminGate) {
        var passcode by remember { mutableStateOf("") }
        var errorText by remember { mutableStateOf<String?>(null) }
        AlertDialog(
            onDismissRequest = { showAdminGate = false },
            icon = { Icon(Icons.Default.Shield, contentDescription = null, tint = NeonPurple) },
            title = { Text("Admin Authentication") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "Only authorized Admin accounts can manage opportunities, submissions, and analytics. Demo Admin Passcode: UNLOCK2026",
                        style = MaterialTheme.typography.bodySmall
                    )
                    OutlinedTextField(
                        value = passcode,
                        onValueChange = { passcode = it; errorText = null },
                        label = { Text("Admin Passcode") },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier.testTag("admin_passcode_input")
                    )
                    if (errorText != null) {
                        Text(errorText!!, style = MaterialTheme.typography.bodySmall, color = DangerRose)
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (onUnlockAdmin(passcode)) {
                            showAdminGate = false
                            onOpenAdminDashboard()
                        } else {
                            errorText = "Invalid Admin passcode. Use UNLOCK2026 for demo."
                        }
                    },
                    modifier = Modifier.testTag("admin_unlock_confirm_btn")
                ) { Text("Unlock Admin") }
            },
            dismissButton = { TextButton(onClick = { showAdminGate = false }) { Text("Cancel") } }
        )
    }

    if (showFeedbackDialog) {
        var rating by remember { mutableIntStateOf(5) }
        var comment by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showFeedbackDialog = false },
            title = { Text("Share Feedback on IDEA UNLOCK") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        (1..5).forEach { r ->
                            FilterChip(
                                selected = rating == r,
                                onClick = { rating = r },
                                label = { Text("$r★") }
                            )
                        }
                    }
                    OutlinedTextField(
                        value = comment,
                        onValueChange = { comment = it },
                        label = { Text("Your suggestions or feedback") },
                        minLines = 3
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (comment.isNotBlank()) {
                        onSubmitFeedback(profile.name, rating, comment)
                        feedbackSubmittedBanner = true
                        showFeedbackDialog = false
                    }
                }) { Text("Submit") }
            },
            dismissButton = { TextButton(onClick = { showFeedbackDialog = false }) { Text("Cancel") } }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LegalScreen(
    docType: String,
    onBack: () -> Unit
) {
    val isPrivacy = docType == "privacy"
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isPrivacy) "Privacy Policy" else "Terms of Use") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = if (isPrivacy) "IDEA UNLOCK Privacy Policy" else "IDEA UNLOCK Terms of Use",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.Bold)
                )
            }
            item {
                val paragraphs = if (isPrivacy) {
                    listOf(
                        "1. Local Demo Storage Notice: When running in Local Demo Mode without Firebase, your profile, bookmarks, roadmap progress, and submitted ideas are stored exclusively on your device via Room SQLite and DataStore.",
                        "2. Protection of Private Idea Submissions: Ideas submitted through 'Submit Your Idea' are marked private by default. They are reviewed solely for evaluation, feedback, and guidance and are never automatically published without your explicit permission.",
                        "3. Collaborator Privacy: Personal emails or contact numbers are not publicly exposed on collaborator listings.",
                        "4. Cloud Upgrade (Optional): Enabling Firebase Firestore and Google Sign-In in AI Studio transitions storage to your provisioned cloud project governed by Firestore Security Rules."
                    )
                } else {
                    listOf(
                        "1. Educational & Discovery Purpose: IDEA UNLOCK provides business opportunity research, startup frameworks, Reel scripts, and educational guides for informational purposes.",
                        "2. No Profit or Success Guarantee: Entrepreneurship carries financial and operational risk. Revenue figures, estimates, and AI preview reports do not guarantee profit or business success.",
                        "3. Verified Facts vs Estimates: Users should independently verify government schemes, licenses, pricing, and local regulations before committing capital.",
                        "4. Intellectual Property & Creator Ethics: Use generated Reel scripts responsibly and respect third-party trademarks and platform policies."
                    )
                }
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    paragraphs.forEach { p ->
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                        ) {
                            Text(p, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(14.dp))
                        }
                    }
                }
            }
        }
    }
}
