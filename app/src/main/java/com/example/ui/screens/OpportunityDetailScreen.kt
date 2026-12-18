package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.MovieCreation
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.Opportunity
import com.example.ui.components.VerificationBadge
import com.example.ui.theme.DangerRose
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.EstimateAmber
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.VerifiedEmerald

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OpportunityDetailScreen(
    opportunity: Opportunity?,
    relatedOpportunities: List<Opportunity>,
    isBookmarked: Boolean,
    onBack: () -> Unit,
    onBookmarkToggle: () -> Unit,
    onOpenReelStudio: (String) -> Unit,
    onRelatedClick: (String) -> Unit,
    onRecordedView: () -> Unit
) {
    val context = LocalContext.current

    LaunchedEffect(opportunity?.id) {
        if (opportunity != null) onRecordedView()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Opportunity Blueprint", maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("detail_back_btn")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.cd_back))
                    }
                },
                actions = {
                    if (opportunity != null) {
                        IconButton(onClick = onBookmarkToggle) {
                            Icon(
                                imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = stringResource(R.string.cd_bookmark),
                                tint = if (isBookmarked) ElectricBlue else MaterialTheme.colorScheme.onSurface
                            )
                        }
                        IconButton(onClick = {
                            val shareText = "${opportunity.title}\n\n${opportunity.shortSummary}\n\nInvestment: ${opportunity.requiredInvestment}\nCategory: ${opportunity.category}\n\nDiscovered on IDEA UNLOCK"
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, shareText)
                            }
                            context.startActivity(Intent.createChooser(intent, "Share Opportunity"))
                        }) {
                            Icon(Icons.Default.Share, contentDescription = stringResource(R.string.cd_share))
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        if (opportunity == null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Opportunity not found.", style = MaterialTheme.typography.titleMedium)
            }
            return@Scaffold
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        Surface(shape = RoundedCornerShape(8.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                            Text(
                                opportunity.category,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        VerificationBadge(status = opportunity.verificationStatus)
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(opportunity.title, style = MaterialTheme.typography.headlineLarge)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Published ${opportunity.publishDate} • ${opportunity.difficultyLevel.label} Level",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(opportunity.description, style = MaterialTheme.typography.bodyLarge)
                }
            }

            // Action Buttons: Reel Studio + Copy Blueprint
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { onOpenReelStudio(opportunity.id) },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("open_reel_studio_btn"),
                        colors = ButtonDefaults.buttonColors(containerColor = NeonPurple)
                    ) {
                        Icon(Icons.Default.MovieCreation, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Reel Studio")
                    }
                    OutlinedButton(
                        onClick = {
                            val summary = "${opportunity.title}\nInvestment: ${opportunity.requiredInvestment}\nCustomers: ${opportunity.potentialCustomers}\nHow to Start:\n${opportunity.howToStart.joinToString("\n")}"
                            copyToClipboard(context, "Opportunity Blueprint", summary)
                        },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Copy Plan")
                    }
                }
            }

            // Snapshot metrics
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        InfoRow("Required Investment", opportunity.requiredInvestment, ElectricCyan)
                        InfoRow("Potential Customers", opportunity.potentialCustomers, MaterialTheme.colorScheme.onSurface)
                        InfoRow("Difficulty Level", opportunity.difficultyLevel.label, MaterialTheme.colorScheme.onSurface)
                    }
                }
            }

            // Verified Facts vs Estimates & Unverified Claims
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = VerifiedEmerald.copy(alpha = 0.08f)),
                    border = BorderStroke(1.dp, VerifiedEmerald.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Verified, contentDescription = null, tint = VerifiedEmerald, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Verified Facts", style = MaterialTheme.typography.titleMedium, color = VerifiedEmerald)
                        }
                        if (opportunity.verifiedFacts.isEmpty()) {
                            Text("No externally verified benchmarks attached yet.", style = MaterialTheme.typography.bodySmall)
                        } else {
                            opportunity.verifiedFacts.forEach { fact ->
                                Text("• $fact", style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = EstimateAmber.copy(alpha = 0.09f)),
                    border = BorderStroke(1.dp, EstimateAmber.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Warning, contentDescription = null, tint = EstimateAmber, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Estimates & Claims Requiring Field Research", style = MaterialTheme.typography.titleMedium, color = EstimateAmber)
                        }
                        opportunity.estimatedClaims.forEach { claim ->
                            Text("• $claim", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            // Benefits & Risks
            item {
                BulletSectionCard("Key Benefits", opportunity.benefits, Icons.Default.CheckCircle, ElectricCyan)
            }
            item {
                BulletSectionCard("Risks & Watchouts", opportunity.risks, Icons.Default.Warning, DangerRose)
            }
            item {
                NumberedSectionCard("How to Start", opportunity.howToStart)
            }
            item {
                BulletSectionCard("Growth Strategy", opportunity.growthStrategy, Icons.Default.CheckCircle, NeonPurple)
            }

            // Relevant Links & Sources
            if (opportunity.relevantLinks.isNotEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Relevant Links & Official Sources", style = MaterialTheme.typography.titleMedium)
                            opportunity.relevantLinks.forEach { link ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            runCatching {
                                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(link)))
                                            }
                                        }
                                        .padding(vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.AutoMirrored.Filled.OpenInNew, contentDescription = null, tint = ElectricBlue, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(link, style = MaterialTheme.typography.bodyMedium, color = ElectricBlue)
                                }
                            }
                        }
                    }
                }
            }

            // Related Ideas
            if (relatedOpportunities.isNotEmpty()) {
                item {
                    Text("Related Ideas", style = MaterialTheme.typography.titleLarge)
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        items(relatedOpportunities, key = { "rel_${it.id}" }) { rel ->
                            Card(
                                modifier = Modifier
                                    .width(240.dp)
                                    .clickable { onRelatedClick(rel.id) },
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(rel.category, style = MaterialTheme.typography.labelSmall, color = ElectricCyan)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(rel.title, style = MaterialTheme.typography.titleSmall, maxLines = 2)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(rel.requiredInvestment, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String, valueColor: androidx.compose.ui.graphics.Color) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold), color = valueColor)
    }
}

@Composable
private fun BulletSectionCard(
    title: String,
    items: List<String>,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    tint: androidx.compose.ui.graphics.Color
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            items.forEach { item ->
                Row(verticalAlignment = Alignment.Top) {
                    Icon(icon, contentDescription = null, tint = tint, modifier = Modifier.padding(top = 3.dp).size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(item, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
private fun NumberedSectionCard(title: String, steps: List<String>) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            steps.forEachIndexed { index, step ->
                Text("${index + 1}. $step", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

fun copyToClipboard(context: Context, label: String, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    clipboard.setPrimaryClip(ClipData.newPlainText(label, text))
    Toast.makeText(context, "$label copied to clipboard", Toast.LENGTH_SHORT).show()
}
