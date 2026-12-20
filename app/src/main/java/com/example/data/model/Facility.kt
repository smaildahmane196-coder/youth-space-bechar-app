package com.example.data.model

import androidx.annotation.DrawableRes
import com.example.R

enum class FacilityDomain(val labelAr: String) {
    ALL("الكل"),
    MULTIPURPOSE("متعدد الأغراض"),
    SPORTS("رياضة"),
    SCIENTIFIC("علمي وتعليمي"),
    TOURISM("سياحة وإيواء")
}

enum class FacilityVisualCategory(
    @DrawableRes val imageRes: Int,
    val badgeLabel: String
) {
    SPORTS_COMPLEX(R.drawable.img_facility_sports, "مركب رياضي"),
    YOUTH_CENTER(R.drawable.img_facility_youth_center, "دار شباب"),
    ACTIVITY_HALL(R.drawable.img_facility_youth_center, "قاعة نشاطات"),
    SCIENTIFIC_SPACE(R.drawable.img_facility_youth_center, "مركز علمي"),
    HOSTEL_CAMP(R.drawable.img_facility_oasis_camp, "بيت شباب")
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
        mapsUrl.ifBlank { "geo:0,0?q=${name} بشار الجزائر" }

    fun hasRealPhone(): Boolean = phone.isNotBlank() && phone != "1111" && phone != "11111"
}
