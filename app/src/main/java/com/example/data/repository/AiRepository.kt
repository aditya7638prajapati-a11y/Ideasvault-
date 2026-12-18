package com.example.data.repository

import com.example.data.model.AiAnalysisReport
import com.example.data.model.ReelContent
import kotlinx.coroutines.delay

/**
 * Single AI boundary for IDEA UNLOCK.
 *
 * When Firebase AI Logic is enabled in AI Studio, bind a FirebaseAiLogicRepository implementation.
 * Currently backed by [DemoPlaceholderAiRepository] because Firebase setup was declined.
 */
interface AiRepository {
    val isLiveAiConfigured: Boolean
    val setupNoticeMessage: String

    suspend fun analyzeIdea(
        ideaTitle: String,
        category: String,
        problemSolved: String,
        targetCustomers: String,
        detailedExplanation: String
    ): AiAnalysisReport

    suspend fun generateReelScriptPreview(
        topicTitle: String,
        category: String,
        targetCustomers: String
    ): ReelContent

    suspend fun generateResearchOrRoadmapNote(
        topic: String,
        mode: String
    ): String
}

class DemoPlaceholderAiRepository : AiRepository {
    override val isLiveAiConfigured: Boolean = false

    override val setupNoticeMessage: String =
        "AI Demo Preview Mode: Live Gemini AI features (Idea Analyzer, custom Reel Scripts, Business Plans & Market Research) require enabling Firebase AI Logic in AI Studio. The structured output below is a clearly labeled sample preview template—not live AI output."

    override suspend fun analyzeIdea(
        ideaTitle: String,
        category: String,
        problemSolved: String,
        targetCustomers: String,
        detailedExplanation: String
    ): AiAnalysisReport {
        delay(450)
        val cleanTitle = ideaTitle.ifBlank { "Untitled Opportunity" }
        val cleanCategory = category.ifBlank { "Startup Ideas" }
        val cleanProblem = problemSolved.ifBlank { "Customer pain point requires deeper discovery." }
        val cleanAudience = targetCustomers.ifBlank { "Early-adopter local customers (requires segmentation)" }

        return AiAnalysisReport(
            isDemoPreview = true,
            setupNotice = setupNoticeMessage,
            ideaTitle = cleanTitle,
            problemBeingSolved = "[Sample Preview] $cleanProblem — verify with 10 real customer interviews before building.",
            targetAudience = "[Sample Preview] Primary segment: $cleanAudience within $cleanCategory.",
            marketDemandAssessment = "[Requires Research] Demand depends on how urgently '$cleanAudience' experiences this friction today and whether they already spend time or money on workarounds.",
            competitionOverview = "[Sample Preview] Expect both direct digital/offline competitors and indirect status-quo habits (spreadsheets, WhatsApp, manual agencies).",
            businessPotential = "[Not Guaranteed — Illustrative Framework] Strongest upside appears when recurring pain meets low customer acquisition cost. No revenue or profit is guaranteed.",
            possibleRevenueModels = listOf(
                "Pilot Service / Setup Fee + Monthly Retainer",
                "Subscription Tier (Starter vs Growth)",
                "Commission or Per-Transaction Partner Fee"
            ),
            requiredResources = listOf(
                "Founder validation hours (10–15 hrs/week)",
                "Low-cost prototype tools (Forms, WhatsApp Business, or lean MVP)",
                "Small pilot budget for samples, travel, or compliance checks"
            ),
            challenges = listOf(
                "Acquiring the first 5 paying customers without heavy ad spend",
                "Delivering consistent quality while keeping unit costs predictable"
            ),
            risks = listOf(
                "Unvalidated assumptions about willingness to pay",
                "Regulatory, licensing, or platform policy shifts in $cleanCategory",
                "Operational burnout if manual workflows aren't scoped tightly"
            ),
            firstFiveSteps = listOf(
                "1. Interview 10 people matching '$cleanAudience' without pitching your solution.",
                "2. Document exact cost/time of their current workaround.",
                "3. Build a 1-page offer or manual WhatsApp concierge prototype in 48 hours.",
                "4. Ask 3 prospects for a real commitment (deposit, pre-order, or signed pilot).",
                "5. Review unit economics and feedback before investing in full scale."
            ),
            growthPossibilities = listOf(
                "Neighborhood/niche dominance before expanding cities",
                "Educational Instagram Reels driving organic inbound trust",
                "Strategic B2B partnerships with complementary local vendors"
            ),
            assumptionsRequiringResearch = listOf(
                "Assumption: Target buyers prioritize speed/convenience over lowest price (Needs field validation).",
                "Assumption: Customer retention after month 1 remains healthy (Needs 30-day pilot tracking).",
                "Note: Connect Firebase AI Logic in AI Studio to generate live, Gemini-powered analysis tailored to your detailed brief."
            )
        )
    }

    override suspend fun generateReelScriptPreview(
        topicTitle: String,
        category: String,
        targetCustomers: String
    ): ReelContent {
        delay(350)
        val title = topicTitle.ifBlank { "Smart Opportunity" }
        val audience = targetCustomers.ifBlank { "aspiring founders" }
        return ReelContent(
            videoTitle = "[Sample Preview] How $title Solves a Real Gap in $category",
            hook = "[Sample Preview Hook] Most $audience overlook this simple bottleneck in $category—here is how it actually works.",
            script30Sec = "[0-4s] HOOK: Stop scrolling if you're exploring $category.\n[4-15s] PROBLEM: $audience still waste hours on outdated manual workarounds around $title.\n[15-24s] APPROACH: Start lean with a small local pilot, verify real demand, and track every rupee.\n[24-30s] CTA: Save this preview and connect Firebase AI Logic in IDEA UNLOCK for live Gemini scripts.",
            script60Sec = "[0-5s] HOOK: Here is a structured Reel template for '$title' (Demo Preview).\n[5-20s] CONTEXT: Before spending big capital, test whether $audience actually pay to solve this problem.\n[20-40s] STEP-BY-STEP: Show a real-world before/after comparison, explain 1 clear benefit, and state 1 honest risk.\n[40-52s] TRUST: Never promise guaranteed income—share verified facts and real validation steps.\n[52-60s] CTA: Follow for more transparent startup breakdowns.",
            caption = "[Demo Preview Caption] Exploring $title for $audience.\n\nNotice: Enable Firebase AI Logic in AI Studio for live Gemini-generated scripts.",
            hashtags = listOf("#IdeaUnlock", "#DemoPreview", "#StartupIdeas", "#BusinessResearch"),
            callToAction = "Save this draft & validate with 5 target customers this week.",
            suggestedScenes = listOf(
                "Scene 1: Relatable everyday problem clip (3s)",
                "Scene 2: Clean screen/product demo showing solution (12s)",
                "Scene 3: Honest cost & risk overlay (8s)"
            ),
            thumbnailText = "SAMPLE REEL SCRIPT"
        )
    }

    override suspend fun generateResearchOrRoadmapNote(topic: String, mode: String): String {
        delay(300)
        return "[Demo Preview — $mode for '$topic']\n\n" +
            "• Notice: Live Gemini AI responses require enabling Firebase AI Logic in AI Studio.\n" +
            "• Suggested Research Focus: Interview 5–10 real buyers, benchmark 3 competitors' pricing, verify local compliance rules, and test demand with a low-cost pilot before scaling."
    }
}
