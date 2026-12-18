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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.IdeaSubmission
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.VerifiedEmerald

@Composable
fun SubmitIdeaScreen(
    categories: List<String>,
    defaultName: String,
    defaultEmail: String,
    lastSubmission: IdeaSubmission?,
    onSubmitIdea: (
        name: String,
        email: String,
        title: String,
        category: String,
        problem: String,
        explanation: String,
        targetCustomers: String,
        stage: String,
        expectedSupport: String
    ) -> Unit,
    onAnalyzeSubmission: (IdeaSubmission) -> Unit,
    onResetSubmission: () -> Unit
) {
    val context = LocalContext.current
    val stages = listOf("Raw Concept", "Market Research", "Prototype / MVP", "Early Customers", "Scaling")

    var name by remember(defaultName) { mutableStateOf(defaultName) }
    var email by remember(defaultEmail) { mutableStateOf(defaultEmail) }
    var title by remember { mutableStateOf("") }
    var selectedCategory by remember(categories) { mutableStateOf(categories.firstOrNull() ?: "Startup Ideas") }
    var problem by remember { mutableStateOf("") }
    var explanation by remember { mutableStateOf("") }
    var targetCustomers by remember { mutableStateOf("") }
    var stage by remember { mutableStateOf(stages.first()) }
    var expectedSupport by remember { mutableStateOf("") }
    var validationError by remember { mutableStateOf<String?>(null) }

    if (lastSubmission != null) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("submission_confirmation"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = VerifiedEmerald.copy(alpha = 0.1f)),
                    border = BorderStroke(1.dp, VerifiedEmerald.copy(alpha = 0.45f))
                ) {
                    Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = VerifiedEmerald, modifier = Modifier.size(28.dp))
                            Spacer(modifier = Modifier.width(10.dp))
                            Text("Idea Submitted Privately!", style = MaterialTheme.typography.headlineMedium, color = VerifiedEmerald)
                        }
                        Text(
                            text = "Submission ID: ${lastSubmission.submissionId}",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = ElectricCyan
                        )
                        Text(
                            text = "\"${lastSubmission.ideaTitle}\" has been saved locally (Demo Mode) with status ${lastSubmission.status.label}. Track feedback anytime in Profile -> My Submitted Ideas.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        OutlinedButton(onClick = {
                            copyToClipboard(context, "Submission ID", lastSubmission.submissionId)
                        }) {
                            Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Copy Submission ID")
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = { onAnalyzeSubmission(lastSubmission) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = NeonPurple)
                ) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Run AI Idea Analyzer on This Idea")
                }
            }

            item {
                OutlinedButton(
                    onClick = {
                        title = ""
                        problem = ""
                        explanation = ""
                        targetCustomers = ""
                        expectedSupport = ""
                        onResetSubmission()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Submit Another Idea")
                }
            }
        }
        return
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("submit_idea_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Submit Your Idea", style = MaterialTheme.typography.headlineLarge)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Share your concept with Admin for exploration, structured feedback, and growth guidance.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // Privacy Notice
        item {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = ElectricBlue.copy(alpha = 0.1f),
                border = BorderStroke(1.dp, ElectricBlue.copy(alpha = 0.35f))
            ) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.Top) {
                    Icon(Icons.Default.Lock, contentDescription = null, tint = ElectricBlue, modifier = Modifier.padding(top = 2.dp).size(18.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = stringResource(R.string.submission_privacy_notice),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }

        item {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Your Name *") },
                modifier = Modifier.fillMaxWidth().testTag("submit_name_input"),
                singleLine = true
            )
        }

        item {
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email (Optional)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
        }

        item {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Idea Title *") },
                modifier = Modifier.fillMaxWidth().testTag("submit_title_input"),
                singleLine = true
            )
        }

        item {
            Text("Idea Category *", style = MaterialTheme.typography.labelLarge)
            Spacer(modifier = Modifier.height(6.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(categories) { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { selectedCategory = cat },
                        label = { Text(cat) }
                    )
                }
            }
        }

        item {
            OutlinedTextField(
                value = problem,
                onValueChange = { problem = it },
                label = { Text("Problem the Idea Solves *") },
                modifier = Modifier.fillMaxWidth().testTag("submit_problem_input"),
                minLines = 2
            )
        }

        item {
            OutlinedTextField(
                value = explanation,
                onValueChange = { explanation = it },
                label = { Text("Detailed Explanation *") },
                modifier = Modifier.fillMaxWidth().testTag("submit_explanation_input"),
                minLines = 3
            )
        }

        item {
            OutlinedTextField(
                value = targetCustomers,
                onValueChange = { targetCustomers = it },
                label = { Text("Target Customers *") },
                modifier = Modifier.fillMaxWidth().testTag("submit_customers_input"),
                singleLine = true
            )
        }

        item {
            Text("Current Development Stage", style = MaterialTheme.typography.labelLarge)
            Spacer(modifier = Modifier.height(6.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(stages) { st ->
                    FilterChip(
                        selected = stage == st,
                        onClick = { stage = st },
                        label = { Text(st) }
                    )
                }
            }
        }

        item {
            OutlinedTextField(
                value = expectedSupport,
                onValueChange = { expectedSupport = it },
                label = { Text("Expected Support (e.g., validation, marketing, tech)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 2
            )
        }

        if (validationError != null) {
            item {
                Text(
                    text = validationError!!,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.error
                )
            }
        }

        item {
            Button(
                onClick = {
                    val emailValid = email.isBlank() || email.contains("@")
                    when {
                        name.isBlank() -> validationError = "Please enter your name."
                        !emailValid -> validationError = "Please enter a valid email address or leave it blank."
                        title.trim().length < 4 -> validationError = "Please enter a clear idea title (at least 4 characters)."
                        problem.trim().length < 10 -> validationError = "Please describe the problem solved (at least 10 characters)."
                        explanation.trim().length < 15 -> validationError = "Please add a brief explanation (at least 15 characters)."
                        targetCustomers.isBlank() -> validationError = "Please specify your target customers."
                        else -> {
                            validationError = null
                            onSubmitIdea(
                                name, email, title, selectedCategory,
                                problem, explanation, targetCustomers, stage, expectedSupport
                            )
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("submit_idea_button"),
                colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
            ) {
                Icon(Icons.Default.Send, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Submit Idea Privately")
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
