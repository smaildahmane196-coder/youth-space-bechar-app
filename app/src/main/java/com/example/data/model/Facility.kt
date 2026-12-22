package com.example.data.model

import android.net.Uri
import androidx.annotation.DrawableRes
import com.example.R

enum class FacilityDomain(val labelAr: String, val labelEn: String) {
    ALL("الكل", "All"),
    MULTIPURPOSE("متعدد الأغراض", "Multipurpose"),
    SPORTS("رياضة", "Sports"),
    SCIENTIFIC("علمي وتعليمي", "Scientific"),
    TOURISM("سياحة وإيواء", "Hostels");

    fun label(isEnglish: Boolean): String = if (isEnglish) labelEn else labelAr
}

enum class FacilityVisualCategory(
    @DrawableRes val imageRes: Int,
    val badgeLabel: String,
    val badgeLabelEn: String
) {
    SPORTS_COMPLEX(R.drawable.img_facility_sports, "مركب رياضي", "Sports Complex"),
    YOUTH_CENTER(R.drawable.img_facility_youth_center, "دار شباب", "Youth Center"),
    ACTIVITY_HALL(R.drawable.img_facility_youth_center, "قاعة نشاطات", "Activity Hall"),
    SCIENTIFIC_SPACE(R.drawable.img_facility_youth_center, "مركز علمي", "Scientific Center"),
    HOSTEL_CAMP(R.drawable.img_facility_oasis_camp, "بيت شباب", "Youth Hostel");

    fun label(isEnglish: Boolean): String = if (isEnglish) badgeLabelEn else badgeLabel
}

data class Facility(
    val id: Int,
    val name: String,
    val nameEn: String,
    val subtype: String,
    val domain: FacilityDomain,
    val visualCategory: FacilityVisualCategory,
    val municipality: String,
    val description: String,
    val amenities: List<String>,
    val phone: String,
    val email: String,
    val facebookUrl: String,
    val instagramUrl: String,
    val mapsUrl: String
) {
    fun resolvedMapsUri(): String =
        mapsUrl.ifBlank { "geo:0,0?q=${Uri.encode("$name بشار الجزائر")}" }

    fun hasRealPhone(): Boolean = phone.isNotBlank() && phone != "1111" && phone != "11111"
}
