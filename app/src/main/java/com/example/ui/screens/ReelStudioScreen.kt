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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.MovieCreation
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.Opportunity
import com.example.data.model.ReelContent
import com.example.ui.components.AiSetupNoticeBanner
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.NeonPurple
import com.example.ui.viewmodel.ReelAiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReelStudioScreen(
    opportunities: List<Opportunity>,
    initialOpportunityId: String?,
    reelAiState: ReelAiState,
    aiSetupNotice: String,
    onGenerateCustomPreview: (title: String, category: String, audience: String) -> Unit,
    onResetCustomPreview: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var selectedOppId by remember(initialOpportunityId, opportunities) {
        mutableStateOf(initialOpportunityId ?: opportunities.firstOrNull()?.id.orEmpty())
    }
    var customTopic by remember { mutableStateOf("") }
    var customAudience by remember { mutableStateOf("") }

    val selectedOpp = opportunities.firstOrNull { it.id == selectedOppId } ?: opportunities.firstOrNull()
    val activeReel: ReelContent? = when (reelAiState) {
        is ReelAiState.PreviewReady -> reelAiState.reel
        else -> selectedOpp?.reelContent
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reel Content Studio") },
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
                .testTag("reel_studio_screen"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Image(
                    painter = painterResource(id = R.drawable.img_reel_studio),
                    contentDescription = "Reel Content Studio backdrop",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RoundedCornerShape(18.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            item {
                Text("Select Opportunity Blueprint", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(opportunities, key = { it.id }) { opp ->
                        FilterChip(
                            selected = opp.id == selectedOpp?.id && reelAiState !is ReelAiState.PreviewReady,
                            onClick = {
                                onResetCustomPreview()
                                selectedOppId = opp.id
                            },
                            label = { Text(opp.title.take(26)) }
                        )
                    }
                }
            }

            // Custom AI Reel Generator Card (transparently backed by DemoPlaceholderAiRepository)
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                    border = BorderStroke(1.dp, NeonPurple.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = NeonPurple)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Custom AI Reel Script Preview", style = MaterialTheme.typography.titleMedium)
                        }
                        AiSetupNoticeBanner(notice = aiSetupNotice)
                        OutlinedTextField(
                            value = customTopic,
                            onValueChange = { customTopic = it },
                            label = { Text("Custom Idea or Topic") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = customAudience,
                            onValueChange = { customAudience = it },
                            label = { Text("Target Audience (e.g., college students)") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        Button(
                            onClick = {
                                if (customTopic.isNotBlank()) {
                                    onGenerateCustomPreview(
                                        customTopic,
                                        selectedOpp?.category ?: "Startup Ideas",
                                        customAudience.ifBlank { "aspiring founders" }
                                    )
                                }
                            },
                            enabled = customTopic.isNotBlank() && reelAiState !is ReelAiState.Loading,
                            colors = ButtonDefaults.buttonColors(containerColor = NeonPurple),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            if (reelAiState is ReelAiState.Loading) {
                                CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                            } else {
                                Icon(Icons.Default.MovieCreation, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Generate Custom Reel Preview")
                            }
                        }
                    }
                }
            }

            if (activeReel != null) {
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Surface(shape = RoundedCornerShape(8.dp), color = ElectricBlue.copy(alpha = 0.2f)) {
                                Text(
                                    text = "THUMBNAIL TEXT: ${activeReel.thumbnailText}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = ElectricCyan,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                            Text(activeReel.videoTitle, style = MaterialTheme.typography.titleLarge)
                            Text("Hook: ${activeReel.hook}", style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold), color = NeonPurple)
                        }
                    }
                }

                item {
                    ScriptCopyCard(
                        title = "30-Second Video Script",
                        body = activeReel.script30Sec,
                        buttonLabel = "Copy 30s Script",
                        testTag = "copy_30s_script_btn",
                        onCopy = { copyToClipboard(context, "30s Reel Script", activeReel.script30Sec) }
                    )
                }

                item {
                    ScriptCopyCard(
                        title = "60-Second Video Script",
                        body = activeReel.script60Sec,
                        buttonLabel = "Copy 60s Script",
                        testTag = "copy_60s_script_btn",
                        onCopy = { copyToClipboard(context, "60s Reel Script", activeReel.script60Sec) }
                    )
                }

                item {
                    val fullCaption = "${activeReel.caption}\n\nCTA: ${activeReel.callToAction}\n\n${activeReel.hashtags.joinToString(" ")}"
                    ScriptCopyCard(
                        title = "Caption, Call-to-Action & Hashtags",
                        body = fullCaption,
                        buttonLabel = "Copy Caption & Hashtags",
                        testTag = "copy_caption_btn",
                        onCopy = { copyToClipboard(context, "Reel Caption", fullCaption) }
                    )
                }

                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Suggested Video Scenes", style = MaterialTheme.typography.titleMedium)
                            activeReel.suggestedScenes.forEach { scene ->
                                Text("• $scene", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ScriptCopyCard(
    title: String,
    body: String,
    buttonLabel: String,
    testTag: String,
    onCopy: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(body, style = MaterialTheme.typography.bodyMedium)
            OutlinedButton(
                onClick = onCopy,
                modifier = Modifier.testTag(testTag)
            ) {
                Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(buttonLabel)
            }
        }
    }
}
