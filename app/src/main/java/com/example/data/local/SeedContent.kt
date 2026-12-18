package com.example.data.local

import com.example.data.model.CollaboratorRole
import com.example.data.model.FearActionTopic
import com.example.data.model.GrowthRoadmapStep
import com.example.data.model.IdeaCategory
import com.example.data.model.LearningGuide
import com.example.data.model.MarketResearchGuide
import com.example.data.model.TechExplorerTopic

object SeedContent {

    private const val SEP = "|||"

    fun join(list: List<String>): String = list.joinToString(SEP)
    fun split(raw: String): List<String> =
        if (raw.isBlank()) emptyList() else raw.split(SEP).filter { it.isNotBlank() }

    val defaultCategories: List<CategoryEntity> = IdeaCategory.entries.map {
        CategoryEntity(name = it.label, isActive = true)
    }

    val initialNotifications: List<NotificationEntity> = listOf(
        NotificationEntity(
            id = "notif_1",
            title = "New Opportunity: ONDC Hyperlocal Seller Onboarding",
            message = "Explore how local aggregators earn recurring service fees helping kirana & artisan stores go digital.",
            timestampLabel = "Today",
            isRead = false
        ),
        NotificationEntity(
            id = "notif_2",
            title = "Reel Content Studio Ready",
            message = "Every opportunity now includes 30s & 60s Instagram Reel scripts, hooks, and scene breakdowns.",
            timestampLabel = "Yesterday",
            isRead = false
        ),
        NotificationEntity(
            id = "notif_3",
            title = "Local Demo Mode Active",
            message = "Data is stored on this device. Connect Firebase in AI Studio to enable cloud sync and live Gemini AI.",
            timestampLabel = "System",
            isRead = true
        )
    )

    val initialOpportunities: List<OpportunityEntity> = listOf(
        OpportunityEntity(
            id = "opp_ondc_onboarding",
            title = "ONDC Hyperlocal Store Onboarding Agency",
            shortSummary = "Help neighborhood shops, bakeries, and pharmacies list and manage orders on India's Open Network for Digital Commerce.",
            description = "Millions of small retail stores want online orders without paying 25-30% aggregator commissions. As an independent ONDC Seller Onboarding Partner, you digitize catalogs, set up UPI settlement, and charge a small monthly catalog-maintenance retainer.",
            category = IdeaCategory.ONLINE_BUSINESS.label,
            requiredInvestment = "₹15,000 – ₹35,000 (Laptop + local travel)",
            investmentTierAmount = 15000L,
            potentialCustomers = "Local grocery stores, sweet shops, pharmacies, and regional D2C brands.",
            difficultyLevel = "BEGINNER",
            benefitsJoined = join(listOf(
                "Zero inventory risk—pure B2B digital service",
                "Recurring monthly retainer income from catalog updates",
                "High trust with local merchants tired of steep commissions"
            )),
            risksJoined = join(listOf(
                "Local merchants often expect immediate order volume",
                "Catalog hygiene and pricing mismatches can cause cancellations",
                "Requires patient in-person onboarding initially"
            )),
            howToStartJoined = join(listOf(
                "Study official ONDC Seller App partner programs (e.g., Mystore, Bitsila, eSamudaay)",
                "Build a 1-page demo catalog for a local bakery or grocery store",
                "Offer the first 5 local shops free setup + pay-only-after-first-order trial",
                "Bundle WhatsApp order-alert templates and QR storefront posters"
            )),
            growthStrategyJoined = join(listOf(
                "Focus on one neighborhood cluster (50–100 shops) before expanding",
                "Partner with local trade associations for batch onboarding workshops",
                "Upsell Google Business Profile optimization & hyperlocal Reels"
            )),
            verifiedFactsJoined = join(listOf(
                "Verified: ONDC is an open-protocol network backed by DPIIT, Government of India.",
                "Verified: Multiple registered Seller Network Participants allow partner onboarding."
            )),
            estimatedClaimsJoined = join(listOf(
                "Estimate: Charging ₹999–₹1,999/month per active store for catalog management is typical in Tier-2/3 cities.",
                "Unverified Claim: Break-even within 30 days depends heavily on local merchant density."
            )),
            verificationStatus = "MIXED",
            relevantLinksJoined = join(listOf(
                "https://ondc.org",
                "https://www.startupindia.gov.in"
            )),
            publishDate = "2026-12-15",
            isFeatured = true,
            isTrending = true,
            isPublished = true,
            isBusinessPlan = true,
            isTechDiscovery = false,
            viewsCount = 412,
            reelVideoTitle = "How Students Are Starting Micro-Agencies Around ONDC",
            reelHook = "Local shops lose up to 30% on delivery apps. Here's the service agency fixing that—without coding.",
            reelScript30 = "[0-4s] HOOK: Local shops are tired of losing 25-30% on food & delivery apps.\n[4-14s] VALUE: ONDC lets any shop sell online at much lower network fees—but most shopkeepers don't know how to upload catalogs.\n[14-24s] MODEL: You digitize their products, print their QR poster, and charge a simple monthly maintenance fee.\n[24-30s] CTA: Save this idea and check the full checklist inside IDEA UNLOCK.",
            reelScript60 = "[0-5s] HOOK: Stop looking for saturated dropshipping—look at your own street market.\n[5-18s] PROBLEM: Your neighborhood bakery and pharmacy want online orders, yet struggle with complex seller dashboards and GST/catalog uploads.\n[18-35s] SOLUTION: Register as an onboarding partner with an existing ONDC seller platform. Start with 5 shops within 2 km of your home.\n[35-50s] MATH & REALITY: Even a modest retainer covers your tools, and you learn real B2B sales. Note: income is not guaranteed—focus on retention and catalog accuracy.\n[50-60s] CTA: Follow IDEA UNLOCK and read the verified links before pitching your first shop.",
            reelCaption = "Every neighborhood shop wants digital orders without crushing margins. Here's how an ONDC Onboarding Micro-Agency works in plain terms.\n\nDisclaimer: Revenue estimates vary by city and execution. Validate local demand first.",
            reelHashtagsJoined = join(listOf("#IdeaUnlock", "#ONDC", "#BusinessIdeasIndia", "#LocalStartup", "#LowInvestmentBusiness")),
            reelCta = "Save this post & open IDEA UNLOCK for the 5-step launch checklist.",
            reelScenesJoined = join(listOf(
                "Scene 1: Walk past a busy local kirana or bakery (B-roll)",
                "Scene 2: Screen recording of a clean digital storefront catalog",
                "Scene 3: Printing a QR counter standee for the shop owner",
                "Scene 4: Text overlay breaking down Verified Facts vs Estimates"
            )),
            reelThumbnailText = "LOCAL SHOP DIGITAL AGENCY"
        ),
        OpportunityEntity(
            id = "opp_ai_voice_clinic",
            title = "AI Appointment & Follow-Up Desk for Dental/Physio Clinics",
            shortSummary = "Deploy automated WhatsApp + AI voice reminders to cut missed patient appointments for independent clinics.",
            description = "Independent dental, dermatology, and physiotherapy clinics lose 15-25% of weekly slots to no-shows and unanswered reception calls. Using off-the-shelf AI workflow tools and approved WhatsApp Business APIs, you install a turn-key patient reminder & slot-rescheduling desk.",
            category = IdeaCategory.AI.label,
            requiredInvestment = "₹10,000 – ₹25,000 (API credits + demo setup)",
            investmentTierAmount = 10000L,
            potentialCustomers = "Independent dental clinics, physio centers, diagnostic labs, and pet clinics.",
            difficultyLevel = "INTERMEDIATE",
            benefitsJoined = join(listOf(
                "Clear ROI story for clinic owners—1 saved appointment often pays the monthly fee",
                "Built using modular no-code/low-code automation + Gemini workflows",
                "Strong sticky SaaS-like retention once integrated into reception flow"
            )),
            risksJoined = join(listOf(
                "Must strictly avoid medical diagnosis—limit automation strictly to scheduling & reminders",
                "Healthcare patient privacy requires careful consent and minimal data retention",
                "Clinics need reliable human fallback when AI misunderstands regional accents"
            )),
            howToStartJoined = join(listOf(
                "Interview 5 local clinic receptionists about missed calls and no-show pain points",
                "Build a non-medical booking + reminder prototype using WhatsApp Business API",
                "Offer a 14-day pilot on appointment confirmations only (zero clinical advice)",
                "Measure recovered appointments before proposing a monthly subscription"
            )),
            growthStrategyJoined = join(listOf(
                "Create a 60-second live demo showing Hindi/English reminder messages",
                "Specialize in one vertical first (e.g., dental clinics) for referral word-of-mouth",
                "Document clear consent & data-handling disclaimers for every client"
            )),
            verifiedFactsJoined = join(listOf(
                "Verified: Missed appointments are a documented operational cost in outpatient clinics globally.",
                "Verified: Official WhatsApp Business Platform supports template appointment reminders."
            )),
            estimatedClaimsJoined = join(listOf(
                "Estimate: Independent clinics typically value recovered high-ticket consultations enough to pay ₹3,000–₹8,000/month.",
                "Requires Research: Check local telemedicine/DPDP data rules before storing patient phone numbers."
            )),
            verificationStatus = "MIXED",
            relevantLinksJoined = join(listOf(
                "https://business.whatsapp.com",
                "https://ai.google.dev"
            )),
            publishDate = "2026-12-14",
            isFeatured = true,
            isTrending = true,
            isPublished = true,
            isBusinessPlan = true,
            isTechDiscovery = true,
            viewsCount = 589,
            reelVideoTitle = "Real AI Business: Fixing Missed Clinic Calls",
            reelHook = "Don't build another generic AI chatbot. Solve a ₹50,000/month leak inside local clinics.",
            reelScript30 = "[0-4s] HOOK: Clinics lose patients every day simply because the front desk is busy.\n[4-15s] IDEA: Build a smart WhatsApp + scheduling assistant that confirms slots and reschedules cancellations automatically.\n[15-24s] RULE: Keep it strictly for bookings—never medical advice.\n[24-30s] CTA: Check the full risk & setup breakdown on IDEA UNLOCK.",
            reelScript60 = "[0-5s] HOOK: Most AI startup ideas fail because nobody wants to pay for a toy. Here is a real B2B pain point.\n[5-20s] PAIN: Walk into any dental or physio clinic—the receptionist is juggling walk-ins, billing, and ringing phones. Unanswered calls mean lost patients.\n[20-40s] SOLUTION: Offer a simple automated booking & reminder workflow over WhatsApp. When someone cancels, the system offers the slot to the waitlist.\n[40-52s] GUARDRAIL: Never give medical advice via AI, and get patient opt-in consent.\n[52-60s] CTA: Explore the full AI Idea Analyzer & Roadmap inside IDEA UNLOCK.",
            reelCaption = "B2B AI works best when it saves time on boring tasks like appointment confirmations. Always respect patient privacy & local regulations.",
            reelHashtagsJoined = join(listOf("#AIBusiness", "#IdeaUnlock", "#AutomationStartup", "#B2BSaaS", "#TechEntrepreneur")),
            reelCta = "Try the AI Idea Analyzer inside IDEA UNLOCK to stress-test your niche.",
            reelScenesJoined = join(listOf(
                "Scene 1: Phone ringing on a busy clinic desk",
                "Scene 2: Clean WhatsApp confirmation message mockup",
                "Scene 3: Calendar slot changing from Red (Cancelled) to Green (Refilled)"
            )),
            reelThumbnailText = "AI CLINIC DESK (NO CODE)"
        ),
        OpportunityEntity(
            id = "opp_pmegp_rural_cold_storage",
            title = "Solar Micro Cold-Storage Rental for Rural Farmers (PM-KUSUM / AIF)",
            shortSummary = "Modular solar-powered cold rooms near village mandis to prevent post-harvest spoilage of vegetables, berries, and dairy.",
            description = "Up to 20-30% of perishable produce spoils before reaching wholesale markets due to unreliable grid power and high diesel generator costs. Government-supported agricultural infrastructure schemes subsidize solar cold rooms that small entrepreneurs can rent per crate per day.",
            category = IdeaCategory.RURAL_BUSINESS.label,
            requiredInvestment = "₹4,00,000 – ₹12,00,000 (Eligible for govt subsidy/loan)",
            investmentTierAmount = 400000L,
            potentialCustomers = "Small horticulture farmers, FPOs (Farmer Producer Organizations), local florists, and dairy cooperatives.",
            difficultyLevel = "ADVANCED",
            benefitsJoined = join(listOf(
                "Addresses massive verified post-harvest food waste",
                "Solar thermal-backup cuts recurring electricity & diesel bills",
                "Eligible for Agriculture Infrastructure Fund (AIF) interest subvention"
            )),
            risksJoined = join(listOf(
                "High upfront CapEx requires careful subsidy & bank loan approval",
                "Seasonal utilization dips if crop calendar is not diversified",
                "Equipment servicing in remote blocks needs AMC contract"
            )),
            howToStartJoined = join(listOf(
                "Map perishable crops within 15 km of your target village mandi",
                "Meet local FPO leaders to collect letters of intent for crate storage",
                "Apply through official AIF / MIDH / PMEGP portals with a bankable DPR",
                "Verify vendor warranty and thermal-battery backup hours before purchase"
            )),
            growthStrategyJoined = join(listOf(
                "Partner with regional quick-commerce & mandi aggregators for direct pickup",
                "Offer pre-cooling + crate grading as a value-add service",
                "Lease off-season capacity to local dairy or kirana distributors"
            )),
            verifiedFactsJoined = join(listOf(
                "Verified: India's Agriculture Infrastructure Fund (AIF) provides 3% interest subvention and credit guarantee support for post-harvest cold storage.",
                "Verified: PMEGP & MIDH offer subsidy frameworks for eligible rural micro-enterprises."
            )),
            estimatedClaimsJoined = join(listOf(
                "Estimate: Per-crate daily rental rates vary widely by crop value and state electricity tariffs.",
                "Requires Research: Confirm exact state-level subsidy caps and bank margin requirements directly on official portals."
            )),
            verificationStatus = "MIXED",
            relevantLinksJoined = join(listOf(
                "https://agriinfra.dac.gov.in",
                "https://www.kviconline.gov.in/pmegpeportal"
            )),
            publishDate = "2026-12-13",
            isFeatured = true,
            isTrending = false,
            isPublished = true,
            isBusinessPlan = true,
            isTechDiscovery = false,
            viewsCount = 340,
            reelVideoTitle = "Rural Business With Govt Support: Solar Cold Rooms",
            reelHook = "Farmers lose crops to heat every summer. Solar micro cold storage turns waste into daily rental income.",
            reelScript30 = "[0-4s] HOOK: Fresh tomatoes and berries spoil in hours without cooling.\n[4-15s] IDEA: Modular solar cold rooms work even where grid power fails.\n[15-24s] SUPPORT: Check India's AIF and PMEGP schemes for subsidy & interest support.\n[24-30s] CTA: Open IDEA UNLOCK for official scheme links and risk checks.",
            reelScript60 = "[0-5s] HOOK: Looking for a real rural business that actually helps farmers?\n[5-20s] PROBLEM: Post-harvest losses force farmers to sell at rock-bottom prices the same evening.\n[20-40s] SOLUTION: A solar micro cold-storage unit lets 20-40 small farmers store crates for a small daily fee so they can wait for fair mandi rates.\n[40-52s] REALITY CHECK: CapEx is significant—always secure FPO demand and official AIF/PMEGP bank approvals first.\n[52-60s] CTA: Save this inside IDEA UNLOCK and review the full DPR checklist.",
            reelCaption = "Rural agri-infrastructure is one of the highest-impact business models. Always verify official AIF / PMEGP guidelines before investing.",
            reelHashtagsJoined = join(listOf("#RuralBusiness", "#AgriTech", "#IdeaUnlock", "#GovtSchemes", "#StartupIndia")),
            reelCta = "Explore the verified AIF & PMEGP portal links inside IDEA UNLOCK.",
            reelScenesJoined = join(listOf(
                "Scene 1: Fresh produce crates at a morning village mandi",
                "Scene 2: Solar panels mounted on an insulated cold container",
                "Scene 3: On-screen checklist of AIF & FPO steps"
            )),
            reelThumbnailText = "SOLAR COLD STORAGE"
        ),
        OpportunityEntity(
            id = "opp_campus_skill_micro_agency",
            title = "College Campus Canva & Short-Form Video Editing Pod",
            shortSummary = "Low-investment student studio producing weekly Instagram Reels, pitch decks, and event promos for local coaches & startups.",
            description = "Thousands of coaching centers, fitness studios, cafes, and early founders know they need short-form video, yet lack time to script, shoot, and edit. A 2-student pod with smartphones and CapCut/Canva can deliver reliable monthly video packs.",
            category = IdeaCategory.STUDENT_IDEAS.label,
            requiredInvestment = "₹2,000 – ₹8,000 (Collar mic + tripod + Canva/editing tools)",
            investmentTierAmount = 2000L,
            potentialCustomers = "Local coaching institutes, gyms, cafes, realtors, and student-run D2C brands.",
            difficultyLevel = "BEGINNER",
            benefitsJoined = join(listOf(
                "Ultra-low startup cost using your existing smartphone",
                "Builds portfolio, copywriting, and B2B client skills while in college",
                "Zero physical inventory or rent required"
            )),
            risksJoined = join(listOf(
                "Crowded market if you compete on generic cheap edits",
                "Scope creep and unlimited revision requests from clients",
                "Exam schedules can disrupt weekly delivery without a 2-person backup"
            )),
            howToStartJoined = join(listOf(
                "Create 3 sample spec Reels for local businesses (without waiting to be hired)",
                "Walk in or send a 20-second personalized pitch with your sample link",
                "Package a clear scope: 8 Reels/month + hooks + captions, max 1 revision round",
                "Use IDEA UNLOCK's Reel Content Studio to pitch ready-made scripts"
            )),
            growthStrategyJoined = join(listOf(
                "Productize pricing (Starter 8 Reels vs Growth 16 Reels)",
                "Track view-to-inquiry leads for clients to justify renewals",
                "Hire juniors from your campus design club as editing load grows"
            )),
            verifiedFactsJoined = join(listOf(
                "Verified: Short-form vertical video remains a primary organic discovery channel for SMBs.",
                "Verified: Entry hardware (smartphone + clip-on mic) costs under ₹5,000."
            )),
            estimatedClaimsJoined = join(listOf(
                "Estimate: 4 local clients on modest monthly retainers can cover a student's living expenses.",
                "Warning: Client acquisition requires consistent outreach—expect 15-20 pitches per yes."
            )),
            verificationStatus = "ESTIMATE",
            relevantLinksJoined = join(listOf(
                "https://creators.instagram.com"
            )),
            publishDate = "2026-12-12",
            isFeatured = false,
            isTrending = true,
            isPublished = true,
            isBusinessPlan = false,
            isTechDiscovery = false,
            viewsCount = 620,
            reelVideoTitle = "Start a Campus Content Pod Under ₹5,000",
            reelHook = "Students don't need ₹1 Lakh to start—just a phone, a ₹900 mic, and 3 local businesses.",
            reelScript30 = "[0-4s] HOOK: Stop waiting to graduate to earn your first client retainer.\n[4-15s] PLAN: Local gyms and cafes need Reels every week—but owners hate editing.\n[15-24s] START: Shoot 2 free sample Reels, show them in person, and offer an 8-video monthly pack.\n[24-30s] CTA: Use IDEA UNLOCK's Reel Studio to write your client scripts in seconds.",
            reelScript60 = "[0-5s] HOOK: Here is the most practical ₹5,000 business a college student can start this weekend.\n[5-20s] STEP 1: Buy a basic wireless mic and pick one local niche—say cafes or coaching centers.\n[20-38s] STEP 2: Edit 2 spec Reels using public clips or a quick visit, then pitch an 8-Reel monthly package with clear revision limits.\n[38-50s] REALITY: You'll hear 'no' 15 times before your first 'yes', and that's normal.\n[50-60s] CTA: Open Fear-to-Action and Reel Content Studio inside IDEA UNLOCK.",
            reelCaption = "Skill + consistency beats huge capital for students. Build 3 spec samples before pitching your first local business.",
            reelHashtagsJoined = join(listOf("#StudentStartup", "#LowInvestment", "#ReelStudio", "#IdeaUnlock", "#SideHustleIndia")),
            reelCta = "Explore Student Ideas & Fear-to-Action inside IDEA UNLOCK.",
            reelScenesJoined = join(listOf(
                "Scene 1: Clip-on mic unboxing on a study desk",
                "Scene 2: Timeline editing on mobile screen",
                "Scene 3: Handing smartphone preview to a cafe owner"
            )),
            reelThumbnailText = "₹5,000 STUDENT POD"
        ),
        OpportunityEntity(
            id = "opp_ev_two_wheeler_care",
            title = "Doorstep EV Two-Wheeler Diagnostics & Preventive Care",
            shortSummary = "Mobile maintenance van offering battery health checks, brake pads, firmware sync, and wash care for EV scooters.",
            description = "Electric two-wheeler adoption has surged across Tier-1 and Tier-2 cities, but traditional roadside mechanics often hesitate to touch EV wiring and controllers, while official service centers have long wait times. A certified mobile EV technician bridges the gap.",
            category = IdeaCategory.OFFLINE_BUSINESS.label,
            requiredInvestment = "₹85,000 – ₹1,80,000 (EV toolkit, OBD/diagnostic scanner, service scooter/van)",
            investmentTierAmount = 85000L,
            potentialCustomers = "Daily EV commuters, gig-economy delivery riders, and residential apartment complexes.",
            difficultyLevel = "INTERMEDIATE",
            benefitsJoined = join(listOf(
                "Rapidly growing installed base of EV scooters with recurring wear-and-tear",
                "Lower competition from legacy ICE roadside garages",
                "High repeat demand from delivery fleet riders"
            )),
            risksJoined = join(listOf(
                "Touching sealed high-voltage packs can void OEM warranty—stick to safe non-warranty consumables & diagnostics",
                "Requires certified EV safety training before servicing",
                "Sourcing genuine brake/bearing parts takes reliable suppliers"
            )),
            howToStartJoined = join(listOf(
                "Complete an accredited EV 2-wheeler technician certification (NSDC / Skill India)",
                "List safe non-warranty services: brake pads, tires, suspension, belt tension, battery SoH scan",
                "Partner with one housing society or delivery hub for Sunday service camps"
            )),
            growthStrategyJoined = join(listOf(
                "Launch an annual preventive care pass for gig delivery fleets",
                "Record educational 'EV Care Tips' Reels to build neighborhood trust"
            )),
            verifiedFactsJoined = join(listOf(
                "Verified: Electric two-wheelers represent the largest volume segment of India's EV adoption (Vahan dashboard data).",
                "Verified: Skill India / ASDC offers recognized EV service technician courses."
            )),
            estimatedClaimsJoined = join(listOf(
                "Estimate: Fleet maintenance contracts offer steadier cashflow than single walk-in jobs.",
                "Requires Research: Check OEM warranty terms for each brand before offering electrical work."
            )),
            verificationStatus = "MIXED",
            relevantLinksJoined = join(listOf(
                "https://www.asdc.org.in",
                "https://vahan.parivahan.gov.in"
            )),
            publishDate = "2026-12-11",
            isFeatured = false,
            isTrending = true,
            isPublished = true,
            isBusinessPlan = true,
            isTechDiscovery = false,
            viewsCount = 295,
            reelVideoTitle = "The Roadside Mechanic Shop Is Changing Forever",
            reelHook = "Millions of EV scooters are on the road—yet most street mechanics won't touch them.",
            reelScript30 = "[0-4s] HOOK: EV scooters are everywhere, but waiting 7 days at a service center is painful.\n[4-15s] IDEA: Mobile EV preventive care—brakes, tires, belt check, and battery health report at your doorstep.\n[15-24s] TIP: Get ASDC certified and stay clear of sealed OEM battery warranties.\n[24-30s] CTA: Full investment & risk guide inside IDEA UNLOCK.",
            reelScript60 = "[0-5s] HOOK: Whenever a hardware wave hits, the smartest business isn't making the scooter—it's maintaining it.\n[5-20s] GAP: Delivery riders and office commuters lose income when their EV sits in a service queue for days.\n[20-40s] MODEL: Get certified through Skill India/ASDC, equip a service scooter with EV-safe tools, and run Sunday maintenance camps in large apartments.\n[40-52s] SAFETY: Never void OEM battery seals; focus on brakes, suspension, diagnostics, and firmware prep.\n[52-60s] CTA: Check the full business breakdown on IDEA UNLOCK.",
            reelCaption = "Service ecosystems grow right behind hardware booms. Get certified before servicing EVs.",
            reelHashtagsJoined = join(listOf("#EVStartup", "#OfflineBusiness", "#IdeaUnlock", "#FutureMobility", "#SkillIndia")),
            reelCta = "Save this for your Market Research checklist in IDEA UNLOCK.",
            reelScenesJoined = join(listOf(
                "Scene 1: Row of parked EV scooters outside an apartment",
                "Scene 2: Technician inspecting disc brake pad & multimeter reading",
                "Scene 3: Clean safety disclaimer overlay"
            )),
            reelThumbnailText = "MOBILE EV CARE"
        ),
        OpportunityEntity(
            id = "opp_micro_saas_gst_reconcile",
            title = "Vernacular Invoice & Expense Checker for Small Contractors",
            shortSummary = "Lightweight mobile micro-SaaS helping local civil/electrical contractors snap bills in regional languages and track project margins.",
            description = "Small contractors manage dozens of cash labor payments, hardware bills, and vendor advances on WhatsApp or paper diaries, losing track of per-site profit. A simple photo-to-ledger tool in Hindi/Marathi/Tamil solves real chaos.",
            category = IdeaCategory.STARTUP.label,
            requiredInvestment = "₹25,000 – ₹60,000 (Cloud + MVP build)",
            investmentTierAmount = 25000L,
            potentialCustomers = "Interior decorators, electrical contractors, event planners, and small builders.",
            difficultyLevel = "ADVANCED",
            benefitsJoined = join(listOf(
                "High willingness to pay when a contractor sees leaked site profit",
                "Strong word-of-mouth within local contractor WhatsApp groups",
                "Scalable SaaS margins once core parser stabilizes"
            )),
            risksJoined = join(listOf(
                "Handwritten bills are messy—OCR accuracy needs manual 1-tap correction UI",
                "Churn if onboarding takes more than 2 minutes",
                "Must clarify this is expense tracking, not certified CA tax filing"
            )),
            howToStartJoined = join(listOf(
                "Shadow 3 local interior or civil contractors for a week to see their paper notebooks",
                "Validate demand with a WhatsApp + Google Sheet concierge prototype BEFORE coding an app",
                "Charge first 10 pilot contractors a small fee to confirm real value"
            )),
            growthStrategyJoined = join(listOf(
                "Partner with hardware & paint dealers who already serve contractors daily",
                "Share 1-click PDF site expense summaries clients can send to homeowners"
            )),
            verifiedFactsJoined = join(listOf(
                "Verified: SMB construction & interior trades heavily rely on informal paper/WhatsApp ledgers."
            )),
            estimatedClaimsJoined = join(listOf(
                "Estimate: Validating via manual WhatsApp concierge for 14 days cuts wasted engineering cost dramatically.",
                "Requires Research: Test OCR accuracy on local handwritten GST vs non-GST receipts."
            )),
            verificationStatus = "MIXED",
            relevantLinksJoined = join(listOf(
                "https://www.startupindia.gov.in"
            )),
            publishDate = "2026-12-10",
            isFeatured = false,
            isTrending = false,
            isPublished = true,
            isBusinessPlan = true,
            isTechDiscovery = true,
            viewsCount = 248,
            reelVideoTitle = "A Startup Idea Hidden in Every Paper Diary",
            reelHook = "Forget building the next social network—look at the crumpled bills inside a contractor's pocket.",
            reelScript30 = "[0-4s] HOOK: Small contractors earn well—yet often don't know if a site made profit or loss.\n[4-15s] IDEA: A vernacular bill-snap app that turns hardware & labor receipts into site-wise expense reports.\n[15-24s] HACK: Test it with a WhatsApp group + spreadsheet before writing code.\n[24-30s] CTA: Explore the 10-step Growth Roadmap inside IDEA UNLOCK.",
            reelScript60 = "[0-5s] HOOK: Want a B2B startup idea with zero VC hype and real customers?\n[5-20s] PROBLEM: Interior designers and contractors lose thousands because paper hardware bills and daily labor cash never reach one sheet.\n[20-38s] VALIDATION: Don't build an app on day one. Run a 2-week paid concierge over WhatsApp—they send bill photos, you send a clean weekly PDF.\n[38-50s] SCALE: Once 10 contractors renew, automate with OCR & mobile workflows.\n[50-60s] CTA: Read the validation guide in IDEA UNLOCK.",
            reelCaption = "Validate with a manual concierge before writing 10,000 lines of code. Real startup discipline.",
            reelHashtagsJoined = join(listOf("#StartupIdeas", "#MicroSaaS", "#IdeaUnlock", "#BuildInPublic", "#IndiaStartups")),
            reelCta = "Check the Idea Growth Roadmap inside IDEA UNLOCK.",
            reelScenesJoined = join(listOf(
                "Scene 1: Stack of handwritten hardware receipts on a desk",
                "Scene 2: Clean smartphone photo scan turning into a neat table",
                "Scene 3: WhatsApp PDF summary card"
            )),
            reelThumbnailText = "BILL SNAP MICRO-SAAS"
        ),
        OpportunityEntity(
            id = "opp_low_inv_terrace_microgreens",
            title = "Hyperlocal Microgreens & Culinary Herb Subscription",
            shortSummary = "Grow pesticide-free radish, sunflower, and basil microgreens in a 100 sq ft spare room for cafes and health subscribers.",
            description = "Microgreens harvest in just 7 to 14 days and pack concentrated flavor and nutrients. Urban cafes, cloud kitchens, and wellness households prefer fresh local trays cut the same morning over wilted cold-chain greens.",
            category = IdeaCategory.LOW_INVESTMENT.label,
            requiredInvestment = "₹8,000 – ₹20,000 (Racks, coco-peat trays, seeds, grow lights)",
            investmentTierAmount = 8000L,
            potentialCustomers = "Specialty cafes, salad bars, boutique hotels, and fitness-focused families.",
            difficultyLevel = "BEGINNER",
            benefitsJoined = join(listOf(
                "Fast 10-day crop turnaround—rapid learning cycle",
                "Starts in a 10x10 room or shaded balcony",
                "Strong visual appeal for Instagram Reels marketing"
            )),
            risksJoined = join(listOf(
                "High humidity without airflow causes mold/damping-off quickly",
                "Perishable harvest spoils if B2B buyers aren't locked before sowing",
                "Requires food-grade packaging & FSSAI basic registration"
            )),
            howToStartJoined = join(listOf(
                "Grow 4 test trays first (radish, mustard, sunflower) to master airflow & mold prevention",
                "Deliver free tasting boxes to 5 local cafe chefs",
                "Sow strictly against pre-booked weekly standing orders",
                "Register basic FSSAI license before scaling household subscriptions"
            )),
            growthStrategyJoined = join(listOf(
                "Bundle 'Harvested Today' QR labels showing sowing & harvest date",
                "Offer DIY kids' microgreen starter kits for schools and weekend workshops"
            )),
            verifiedFactsJoined = join(listOf(
                "Verified: Most microgreen varieties reach harvest stage in 7–14 days.",
                "Verified: Food businesses in India require basic FSSAI registration."
            )),
            estimatedClaimsJoined = join(listOf(
                "Estimate: Chef tasting boxes convert faster than cold Instagram ads for local B2B.",
                "Warning: Never plant large batches before securing buyer commitments."
            )),
            verificationStatus = "MIXED",
            relevantLinksJoined = join(listOf(
                "https://foscos.fssai.gov.in"
            )),
            publishDate = "2026-12-09",
            isFeatured = false,
            isTrending = false,
            isPublished = true,
            isBusinessPlan = false,
            isTechDiscovery = false,
            viewsCount = 455,
            reelVideoTitle = "10-Day Harvest Business From a 100 Sq Ft Room",
            reelHook = "A crop that grows in 10 days inside one spare room—and local cafes actually want it fresh.",
            reelScript30 = "[0-4s] HOOK: You don't need acres of farmland to grow high-value greens.\n[4-15s] MODEL: Microgreens harvest in 7 to 14 days on simple indoor racks.\n[15-24s] RULE: Drop sample boxes at local cafes BEFORE planting big trays.\n[24-30s] CTA: See the full mold-risk & FSSAI checklist on IDEA UNLOCK.",
            reelScript60 = "[0-5s] HOOK: Here's a real low-investment urban farming idea—without fairy-tale income promises.\n[5-20s] SETUP: With ₹10k of racks, trays, and heirloom seeds, you can test radish and sunflower microgreens in 10 days.\n[20-40s] REALITY: The hardest part isn't growing—it's preventing mold and locking weekly cafe orders before sowing.\n[40-52s] COMPLIANCE: Get basic FSSAI registration and use breathable food-safe clamshells.\n[52-60s] CTA: Open IDEA UNLOCK for the step-by-step launch plan.",
            reelCaption = "Grow against confirmed orders, master ventilation, and start with 4 test trays first.",
            reelHashtagsJoined = join(listOf("#LowInvestmentBusiness", "#Microgreens", "#UrbanFarming", "#IdeaUnlock")),
            reelCta = "Explore Low-Investment Ideas inside IDEA UNLOCK.",
            reelScenesJoined = join(listOf(
                "Scene 1: Time-lapse of microgreen tray sprouting",
                "Scene 2: Chef garnishing a gourmet dish with fresh shoots",
                "Scene 3: Neat labeled kraft box ready for morning delivery"
            )),
            reelThumbnailText = "10-DAY URBAN FARM"
        ),
        OpportunityEntity(
            id = "opp_tech_whatsapp_catalog_bot",
            title = "No-Code Automation & CRM Workflows for Boutiques",
            shortSummary = "Set up automated catalog replies, order status alerts, and review collection for Instagram boutiques and home bakers.",
            description = "Social-first sellers spend 3+ hours nightly replying 'PP (Price Please)' in DMs and manually tracking UPI screenshots. Simple Meta-approved automation links Instagram comments directly to checkout catalogs and order sheets.",
            category = IdeaCategory.TECHNOLOGY.label,
            requiredInvestment = "₹5,000 – ₹15,000 (Tool subscriptions + demo site)",
            investmentTierAmount = 5000L,
            potentialCustomers = "Instagram clothing boutiques, custom gift studios, bakeries, and jewelry creators.",
            difficultyLevel = "BEGINNER",
            benefitsJoined = join(listOf(
                "Immediate time savings for solo female & creator founders",
                "Built with official Meta-approved automation platforms",
                "Easy to demonstrate live in a 30-second screen recording"
            )),
            risksJoined = join(listOf(
                "Using unofficial scraping bots risks Instagram account bans—use Meta-approved APIs only",
                "Requires clean product SKU naming so bots don't quote wrong stock"
            )),
            howToStartJoined = join(listOf(
                "Master one Meta-approved automation platform (e.g., Manychat / Make / Zapier)",
                "Build a demo boutique flow: Comment 'PRICE' -> Auto-DM catalog + size guide",
                "Pitch 10 active Instagram shops struggling with slow DM replies"
            )),
            growthStrategyJoined = join(listOf(
                "Publish 'Before vs After DM Chaos' Reels targeting boutique owners",
                "Offer quarterly flow refresh packages for festive collections"
            )),
            verifiedFactsJoined = join(listOf(
                "Verified: Official Instagram Messaging API supports keyword-triggered DM automations."
            )),
            estimatedClaimsJoined = join(listOf(
                "Estimate: Setup fees + small monthly maintenance are common for no-code agencies."
            )),
            verificationStatus = "VERIFIED",
            relevantLinksJoined = join(listOf(
                "https://developers.facebook.com/docs/messenger-platform/instagram"
            )),
            publishDate = "2026-12-08",
            isFeatured = false,
            isTrending = false,
            isPublished = true,
            isBusinessPlan = false,
            isTechDiscovery = true,
            viewsCount = 378,
            reelVideoTitle = "Automate 'Price Please?' DMs Using Official Tech",
            reelHook = "Boutiques lose sales every hour because they can't reply to 200 'PP' comments fast enough.",
            reelScript30 = "[0-4s] HOOK: 'Price please?'—every Instagram seller gets hundreds of these daily.\n[4-15s] TECH: Using official Instagram DM automation, a comment instantly sends product price, link, and size chart.\n[15-24s] SERVICE: Set this up for local boutiques—never use banned unofficial bots.\n[24-30s] CTA: Learn the tech in simple Hindi inside IDEA UNLOCK.",
            reelScript60 = "[0-5s] HOOK: Know how no-code tech freelancers earn recurring retainers from Instagram shops?\n[5-20s] PAIN: Home-grown boutiques reply manually until 1 AM, and customers buy elsewhere while waiting.\n[20-40s] SOLUTION: Official Meta-approved automation tools trigger an instant, polite DM with catalog photos and UPI/checkout links.\n[40-52s] WARNING: Always stick to official Meta partners so client accounts stay 100% safe.\n[52-60s] CTA: Check Technology Explorer in simple Hindi inside IDEA UNLOCK.",
            reelCaption = "Official Meta-approved DM automation saves boutique owners hours every week.",
            reelHashtagsJoined = join(listOf("#TechIdeas", "#NoCode", "#InstagramAutomation", "#IdeaUnlock")),
            reelCta = "Explore Technology Explorer inside IDEA UNLOCK.",
            reelScenesJoined = join(listOf(
                "Scene 1: Phone screen flooded with 'PP' comments",
                "Scene 2: Instant automated DM reply popping up cleanly"
            )),
            reelThumbnailText = "NO-CODE DM ENGINE"
        ),
        OpportunityEntity(
            id = "opp_future_elder_tech_concierge",
            title = "Senior-Citizen Digital Safety & Home Care Concierge",
            shortSummary = "Trusted subscription service helping seniors with scam protection, telehealth setup, medicine delivery, and digital banking literacy.",
            description = "With millions of working adults living in different cities from aging parents, families urgently seek trustworthy, verified local concierges who help seniors navigate smartphones safely, avoid OTP scams, and coordinate routine diagnostics.",
            category = IdeaCategory.FUTURE_OPPORTUNITIES.label,
            requiredInvestment = "₹30,000 – ₹75,000 (Background verification, branding, local coordinators)",
            investmentTierAmount = 30000L,
            potentialCustomers = "NRI families and metro professionals caring for aging parents in Tier-1/Tier-2 cities.",
            difficultyLevel = "INTERMEDIATE",
            benefitsJoined = join(listOf(
                "Massive demographic tailwind over the next 20 years",
                "High emotional trust creates multi-year family subscriptions",
                "Combines human empathy with simple digital safety checklists"
            )),
            risksJoined = join(listOf(
                "Extreme trust & liability sensitivity—strict police/background verification for every helper is mandatory",
                "Must never handle senior banking PINs or passwords directly"
            )),
            howToStartJoined = join(listOf(
                "Design a strict 'Zero-PIN, Zero-OTP' safety protocol for staff",
                "Start with a pilot in 2 gated senior-heavy residential societies",
                "Host free Sunday 'Spot the Scam' workshops to earn family trust"
            )),
            growthStrategyJoined = join(listOf(
                "Offer quarterly family check-in reports for adult children living abroad",
                "Partner with reputable diagnostic labs for home blood-collection coordination"
            )),
            verifiedFactsJoined = join(listOf(
                "Verified: India's 60+ population is projected to grow rapidly over the next two decades (UN / UNFPA India Ageing Report)."
            )),
            estimatedClaimsJoined = join(listOf(
                "Estimate: Trust-first community workshops outperform paid ads in elder-care services.",
                "Mandatory Safeguard: Background checks & strict non-financial boundaries are non-negotiable."
            )),
            verificationStatus = "MIXED",
            relevantLinksJoined = join(listOf(
                "https://cybercrime.gov.in"
            )),
            publishDate = "2026-12-07",
            isFeatured = false,
            isTrending = false,
            isPublished = true,
            isBusinessPlan = true,
            isTechDiscovery = false,
            viewsCount = 310,
            reelVideoTitle = "One of the Biggest Future Opportunities Nobody Talks About",
            reelHook = "Everyone is building apps for Gen-Z, while one of the fastest-growing markets is Elder Tech Care.",
            reelScript30 = "[0-4s] HOOK: Millions of adults work far away from their aging parents.\n[4-15s] NEED: Parents struggle with online scams, telehealth calls, and smartphone settings.\n[15-24s] OPPORTUNITY: A verified digital safety & care concierge built on trust and community workshops.\n[24-30s] CTA: Explore Future Opportunities inside IDEA UNLOCK.",
            reelScript60 = "[0-5s] HOOK: Want a future-proof business with genuine social impact?\n[5-20s] TREND: Elder care is shifting from emergency hospital visits to everyday digital independence.\n[20-40s] MODEL: Host free scam-awareness workshops in housing societies, then offer monthly check-ins for telehealth setup, medicine reminders, and phone hygiene—with strict Zero-PIN rules.\n[40-52s] TRUST: Background verification is everything.\n[52-60s] CTA: Read the full Future Opportunities report on IDEA UNLOCK.",
            reelCaption = "Longevity & elder-tech care will define the next two decades. Trust and safety protocols must come first.",
            reelHashtagsJoined = join(listOf("#FutureOpportunities", "#ElderCare", "#IdeaUnlock", "#SocialStartup")),
            reelCta = "Explore Future Opportunities in IDEA UNLOCK.",
            reelScenesJoined = join(listOf(
                "Scene 1: Warm home setting helping a grandparent with a tablet",
                "Scene 2: Checklist icon highlighting 'Zero-PIN Safety Rule'"
            )),
            reelThumbnailText = "ELDER TECH CONCIERGE"
        ),
        OpportunityEntity(
            id = "opp_b2b_packaging_design",
            title = "Eco-Packaging Sourcing & Custom Print Broker for D2C Brands",
            shortSummary = "Aggregate small-batch eco-friendly boxes, tapes, and sleeves from wholesale manufacturers for emerging food and cosmetic brands.",
            description = "New D2C brands struggle because large packaging factories demand 10,000+ minimum order quantities (MOQs). By aggregating orders from 15 small brands into shared print runs, you deliver branded kraft packaging at low MOQs.",
            category = IdeaCategory.BUSINESS.label,
            requiredInvestment = "₹20,000 – ₹50,000 (Sample kit + initial batch deposit)",
            investmentTierAmount = 20000L,
            potentialCustomers = "Home bakeries, artisanal skincare brands, spice startups, and gift curators.",
            difficultyLevel = "INTERMEDIATE",
            benefitsJoined = join(listOf(
                "Solves a painful MOQ bottleneck for emerging D2C founders",
                "High repeat reorder rate every 30-60 days",
                "Asset-light if you partner with vetted regional print presses"
            )),
            risksJoined = join(listOf(
                "Print color mismatches or delayed press timelines damage client trust",
                "Requires upfront deposit discipline so you never finance inventory alone"
            )),
            howToStartJoined = join(listOf(
                "Visit 3 local corrugated box & label printers to map idle press capacity",
                "Assemble a physical sample box showing 5 paper weights & sticker finishes",
                "Take 50% advance on every custom batch before sending artwork to print"
            )),
            growthStrategyJoined = join(listOf(
                "Offer 'Startup Launch Box' bundles (250 boxes + 500 logo stickers)",
                "Show unboxing durability tests on Instagram Reels"
            )),
            verifiedFactsJoined = join(listOf(
                "Verified: Packaging MOQs are a common early barrier for small D2C brands."
            )),
            estimatedClaimsJoined = join(listOf(
                "Estimate: 15-22% broker/aggregation margin is typical on small-batch print runs."
            )),
            verificationStatus = "ESTIMATE",
            relevantLinksJoined = join(listOf(
                "https://www.msme.gov.in"
            )),
            publishDate = "2026-12-06",
            isFeatured = false,
            isTrending = false,
            isPublished = true,
            isBusinessPlan = true,
            isTechDiscovery = false,
            viewsCount = 214,
            reelVideoTitle = "Solve the 10,000 Box Minimum Order Problem",
            reelHook = "Small brands can't afford 10,000 custom boxes—so be the aggregator who splits the batch.",
            reelScript30 = "[0-4s] HOOK: Starting a food or skincare brand? Factories ask for 10,000 boxes upfront.\n[4-15s] IDEA: Aggregate 10 small brands onto one shared print sheet and sell 250-box packs.\n[15-24s] RULE: Always take 50% advance and show physical GSM samples first.\n[24-30s] CTA: Full B2B breakdown inside IDEA UNLOCK.",
            reelScript60 = "[0-5s] HOOK: Every D2C brand needs packaging—yet printing presses hate tiny orders.\n[5-20s] GAP: That gap is your business. Partner with a local press during off-peak hours and pool 8-12 small brands into one gang-run print job.\n[20-40s] EXECUTION: Carry a neat sample kit, charge 50% upfront, and manage die-line templates.\n[40-60s] CTA: Explore Business Ideas & Growth Roadmap inside IDEA UNLOCK.",
            reelCaption = "Small-batch eco packaging aggregation turns a factory bottleneck into a repeatable B2B margin.",
            reelHashtagsJoined = join(listOf("#BusinessIdeas", "#D2CPackaging", "#IdeaUnlock", "#B2BIndia")),
            reelCta = "Save this business plan inside IDEA UNLOCK.",
            reelScenesJoined = join(listOf(
                "Scene 1: Kraft mailers and custom embossed stickers on a table",
                "Scene 2: Sample swatch fan flipping through paper weights"
            )),
            reelThumbnailText = "LOW-MOQ PACKAGING"
        )
    )

    val initialSuccessStories: List<SuccessStoryEntity> = listOf(
        SuccessStoryEntity(
            id = "story_zoho_bootstrapped",
            title = "Bootstrapping Global Software From Rural Tamil Nadu",
            storyType = "Startup Journey",
            companyOrSubject = "Zoho (Public Case Study)",
            summary = "Instead of chasing venture capital and metro headquarters, Zoho built profitable SaaS tools first and later opened rural offices in Tenkasi to tap local talent with lower attrition and sustainable unit economics.",
            keyTakeawaysJoined = join(listOf(
                "Customer revenue funds independence better than premature fundraising",
                "Tier-3 and rural talent hubs can outperform crowded metro hiring",
                "Long-term product patience compounds over 10+ years"
            )),
            sourceNote = "Publicly documented industry case study (not an IDEA UNLOCK user testimonial).",
            publishDate = "2026-12-10",
            isPublished = true
        ),
        SuccessStoryEntity(
            id = "story_ij_snacks_small_biz",
            title = "From Neighborhood Kirana Counter to Regional Millet Snack Brand",
            storyType = "Small Business Growth",
            companyOrSubject = "Regional Millets & Dry-Fruit Packaging Pattern",
            summary = "Small food entrepreneurs often win by starting with 3 local grocery shelves, perfecting shelf-life packaging and FSSAI labeling, and expanding only after repeat weekly sell-through proves organic demand.",
            keyTakeawaysJoined = join(listOf(
                "Validate repeat customer buy-back in 5 local stores before buying heavy machinery",
                "Clean nutritional & FSSAI labeling unlocks modern retail shelves",
                "Focus on 2 hero SKUs before launching 15 flavors"
            )),
            sourceNote = "Illustrative small-business growth pattern compiled for educational study.",
            publishDate = "2026-12-08",
            isPublished = true
        ),
        SuccessStoryEntity(
            id = "story_quibi_lesson",
            title = "Why $1.75B Couldn't Save a Product Built Without User Validation",
            storyType = "Lesson from Failure",
            companyOrSubject = "Quibi (Public Case Study)",
            summary = "Quibi raised massive capital for short mobile-only shows without letting viewers share clips or testing real commute habits during changing work patterns—proving capital never replaces real-world customer feedback.",
            keyTakeawaysJoined = join(listOf(
                "Never skip small real-user testing even if your idea sounds obvious",
                "Social sharing loops are often essential for content products",
                "Adapt quickly when external user behavior shifts"
            )),
            sourceNote = "Publicly documented media startup post-mortem.",
            publishDate = "2026-12-05",
            isPublished = true
        ),
        SuccessStoryEntity(
            id = "story_paperboat_storytelling",
            title = "Turning Nostalgic Drinks Into an Innovative Brand Category",
            storyType = "Innovative Business",
            companyOrSubject = "Paper Boat / Hector Beverages (Public Case Study)",
            summary = "Instead of competing head-on with giant cola ads, Paper Boat packaged traditional Indian drinks like Aam Panna in distinctive spouted pouches anchored in childhood memories.",
            keyTakeawaysJoined = join(listOf(
                "Distinctive packaging acts as silent advertising on crowded shelves",
                "Emotional storytelling separates commodity drinks from memorable brands",
                "Niche positioning avoids head-on price wars with giants"
            )),
            sourceNote = "Publicly documented FMCG brand case study.",
            publishDate = "2026-12-01",
            isPublished = true
        )
    )

    val roadmapSteps: List<GrowthRoadmapStep> = listOf(
        GrowthRoadmapStep(1, "Understand the Idea", "Define the core problem, who faces it daily, and why current solutions feel frustrating or expensive.", listOf("Write the problem in one clear sentence", "List 3 root causes of the problem", "Separate facts from your personal assumptions"), "Can you explain the value in 15 seconds to a stranger?"),
        GrowthRoadmapStep(2, "Research the Market", "Study existing competitors, market size signals, pricing benchmarks, and regulatory requirements.", listOf("Analyze top 5 direct & indirect competitors", "Check Google Trends & local search demand", "Verify any licenses (FSSAI, GST, DPDP, etc.)"), "Why do customers still complain about current options?"),
        GrowthRoadmapStep(3, "Identify Customers", "Narrow down from 'everyone' to a specific early-adopter beachhead persona.", listOf("Define age, city tier, budget, and daily habits", "Find where they hang out (WhatsApp groups, markets, campus)", "Estimate how often they face this pain"), "Who needs this solved THIS week, not next year?"),
        GrowthRoadmapStep(4, "Validate Demand", "Confirm people will pay time, attention, or money before building the full product.", listOf("Talk to 10-15 real potential customers without pitching", "Run a simple pre-order, waitlist, or manual concierge test", "Track actual actions—not polite compliments"), "Did at least 3 people take a real commitment step?"),
        GrowthRoadmapStep(5, "Create a Basic Prototype", "Build the simplest workable version (no-code, WhatsApp workflow, physical sample, or single-screen MVP).", listOf("Strip out 80% of nice-to-have features", "Set a 7-to-14-day build deadline", "Focus only on delivering the core promise"), "Can a user experience the core benefit in under 3 minutes?"),
        GrowthRoadmapStep(6, "Test With Real Users", "Put the prototype in real hands and observe where users get confused or drop off.", listOf("Watch 5 users try it without guiding them", "Log every hesitation, bug, or pricing objection", "Collect honest post-use feedback"), "What surprised you most when watching real users?"),
        GrowthRoadmapStep(7, "Improve the Product", "Fix the top 3 friction points revealed during real-world testing and tighten unit economics.", listOf("Remove unnecessary steps from onboarding", "Refine pricing or packaging based on objections", "Confirm gross margin covers delivery & support costs"), "Did retention or repeat usage improve after the fix?"),
        GrowthRoadmapStep(8, "Develop Marketing Strategy", "Build repeatable discovery channels—especially short-form Reels, local partnerships, and referrals.", listOf("Create 3 educational Reel hooks via Reel Content Studio", "Set up one direct lead-capture channel (WhatsApp/form)", "Track cost & effort per acquired customer"), "Which single channel brings the highest-intent leads?"),
        GrowthRoadmapStep(9, "Build a Brand", "Create consistent visual identity, clear trust signals, transparent disclaimers, and memorable positioning.", listOf("Craft a crisp logo, tone of voice, and promise", "Publish transparent FAQs & customer-first policies", "Collect genuine permission-based customer stories"), "Do people recognize your values before seeing your price?"),
        GrowthRoadmapStep(10, "Scale the Business", "Standardize operations, delegate repetitive work, and expand carefully to adjacent neighborhoods or segments.", listOf("Document repeatable SOPs for delivery & quality", "Automate billing, support, and inventory alerts", "Expand only after unit economics stay positive"), "Does the business run smoothly for 7 days without your constant micromanagement?")
    )

    val fearActionTopics: List<FearActionTopic> = listOf(
        FearActionTopic("fear_failure", "Fear of Failure", "Failure is data, not a verdict on your worth. Treat your first version as a low-cost experiment, not a lifelong bet.", "Write down the absolute worst realistic outcome of testing your idea for 14 days—and how you would recover in 1 week.", "Cap your initial test spend under ₹2,000 and run a 7-day micro-experiment."),
        FearActionTopic("lack_confidence", "Lack of Confidence", "Confidence doesn't come before action—it is built BY taking small, finished actions.", "List 3 tough problems you have already solved in school, work, or daily life to remind yourself you learn fast.", "Complete one tiny 20-minute outreach task today before judging yourself."),
        FearActionTopic("fear_judgment", "Fear of Judgment", "People who criticize from the sidelines rarely build anything. Those building things respect anyone trying earnestly.", "Notice whose opinion actually helps your customer—almost certainly not random critics.", "Share your rough prototype with 2 supportive peers or mentors for constructive feedback."),
        FearActionTopic("limited_resources", "Starting With Limited Resources", "Constraints force creativity. Most durable businesses started as a service, spreadsheet, or weekend stall—not an expensive office.", "Replace 'I need ₹5 Lakhs' with 'How can I serve 1 customer manually with ₹500?'", "Use free tools (Canva, Google Forms, WhatsApp Business) to deliver your first pilot."),
        FearActionTopic("first_step", "Taking the First Step", "Waiting for the 'perfect plan' is disguised procrastination. Clarity arrives once you talk to your first real customer.", "Break your overwhelming goal into one 15-minute physical action.", "Send 3 polite discovery messages or visit 2 local shops today to ask about their biggest problem."),
        FearActionTopic("learning_mistakes", "Learning From Mistakes", "Every 'no', returned item, or awkward pitch reveals exact market truth you couldn't read in any book.", "After any setback, write 2 lines: What happened? What single tweak do I test next?", "Hold a 10-minute Friday review journal every week without self-blame."),
        FearActionTopic("consistency", "Building Consistency", "Startup momentum comes from 45 focused minutes daily, not rare 12-hour bursts followed by burnout.", "Pick a fixed daily 'Builder Hour' and protect it on your calendar.", "Complete 1 small action for 5 consecutive days and check off your streak.")
    )

    val techExplorerTopics: List<TechExplorerTopic> = listOf(
        TechExplorerTopic(
            id = "tech_ai",
            domain = "Artificial Intelligence",
            title = "Generative AI & Smart Assistants",
            hindiExplanation = "सरल हिंदी में समझें: AI (आर्टिफिशियल इंटेलिजेंस) एक ऐसा स्मार्ट डिजिटल सहायक है जो बहुत सारे डेटा से सीखकर आपके लिए लिख सकता है, सवालों के जवाब दे सकता है, भाषा अनुवाद कर सकता है और बिज़नेस के काम आसान बना सकता है। यह जादू नहीं, बल्कि पैटर्न समझने वाली तकनीक है — इसलिए इसके जवाब हमेशा जांचकर ही इस्तेमाल करें।",
            englishSummary = "Pattern-learning software that drafts text, summarizes documents, translates languages, and powers customer support.",
            realWorldUseCases = listOf("Drafting product descriptions & Reel scripts in minutes", "Answering common customer FAQ queries on WhatsApp", "Summarizing long market PDFs into bullet points"),
            starterTools = listOf("Gemini / Firebase AI Logic", "NotebookLM", "Google AI Studio")
        ),
        TechExplorerTopic(
            id = "tech_automation",
            domain = "Automation",
            title = "No-Code Workflow Automation",
            hindiExplanation = "सरल हिंदी में समझें: Automation का मतलब है रोज़ के दोहराए जाने वाले काम (जैसे फॉर्म भरते ही ईमेल भेजना, Google Sheet में डेटा सेव करना, या WhatsApp रिमाइंडर भेजना) को बिना कोडिंग के ऑटोमैटिक चलाना। इससे एक अकेला फाउंडर भी बड़ी टीम जैसा काम कर सकता है।",
            englishSummary = "Connecting apps like Forms, Sheets, Email, and WhatsApp so repetitive tasks trigger automatically.",
            realWorldUseCases = listOf("Auto-saving website leads into Google Sheets", "Sending instant invoice PDFs after payment", "Scheduling follow-up reminders for clinics & tutors"),
            starterTools = listOf("Make.com", "Zapier", "Google Workspace Flows")
        ),
        TechExplorerTopic(
            id = "tech_apps",
            domain = "New Apps & Websites",
            title = "Modern Web & Mobile App Building",
            hindiExplanation = "सरल हिंदी में समझें: आज वेबसाइट या मोबाइल ऐप बनाने के लिए लाखों रुपये खर्च करना ज़रूरी नहीं है। पहले छोटे नो-कोड टूल या सरल वेबसाइट से अपने आइडिया की डिमांड टेस्ट करें, और जब ग्राहक पैसे देने लगें तब पूरा ऐप बनवाएं।",
            englishSummary = "Modern landing-page builders and mobile frameworks let founders test ideas rapidly before heavy engineering.",
            realWorldUseCases = listOf("1-page waitlist & pre-order sites", "Local service booking portals", "Digital catalog micro-stores"),
            starterTools = listOf("Android Jetpack Compose", "Firebase", "Carrd / Framer")
        ),
        TechExplorerTopic(
            id = "tech_software_tools",
            domain = "Software Tools",
            title = "Essential Cloud & Productivity Stack",
            hindiExplanation = "सरल हिंदी में समझें: सही फ्री और सस्ते सॉफ्टवेयर टूल्स चुनने से बिज़नेस का समय और पैसा दोनों बचते हैं। डिज़ाइन के लिए Canva, हिसाब-किताब के लिए डिजिटल लेज़र, और टीम नोट्स के लिए Notion/Docs काफी हैं।",
            englishSummary = "Lean digital tools for design, bookkeeping, CRM, and project planning without bloated IT costs.",
            realWorldUseCases = listOf("Designing Reels & posters with Canva", "Tracking GST & daily cashflow digitally", "Managing customer orders in a clean Kanban board"),
            starterTools = listOf("Canva", "Google Sheets", "Notion / Trello")
        ),
        TechExplorerTopic(
            id = "tech_digital_biz",
            domain = "Digital Business & Trends",
            title = "ONDC, UPI Autopay & Creator Commerce",
            hindiExplanation = "सरल हिंदी में समझें: डिजिटल बिज़नेस सिर्फ बड़ी कंपनियों के लिए नहीं है। आज गांव या छोटे शहर का दुकानदार भी UPI, ONDC और Instagram Reels की मदद से पूरे शहर में सामान बेच सकता है और ऑटोमैटिक सब्सक्रिप्शन पेमेंट ले सकता है।",
            englishSummary = "Open digital commerce networks, instant UPI subscriptions, and short-form video storefronts.",
            realWorldUseCases = listOf("Recurring tiffin or milk UPI Autopay", "Local craft stores selling across India on ONDC", "Educational Reels driving direct course bookings"),
            starterTools = listOf("ONDC Seller Apps", "UPI Business", "Instagram Reels")
        )
    )

    val marketResearchGuides: List<MarketResearchGuide> = listOf(
        MarketResearchGuide(
            id = "mr_customer",
            title = "Customer Research",
            subtitle = "Understand real pain points without leading questions",
            checklist = listOf("Interview 10 target buyers in person or on call", "Ask about their LAST actual purchase or frustration—never hypothetical futures", "Note exact words they use so you can reuse them in Reels & ads"),
            keyQuestions = listOf("How are you solving this problem right now?", "What takes the most time or money in your current routine?", "Have you tried any paid tool before—and why did you stop?"),
            templateNotes = "Customer Persona Summary:\n• Segment:\n• Top 3 Pain Points:\n• Current Workaround:\n• Willingness to Pay:"
        ),
        MarketResearchGuide(
            id = "mr_competitor",
            title = "Competitor Analysis",
            subtitle = "Spot gaps in pricing, speed, and customer complaints",
            checklist = listOf("List 3 direct competitors and 2 indirect alternatives (e.g., paper notebooks)", "Read 1-star & 3-star Google/Play Store reviews to uncover unmet needs", "Compare pricing tiers, delivery time, and refund policies"),
            keyQuestions = listOf("What do customers praise most about the top player?", "Where do small buyers feel ignored by big brands?", "How can we win a tiny niche first?"),
            templateNotes = "Competitor Snapshot:\n• Competitor A (Strength / Weakness):\n• Competitor B (Strength / Weakness):\n• Our Unfair Wedge:"
        ),
        MarketResearchGuide(
            id = "mr_demand",
            title = "Market Demand Signals",
            subtitle = "Verify people actively search and pay for a solution",
            checklist = listOf("Check Google Trends 12-month & 5-year curves for your region", "Inspect local Justdial/Google Maps listings & review velocity", "Run a small waitlist or 5-customer pre-order pilot"),
            keyQuestions = listOf("Is demand seasonal or year-round?", "Are buyers searching actively, or do we have to educate them first?"),
            templateNotes = "Demand Evidence Log:\n• Search / Local Signals:\n• Pre-orders / Letters of Intent:\n• Risk if demand is seasonal:"
        ),
        MarketResearchGuide(
            id = "mr_pricing",
            title = "Pricing Strategy",
            subtitle = "Balance healthy margins with irresistible starter value",
            checklist = listOf("Calculate full unit cost: raw material + packaging + delivery + platform fees + support", "Never underprice just to get initial users—offer a time-limited pilot discount instead", "Test 2-3 tiers (Starter, Growth, Custom) to anchor value"),
            keyQuestions = listOf("What is our gross margin after ALL hidden costs?", "How many customers are needed just to break even monthly?"),
            templateNotes = "Unit Economics:\n• Selling Price:\n• Direct Cost:\n• Gross Margin (%):\n• Monthly Fixed Costs & Break-Even Units:"
        ),
        MarketResearchGuide(
            id = "mr_biz_model",
            title = "Business Model Canvas",
            subtitle = "Map how your venture creates, delivers, and captures value",
            checklist = listOf("Value Proposition & Target Segment", "Distribution Channels & Customer Relationships", "Key Partners, Activities, Cost Structure & Revenue Streams"),
            keyQuestions = listOf("Do we earn once (transactional) or monthly (recurring)?", "Who is our single most critical partner?"),
            templateNotes = "Business Model Snapshot:\n• Value Promise:\n• Primary Revenue Stream:\n• Key Cost Drivers:"
        ),
        MarketResearchGuide(
            id = "mr_swot",
            title = "SWOT Analysis Builder",
            subtitle = "Honest 4-quadrant check of Strengths, Weaknesses, Opportunities, Threats",
            checklist = listOf("Strengths (Internal advantages)", "Weaknesses (Skills/capital gaps)", "Opportunities (External trends/schemes)", "Threats (Copycats, regulation, seasonality)"),
            keyQuestions = listOf("Which single Weakness could sink us in month 1—and how do we mitigate it?"),
            templateNotes = "SWOT Matrix:\n• Strengths:\n• Weaknesses:\n• Opportunities:\n• Threats:"
        )
    )

    val collaboratorRoles: List<CollaboratorRole> = listOf(
        CollaboratorRole("collab_1", "Technical Co-Builder (Android / No-Code)", "AI & Automation Micro-Tools", listOf("Kotlin / Flutter", "No-Code APIs", "UI Prototyping"), "10–15 hrs/week • Equity or Pilot Share", "Remote / Hybrid"),
        CollaboratorRole("collab_2", "Instagram Reels Script & Video Partner", "IDEA UNLOCK Creator Ecosystem", listOf("Short-form Editing", "Storytelling Hooks", "Hindi + English Captions"), "Part-time • Project Retainer", "Remote"),
        CollaboratorRole("collab_3", "Local Merchant Onboarding Lead", "ONDC & Hyperlocal Retail", listOf("Field Sales", "Regional Language Fluency", "Catalog Setup"), "Weekends / Full-time • Commission", "Tier-2 & Tier-3 Cities"),
        CollaboratorRole("collab_4", "Market Research & DPR Analyst", "Rural & Govt-Scheme Projects", listOf("Financial Sheets", "Scheme Documentation", "Field Interviews"), "Freelance • Per Project", "Remote / Field")
    )

    val learningGuides: List<LearningGuide> = listOf(
        LearningGuide("learn_1", "Business Planning", "Writing a Lean 1-Page Business Plan That Actually Works", 5, listOf("Skip 40-page theoretical docs on day one", "Focus on problem, buyer, price, cost, and 30-day validation goal", "Review assumptions weekly"), "A practical business plan fits on one screen: (1) Who has the pain? (2) What exact product/service solves it? (3) How much will they pay vs what does it cost you to deliver? (4) How will the first 10 buyers find you? (5) What legal/safety check is required before launch?"),
        LearningGuide("learn_2", "Marketing", "Zero-Budget Local & Digital Discovery Playbook", 6, listOf("Show real before-and-after value instead of bragging", "Partner with complementary local businesses", "Track leads in a simple sheet"), "Good marketing starts with clarity, not ad spend. Pair educational short videos with direct neighborhood partnerships—like placing QR flyers at complementary shops—and always measure which message generates genuine questions."),
        LearningGuide("learn_3", "Branding", "Building Trust When Nobody Knows Your Name Yet", 4, listOf("Consistency in colors, tone, and delivery beats fancy logos", "Be transparent about timelines and pricing", "Under-promise and over-deliver on your first 20 orders"), "Early brand equity is 90% reliability. Respond promptly, use clear packaging or clean PDF proposals, and never make exaggerated claims—honest founders stand out instantly."),
        LearningGuide("learn_4", "Social Media Growth", "Anatomy of a High-Retention Educational Reel", 5, listOf("Win the first 3 seconds with a relatable pain hook", "Keep captions scannable and actionable", "Use one clear CTA—save, comment, or link"), "Educational Reels grow when viewers feel smarter in 30 seconds. Structure every video as: Surprising Fact or Pain Hook (0-4s) -> Practical Breakdown (4-22s) -> Realistic Caveat (22-26s) -> Actionable CTA (26-30s)."),
        LearningGuide("learn_5", "Entrepreneurship", "Thinking in Experiments Instead of All-or-Nothing Bets", 5, listOf("Protect your downside while testing upside", "Separate ego from feedback", "Stay liquid—cashflow keeps startups alive"), "Great entrepreneurs aren't reckless gamblers; they run fast, affordable experiments. Test demand before buying machinery, keep personal expenses lean, and iterate relentlessly."),
        LearningGuide("learn_6", "Technology", "Using AI & Automation Safely in Small Businesses", 5, listOf("Automate repetitive admin work first", "Keep human review on customer money & sensitive advice", "Protect user privacy and consent"), "Technology is leverage only when it removes real bottlenecks. Start with clean forms, WhatsApp templates, and transparent AI drafts rather than over-engineering complex systems too early."),
        LearningGuide("learn_7", "Financial Basics", "Cashflow, Margins & Break-Even Explained Simply", 6, listOf("Revenue is vanity, gross margin is sanity, cashflow is survival", "Separate business UPI/bank account from personal spending on day one", "Know your exact break-even customer count"), "Many profitable-looking startups shut down because they run out of cash while waiting for payments. Track every rupee in and out weekly, keep a 3-month buffer for essentials, and price sustainably.")
    )
}
