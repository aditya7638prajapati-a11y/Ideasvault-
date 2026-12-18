package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MovieCreation
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.Opportunity
import com.example.data.model.SuccessStory
import com.example.data.model.TechExplorerTopic
import com.example.ui.components.DemoModeBanner
import com.example.ui.components.OpportunityCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.NeonPurple

private data class EcosystemTile(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val accent: Color,
    val route: String
)

@Composable
fun HomeScreen(
    opportunities: List<Opportunity>,
    bookmarkedIds: Set<String>,
    techTopics: List<TechExplorerTopic>,
    stories: List<SuccessStory>,
    onExploreClick: () -> Unit,
    onSubmitIdeaClick: () -> Unit,
    onOpportunityClick: (String) -> Unit,
    onBookmarkToggle: (String) -> Unit,
    onNavigateModule: (String) -> Unit,
    onOpenFirebaseInfo: () -> Unit,
    onOpenLegal: (String) -> Unit
) {
    val context = LocalContext.current
    val featured = opportunities.filter { it.isFeatured }
    val trending = opportunities.filter { it.isTrending }
    val businessPlans = opportunities.filter { it.isBusinessPlan }.take(4)

    val ecosystemTiles = listOf(
        EcosystemTile("Reel Studio", "30s & 60s IG scripts", Icons.Default.MovieCreation, NeonPurple, "reel_studio"),
        EcosystemTile("AI Analyzer", "11-point idea check", Icons.Default.AutoAwesome, ElectricBlue, "ai_analyzer"),
        EcosystemTile("Growth Roadmap", "10-step launch guide", Icons.Default.Route, ElectricCyan, "roadmap"),
        EcosystemTile("Fear to Action", "Overcome hesitation", Icons.Default.Bolt, Color(0xFFF59E0B), "fear_to_action"),
        EcosystemTile("Tech in Hindi", "सरल हिंदी में तकनीक", Icons.Default.Translate, Color(0xFF10B981), "tech_explorer"),
        EcosystemTile("Market Research", "SWOT & pricing tools", Icons.Default.Analytics, ElectricBlue, "market_research"),
        EcosystemTile("Collaborators", "Safe co-builder match", Icons.Default.Groups, NeonPurple, "collaborators"),
        EcosystemTile("Learning Center", "7 startup playbooks", Icons.AutoMirrored.Filled.MenuBook, ElectricCyan, "learning_center")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("home_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // 1. Demo Mode Notice
        item {
            DemoModeBanner(onLearnMoreClick = onOpenFirebaseInfo)
        }

        // 2. Hero Card
        item {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                border = BorderStroke(
                    1.dp,
                    Brush.linearGradient(listOf(ElectricBlue.copy(alpha = 0.6f), NeonPurple.copy(alpha = 0.6f)))
                )
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Image(
                        painter = painterResource(id = R.drawable.img_hero_unlock),
                        contentDescription = "IDEA UNLOCK hero artwork",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp),
                        contentScale = ContentScale.Crop
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp)
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0x66050814),
                                        Color(0xE6050814)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = ElectricBlue.copy(alpha = 0.22f),
                            border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.5f))
                        ) {
                            Text(
                                text = "STARTUP & OPPORTUNITY ECOSYSTEM",
                                style = MaterialTheme.typography.labelSmall,
                                color = ElectricCyan,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = stringResource(R.string.hero_headline),
                            style = MaterialTheme.typography.displayMedium,
                            color = Color.White
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.hero_subheadline),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFFCBD5E1)
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "\"${stringResource(R.string.brand_philosophy)}\"",
                            style = MaterialTheme.typography.labelMedium,
                            color = ElectricCyan
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = onExploreClick,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("hero_explore_btn"),
                                colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue)
                            ) {
                                Icon(Icons.Default.Explore, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Explore", maxLines = 1)
                            }
                            OutlinedButton(
                                onClick = onSubmitIdeaClick,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("hero_submit_btn"),
                                border = BorderStroke(1.dp, NeonPurple),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                            ) {
                                Icon(Icons.Default.Lightbulb, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Submit Idea", maxLines = 1)
                            }
                        }
                    }
                }
            }
        }

        // 3. Ecosystem Hub Grid (2 columns x 4 rows cleanly)
        item {
            SectionHeader(title = "Founder Toolkit & Studios")
            Spacer(modifier = Modifier.height(10.dp))
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                ecosystemTiles.chunked(2).forEach { rowTiles ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        rowTiles.forEach { tile ->
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onNavigateModule(tile.route) }
                                    .testTag("module_tile_${tile.route}"),
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                                ),
                                border = BorderStroke(1.dp, tile.accent.copy(alpha = 0.28f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(38.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(tile.accent.copy(alpha = 0.16f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = tile.icon,
                                            contentDescription = null,
                                            tint = tile.accent,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = tile.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = tile.subtitle,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // 4. Featured Opportunities
        if (featured.isNotEmpty()) {
            item {
                SectionHeader(
                    title = "Featured Opportunities",
                    actionLabel = "View All",
                    onActionClick = onExploreClick
                )
                Spacer(modifier = Modifier.height(10.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(featured, key = { it.id }) { opp ->
                        Box(modifier = Modifier.width(310.dp)) {
                            OpportunityCard(
                                opportunity = opp,
                                isBookmarked = opp.id in bookmarkedIds,
                                onBookmarkClick = { onBookmarkToggle(opp.id) },
                                onClick = { onOpportunityClick(opp.id) }
                            )
                        }
                    }
                }
            }
        }

        // 5. Trending Ideas
        if (trending.isNotEmpty()) {
            item {
                SectionHeader(
                    title = "Trending Ideas",
                    actionLabel = "Explore",
                    onActionClick = onExploreClick
                )
            }
            items(trending.take(3), key = { "trend_${it.id}" }) { opp ->
                OpportunityCard(
                    opportunity = opp,
                    isBookmarked = opp.id in bookmarkedIds,
                    onBookmarkClick = { onBookmarkToggle(opp.id) },
                    onClick = { onOpportunityClick(opp.id) }
                )
            }
        }

        // 6. Latest Technology Discoveries (Hindi Explainer Preview)
        item {
            SectionHeader(
                title = "Technology Explorer (सरल हिंदी)",
                actionLabel = "Open All",
                onActionClick = { onNavigateModule("tech_explorer") }
            )
            Spacer(modifier = Modifier.height(10.dp))
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onNavigateModule("tech_explorer") },
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
                border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.3f))
            ) {
                Column {
                    Image(
                        painter = painterResource(id = R.drawable.img_tech_explorer),
                        contentDescription = "Technology Explorer artwork",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(130.dp),
                        contentScale = ContentScale.Crop
                    )
                    Column(modifier = Modifier.padding(16.dp)) {
                        val firstTech = techTopics.firstOrNull()
                        if (firstTech != null) {
                            Text(
                                text = "${firstTech.domain} • ${firstTech.title}",
                                style = MaterialTheme.typography.titleMedium,
                                color = ElectricCyan
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = firstTech.hindiExplanation,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }

        // 7. Recently Published Business Plans
        if (businessPlans.isNotEmpty()) {
            item {
                SectionHeader(
                    title = "Recently Published Business Plans",
                    actionLabel = "See All",
                    onActionClick = onExploreClick
                )
                Spacer(modifier = Modifier.height(10.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(businessPlans, key = { "bp_${it.id}" }) { opp ->
                        Card(
                            modifier = Modifier
                                .width(260.dp)
                                .clickable { onOpportunityClick(opp.id) },
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = opp.category,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = NeonPurple
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = opp.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Start: ${opp.howToStart.firstOrNull() ?: "See checklist"}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }

        // 8. Real-World Case Studies / Success Stories
        if (stories.isNotEmpty()) {
            item {
                SectionHeader(
                    title = "Case Studies & Lessons",
                    actionLabel = "Read All",
                    onActionClick = { onNavigateModule("success_stories") }
                )
                Spacer(modifier = Modifier.height(10.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(stories.filter { it.isPublished }, key = { it.id }) { story ->
                        Card(
                            modifier = Modifier
                                .width(275.dp)
                                .clickable { onNavigateModule("success_stories") },
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = story.storyType.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = ElectricCyan
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = story.title,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = story.summary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 3,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = story.sourceNote,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        // 9. How IDEA UNLOCK Works
        item {
            SectionHeader(title = "How IDEA UNLOCK Works")
            Spacer(modifier = Modifier.height(10.dp))
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    val steps = listOf(
                        "1. Discover" to "Browse vetted opportunities separating verified facts from estimates.",
                        "2. Understand" to "Study business models, simple Hindi tech explainers, and SWOT tools.",
                        "3. Create & Validate" to "Use Reel Content Studio & Idea Growth Roadmap to test real demand.",
                        "4. Submit & Refine" to "Send your own idea privately for Admin exploration and structured feedback."
                    )
                    steps.forEach { (stepTitle, desc) ->
                        Row(verticalAlignment = Alignment.Top) {
                            Icon(
                                imageVector = Icons.Default.RocketLaunch,
                                contentDescription = null,
                                tint = ElectricBlue,
                                modifier = Modifier
                                    .padding(top = 2.dp)
                                    .size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(stepTitle, style = MaterialTheme.typography.titleSmall)
                                Text(
                                    desc,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        // 10. CTA & Footer
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Default.Psychology,
                        contentDescription = null,
                        tint = ElectricCyan,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Have an Opportunity or Startup Concept?",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Submit privately for review or run a structured analysis.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(onClick = onSubmitIdeaClick) {
                        Text(stringResource(R.string.action_submit_idea))
                    }
                }
            }
        }

        item {
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(12.dp))
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "IDEA UNLOCK • Follow Our Channels",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(
                        "Instagram" to "https://instagram.com",
                        "YouTube" to "https://youtube.com",
                        "LinkedIn" to "https://linkedin.com"
                    ).forEach { (label, url) ->
                        TextButton(onClick = {
                            runCatching {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                            }
                        }) {
                            Text(label)
                        }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    TextButton(onClick = { onOpenLegal("privacy") }) { Text("Privacy Policy") }
                    TextButton(onClick = { onOpenLegal("terms") }) { Text("Terms of Use") }
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
