package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.FearActionTopic
import com.example.data.model.GrowthRoadmapStep
import com.example.data.model.MarketResearchGuide
import com.example.data.model.TechExplorerTopic
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.EstimateAmber
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.VerifiedEmerald

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoadmapScreen(
    steps: List<GrowthRoadmapStep>,
    onToggleStep: (Int, Boolean) -> Unit,
    onBack: () -> Unit
) {
    val completedCount = steps.count { it.isCompleted }
    val progress = if (steps.isEmpty()) 0f else completedCount.toFloat() / steps.size

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Idea Growth Roadmap") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding).testTag("roadmap_screen"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("10-Step Startup Execution Tracker", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(6.dp))
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp))
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("$completedCount of ${steps.size} steps completed (saved locally)", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            items(steps, key = { it.stepNumber }) { step ->
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = if (step.isCompleted) BorderStroke(1.dp, VerifiedEmerald.copy(alpha = 0.5f)) else null
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = step.isCompleted,
                                onCheckedChange = { onToggleStep(step.stepNumber, it) }
                            )
                            Text(
                                text = "Step ${step.stepNumber}: ${step.title}",
                                style = MaterialTheme.typography.titleMedium,
                                color = if (step.isCompleted) VerifiedEmerald else ElectricCyan
                            )
                        }
                        Text(step.summary, style = MaterialTheme.typography.bodyMedium)
                        step.keyActions.forEach { action ->
                            Text("• $action", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = ElectricBlue.copy(alpha = 0.12f)
                        ) {
                            Text(
                                text = "Milestone Check: ${step.milestoneQuestion}",
                                style = MaterialTheme.typography.labelMedium,
                                color = ElectricCyan,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FearToActionScreen(
    topics: List<FearActionTopic>,
    onToggleTopic: (String, Boolean) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Fear to Action") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding).testTag("fear_to_action_screen"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Image(
                    painter = painterResource(id = R.drawable.img_fear_action),
                    contentDescription = "Fear to Action visual",
                    modifier = Modifier.fillMaxWidth().height(160.dp).clip(RoundedCornerShape(18.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            item {
                Text(
                    "Overcome hesitation with practical micro-exercises and low-risk daily action plans.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            items(topics, key = { it.id }) { topic ->
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(1.dp, if (topic.isCompleted) VerifiedEmerald.copy(alpha = 0.5f) else EstimateAmber.copy(alpha = 0.3f))
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = topic.isCompleted,
                                onCheckedChange = { onToggleTopic(topic.id, it) }
                            )
                            Text(topic.title, style = MaterialTheme.typography.titleMedium, color = EstimateAmber)
                        }
                        Text("Mindset Shift: ${topic.mindsetShift}", style = MaterialTheme.typography.bodyMedium)
                        Text("Practical Exercise: ${topic.practicalExercise}", style = MaterialTheme.typography.bodySmall)
                        Surface(shape = RoundedCornerShape(10.dp), color = NeonPurple.copy(alpha = 0.14f)) {
                            Text(
                                text = "Today's Action Plan: ${topic.actionPlanToday}",
                                style = MaterialTheme.typography.labelMedium,
                                color = NeonPurple,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TechExplorerScreen(
    topics: List<TechExplorerTopic>,
    onBack: () -> Unit
) {
    val domains = listOf("All") + topics.map { it.domain }.distinct()
    var selectedDomain by remember { mutableStateOf("All") }
    val filtered = if (selectedDomain == "All") topics else topics.filter { it.domain == selectedDomain }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Technology Explorer (हिंदी)") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding).testTag("tech_explorer_screen"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Image(
                    painter = painterResource(id = R.drawable.img_tech_explorer),
                    contentDescription = "Technology Explorer visual",
                    modifier = Modifier.fillMaxWidth().height(150.dp).clip(RoundedCornerShape(18.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(domains) { domain ->
                        FilterChip(
                            selected = selectedDomain == domain,
                            onClick = { selectedDomain = domain },
                            label = { Text(domain) }
                        )
                    }
                }
            }

            items(filtered, key = { it.id }) { topic ->
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(topic.domain.uppercase(), style = MaterialTheme.typography.labelSmall, color = ElectricCyan)
                        Text(topic.title, style = MaterialTheme.typography.titleLarge)
                        Surface(shape = RoundedCornerShape(12.dp), color = ElectricBlue.copy(alpha = 0.12f)) {
                            Text(
                                text = topic.hindiExplanation,
                                style = MaterialTheme.typography.bodyLarge,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                        Text("Summary: ${topic.englishSummary}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text("Real-World Use Cases:", style = MaterialTheme.typography.labelLarge)
                        topic.realWorldUseCases.forEach { uc ->
                            Text("• $uc", style = MaterialTheme.typography.bodySmall)
                        }
                        Text("Starter Tools: ${topic.starterTools.joinToString(" • ")}", style = MaterialTheme.typography.labelMedium, color = NeonPurple)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MarketResearchScreen(
    guides: List<MarketResearchGuide>,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var selectedGuide by remember(guides) { mutableStateOf(guides.first()) }
    var notes by remember(selectedGuide.id) { mutableStateOf(selectedGuide.templateNotes) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Market Research Toolkit") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding).testTag("market_research_screen"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(guides, key = { it.id }) { guide ->
                        FilterChip(
                            selected = selectedGuide.id == guide.id,
                            onClick = { selectedGuide = guide },
                            label = { Text(guide.title) }
                        )
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(selectedGuide.title, style = MaterialTheme.typography.titleLarge, color = ElectricCyan)
                        Text(selectedGuide.subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Action Checklist", style = MaterialTheme.typography.titleSmall)
                        selectedGuide.checklist.forEach { item -> Text("• $item", style = MaterialTheme.typography.bodyMedium) }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Key Discovery Questions", style = MaterialTheme.typography.titleSmall)
                        selectedGuide.keyQuestions.forEach { q -> Text("? $q", style = MaterialTheme.typography.bodySmall) }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Interactive Research & SWOT Worksheet", style = MaterialTheme.typography.titleMedium)
                        OutlinedTextField(
                            value = notes,
                            onValueChange = { notes = it },
                            modifier = Modifier.fillMaxWidth(),
                            minLines = 5
                        )
                        OutlinedButton(onClick = { copyToClipboard(context, selectedGuide.title, notes) }) {
                            Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Copy Worksheet Notes")
                        }
                    }
                }
            }
        }
    }
}
