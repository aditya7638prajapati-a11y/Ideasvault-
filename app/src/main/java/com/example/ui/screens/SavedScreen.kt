package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.History
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.model.Opportunity
import com.example.ui.components.OpportunityCard

@Composable
fun SavedScreen(
    opportunities: List<Opportunity>,
    bookmarkedIds: Set<String>,
    recentlyViewedIds: List<String>,
    onOpportunityClick: (String) -> Unit,
    onBookmarkToggle: (String) -> Unit,
    onExploreClick: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val savedOpps = opportunities.filter { it.id in bookmarkedIds }
    val recentOpps = recentlyViewedIds.mapNotNull { id -> opportunities.firstOrNull { it.id == id } }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .testTag("saved_screen")
    ) {
        SecondaryTabRow(selectedTabIndex = selectedTab) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("Saved (${savedOpps.size})") }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("Recently Viewed (${recentOpps.size})") }
            )
        }

        val displayList = if (selectedTab == 0) savedOpps else recentOpps
        if (displayList.isEmpty()) {
            Column(
                modifier = Modifier.fillMaxSize().padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = if (selectedTab == 0) Icons.Outlined.BookmarkBorder else Icons.Outlined.History,
                    contentDescription = null,
                    modifier = Modifier.size(56.dp),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = if (selectedTab == 0) "No saved opportunities yet" else "No recently viewed ideas",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (selectedTab == 0) "Bookmark any opportunity card to access its blueprint and Reel script later." else "Opportunities you open will appear here for quick reference.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(14.dp))
                Button(onClick = onExploreClick) {
                    Text("Browse Opportunities")
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(displayList, key = { "${selectedTab}_${it.id}" }) { opp ->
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
