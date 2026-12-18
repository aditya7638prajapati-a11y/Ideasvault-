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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
import com.example.data.model.AiAnalysisReport
import com.example.data.model.IdeaSubmission
import com.example.ui.components.AiSetupNoticeBanner
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.EstimateAmber
import com.example.ui.theme.NeonPurple
import com.example.ui.viewmodel.AiUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiAnalyzerScreen(
    prefillSubmission: IdeaSubmission?,
    aiUiState: AiUiState,
    aiSetupNotice: String,
    onAnalyze: (title: String, category: String, problem: String, target: String, explanation: String) -> Unit,
    onBack: () -> Unit
) {
    var title by remember(prefillSubmission) { mutableStateOf(prefillSubmission?.ideaTitle.orEmpty()) }
    var category by remember(prefillSubmission) { mutableStateOf(prefillSubmission?.category ?: "Startup Ideas") }
    var problem by remember(prefillSubmission) { mutableStateOf(prefillSubmission?.problemSolved.orEmpty()) }
    var target by remember(prefillSubmission) { mutableStateOf(prefillSubmission?.targetCustomers.orEmpty()) }
    var explanation by remember(prefillSubmission) { mutableStateOf(prefillSubmission?.detailedExplanation.orEmpty()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("AI Idea Analyzer") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .testTag("ai_analyzer_screen"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                AiSetupNoticeBanner(notice = aiSetupNotice)
            }

            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Describe Your Idea for 11-Point Breakdown", style = MaterialTheme.typography.titleMedium)
                        OutlinedTextField(
                            value = title,
                            onValueChange = { title = it },
                            label = { Text("Idea Title *") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = category,
                            onValueChange = { category = it },
                            label = { Text("Category") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = problem,
                            onValueChange = { problem = it },
                            label = { Text("Problem Solved *") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 2
                        )
                        OutlinedTextField(
                            value = target,
                            onValueChange = { target = it },
                            label = { Text("Target Customers *") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = explanation,
                            onValueChange = { explanation = it },
                            label = { Text("How It Works") },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 2
                        )
                        Button(
                            onClick = { onAnalyze(title, category, problem, target, explanation) },
                            enabled = title.isNotBlank() && problem.isNotBlank() && aiUiState !is AiUiState.Loading,
                            colors = ButtonDefaults.buttonColors(containerColor = NeonPurple),
                            modifier = Modifier.fillMaxWidth().testTag("run_ai_analysis_btn")
                        ) {
                            if (aiUiState is AiUiState.Loading) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                            } else {
                                Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Generate Structured Idea Preview")
                            }
                        }
                    }
                }
            }

            when (aiUiState) {
                is AiUiState.Idle -> Unit
                is AiUiState.Loading -> {
                    item {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            CircularProgressIndicator()
                            Spacer(modifier = Modifier.height(8.dp))
                            Text("Preparing structured preview report...")
                        }
                    }
                }
                is AiUiState.Error -> {
                    item {
                        Text(aiUiState.message, color = MaterialTheme.colorScheme.error)
                    }
                }
                is AiUiState.Success -> {
                    item { AiReportSection(aiUiState.report) }
                }
            }
        }
    }
}

@Composable
private fun AiReportSection(report: AiAnalysisReport) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Structured Report (Demo Preview): ${report.ideaTitle}", style = MaterialTheme.typography.headlineMedium, color = ElectricCyan)

        ReportTextBlock("1. Problem Being Solved", report.problemBeingSolved)
        ReportTextBlock("2. Target Audience", report.targetAudience)
        ReportTextBlock("3. Market Demand Assessment", report.marketDemandAssessment)
        ReportTextBlock("4. Competition Overview", report.competitionOverview)
        ReportTextBlock("5. Business Potential (No Profit Guaranteed)", report.businessPotential)
        ReportListBlock("6. Possible Revenue Models", report.possibleRevenueModels)
        ReportListBlock("7. Required Resources", report.requiredResources)
        ReportListBlock("8. Key Challenges", report.challenges)
        ReportListBlock("9. Risks & Watchouts", report.risks)
        ReportListBlock("10. First 5 Steps to Start", report.firstFiveSteps)
        ReportListBlock("11. Growth Possibilities", report.growthPossibilities)

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = EstimateAmber.copy(alpha = 0.1f)),
            border = BorderStroke(1.dp, EstimateAmber.copy(alpha = 0.4f))
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Warning, contentDescription = null, tint = EstimateAmber, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Assumptions & Areas Requiring Research", style = MaterialTheme.typography.titleSmall, color = EstimateAmber)
                }
                report.assumptionsRequiringResearch.forEach { item ->
                    Text("• $item", style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
private fun ReportTextBlock(title: String, body: String) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(14.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = ElectricCyan)
            Spacer(modifier = Modifier.height(4.dp))
            Text(body, style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
private fun ReportListBlock(title: String, items: List<String>) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall, color = ElectricCyan)
            items.forEach { item ->
                Text("• $item", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
