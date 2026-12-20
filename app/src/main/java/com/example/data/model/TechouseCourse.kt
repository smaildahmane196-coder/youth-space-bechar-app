package com.example.data.model

import androidx.annotation.DrawableRes

enum class CourseArtworkType {
    WEB_ARCHITECTURE,
    WEB_RESPONSIVE,
    WEB_DEPLOYMENT,
    WEB_TEAM_SHOWCASE,
    AI_NEURAL_MAP,
    AI_DATA_INSIGHTS,
    AI_PROMPT_LAB,
    AI_ETHICS_DEMO,
    UI_WIREFRAMES,
    UI_DESIGN_SYSTEM,
    UI_BRAND_IDENTITY,
    UI_PROTOTYPE_FLOW,
    MOBILE_COMPOSE_UI,
    MOBILE_NAVIGATION,
    MOBILE_OFFLINE_DATA,
    MOBILE_APP_LAUNCH
}

data class CourseGalleryItem(
    val id: String,
    val courseTitle: String,
    val caption: String,
    val detailNote: String,
    val dateLabel: String,
    val artworkType: CourseArtworkType,
    @DrawableRes val photoRes: Int? = null
)

data class TechouseCourse(
    val id: String,
    val titleAr: String,
    val titleEn: String,
    val dateRange: String,
    val completedSummary: String,
    val deliverables: List<String>,
    val participantCountLabel: String,
    val accentHex: Long,
    val galleryItems: List<CourseGalleryItem>
)
