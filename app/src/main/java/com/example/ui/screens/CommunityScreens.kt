package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.CollaborationRequest
import com.example.data.model.CollaboratorRole
import com.example.data.model.LearningGuide
import com.example.data.model.SuccessStory
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.VerifiedEmerald

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CollaboratorsScreen(
    roles: List<CollaboratorRole>,
    requests: List<CollaborationRequest>,
    defaultName: String,
    onSendRequest: (roleId: String, roleTitle: String, name: String, skills: String, message: String) -> Unit,
    onBack: () -> Unit
) {
    var activeRole by remember { mutableStateOf<CollaboratorRole?>(null) }
    var reqName by remember(defaultName) { mutableStateOf(defaultName) }
    var reqSkills by remember { mutableStateOf("") }
    var reqMessage by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Find Collaborators") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding).testTag("collaborators_screen"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = ElectricBlue.copy(alpha = 0.1f),
                    border = BorderStroke(1.dp, ElectricBlue.copy(alpha = 0.35f))
                ) {
                    Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.Top) {
                        Icon(Icons.Default.Lock, contentDescription = null, tint = ElectricBlue, modifier = Modifier.padding(top = 2.dp).size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Privacy Protection: Personal phone numbers and emails are never displayed publicly. Express interest using controlled collaboration requests reviewed through IDEA UNLOCK.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            items(roles, key = { it.id }) { role ->
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(role.opportunityArea.uppercase(), style = MaterialTheme.typography.labelSmall, color = NeonPurple)
                        Text(role.roleTitle, style = MaterialTheme.typography.titleMedium)
                        Text("${role.commitment} • ${role.region}", style = MaterialTheme.typography.bodySmall, color = ElectricCyan)
                        Text("Skills: ${role.skillsNeeded.joinToString(", ")}", style = MaterialTheme.typography.bodySmall)
                        Spacer(modifier = Modifier.height(6.dp))
                        Button(onClick = { activeRole = role }) {
                            Text("Express Collaboration Interest")
                        }
                    }
                }
            }

            if (requests.isNotEmpty()) {
                item {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Your Sent Collaboration Requests", style = MaterialTheme.typography.titleMedium)
                }
                items(requests, key = { it.id }) { req ->
                    Card(
                        shape = RoundedCornerShape(14.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(req.roleTitle, style = MaterialTheme.typography.titleSmall)
                            Text("Skills: ${req.skillsSummary}", style = MaterialTheme.typography.bodySmall)
                            Text("Status: ${req.status}", style = MaterialTheme.typography.labelSmall, color = VerifiedEmerald)
                        }
                    }
                }
            }
        }
    }

    if (activeRole != null) {
        AlertDialog(
            onDismissRequest = { activeRole = null },
            title = { Text("Request: ${activeRole!!.roleTitle}") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = reqName, onValueChange = { reqName = it }, label = { Text("Your Name") }, singleLine = true)
                    OutlinedTextField(value = reqSkills, onValueChange = { reqSkills = it }, label = { Text("Relevant Skills") }, singleLine = true)
                    OutlinedTextField(value = reqMessage, onValueChange = { reqMessage = it }, label = { Text("Short Intro Message") }, minLines = 2)
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (reqName.isNotBlank() && reqSkills.isNotBlank()) {
                            onSendRequest(activeRole!!.id, activeRole!!.roleTitle, reqName, reqSkills, reqMessage)
                            reqSkills = ""
                            reqMessage = ""
                            activeRole = null
                        }
                    }
                ) { Text("Send Request") }
            },
            dismissButton = {
                TextButton(onClick = { activeRole = null }) { Text("Cancel") }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuccessStoriesScreen(
    stories: List<SuccessStory>,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Case Studies & Stories") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding).testTag("success_stories_screen"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(stories.filter { it.isPublished }, key = { it.id }) { story ->
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("${story.storyType} • ${story.publishDate}", style = MaterialTheme.typography.labelSmall, color = ElectricCyan)
                        Text(story.title, style = MaterialTheme.typography.titleLarge)
                        Text(story.companyOrSubject, style = MaterialTheme.typography.labelLarge, color = NeonPurple)
                        Text(story.summary, style = MaterialTheme.typography.bodyMedium)
                        Text("Key Takeaways:", style = MaterialTheme.typography.titleSmall)
                        story.keyTakeaways.forEach { t -> Text("• $t", style = MaterialTheme.typography.bodySmall) }
                        Text(story.sourceNote, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LearningCenterScreen(
    guides: List<LearningGuide>,
    onBack: () -> Unit
) {
    var expandedId by remember { mutableStateOf<String?>(guides.firstOrNull()?.id) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Learning Center") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding).testTag("learning_center_screen"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(guides, key = { it.id }) { guide ->
                val expanded = expandedId == guide.id
                Card(
                    modifier = Modifier.fillMaxWidth().clickable {
                        expandedId = if (expanded) null else guide.id
                    },
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("${guide.pillar.uppercase()} • ${guide.readTimeMinutes} min read", style = MaterialTheme.typography.labelSmall, color = ElectricCyan)
                                Text(guide.title, style = MaterialTheme.typography.titleMedium)
                            }
                            Icon(
                                imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                contentDescription = null
                            )
                        }
                        if (expanded) {
                            Text(guide.fullGuide, style = MaterialTheme.typography.bodyMedium)
                            Text("Key Takeaways:", style = MaterialTheme.typography.titleSmall, color = NeonPurple)
                            guide.keyTakeaways.forEach { t ->
                                Text("• $t", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
        }
    }
}
