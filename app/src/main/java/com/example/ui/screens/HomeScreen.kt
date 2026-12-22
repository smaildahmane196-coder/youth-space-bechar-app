package com.example.ui.screens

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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Biotech
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.FitnessCenter
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.MoreHoriz
import androidx.compose.material.icons.rounded.Pool
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material.icons.rounded.SportsSoccer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.Facility
import com.example.data.model.FacilityDomain
import com.example.ui.components.YouthSpaceFooterBadge
import com.example.ui.theme.CardWhite
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.EmeraldSecondary

@Composable
fun HomeScreen(
    facilities: List<Facility>,
    totalFacilityCount: Int,
    searchQuery: String,
    selectedDomain: FacilityDomain,
    isEnglish: Boolean,
    onSearchChange: (String) -> Unit,
    onDomainSelected: (FacilityDomain) -> Unit,
    onQuickSportsClick: () -> Unit,
    onQuickScienceClick: () -> Unit,
    onQuickHostelsClick: () -> Unit,
    onQuickCoursesClick: () -> Unit,
    onQuickMoreClick: () -> Unit,
    onViewAllClick: () -> Unit,
    onResetFilters: () -> Unit,
    onFacilityClick: (Facility) -> Unit,
    modifier: Modifier = Modifier
) {
    val rows = remember(facilities) { facilities.chunked(2) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("home_screen_list"),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = 6.dp,
            bottom = 112.dp
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item(key = "home_hero_search") {
            HeroWithFloatingSearch(
                searchQuery = searchQuery,
                selectedDomain = selectedDomain,
                isEnglish = isEnglish,
                onSearchChange = onSearchChange,
                onDomainSelected = onDomainSelected,
                onSubmitSearch = onViewAllClick
            )
        }

        item(key = "quick_categories") {
            QuickCategoriesRow(
                isEnglish = isEnglish,
                onSportsClick = onQuickSportsClick,
                onScienceClick = onQuickScienceClick,
                onHostelsClick = onQuickHostelsClick,
                onCoursesClick = onQuickCoursesClick,
                onMoreClick = onQuickMoreClick
            )
        }

        item(key = "featured_header") {
            FeaturedFacilitiesHeader(
                count = facilities.size,
                totalCount = totalFacilityCount,
                isFiltered = searchQuery.isNotBlank() || selectedDomain != FacilityDomain.ALL,
                isEnglish = isEnglish,
                onBadgeClick = onViewAllClick
            )
        }

        if (facilities.isEmpty()) {
            item(key = "home_empty") {
                HomeEmptyCard(
                    isEnglish = isEnglish,
                    onResetFilters = onResetFilters
                )
            }
        } else {
            items(
                items = rows,
                key = { row -> row.joinToString("-") { it.id.toString() } }
            ) { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowItems.forEach { facility ->
                        HomeFacilityCard(
                            facility = facility,
                            isEnglish = isEnglish,
                            onClick = { onFacilityClick(facility) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (rowItems.size == 1) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        item(key = "home_footer") {
            YouthSpaceFooterBadge()
        }
    }
}

@Composable
private fun HeroWithFloatingSearch(
    searchQuery: String,
    selectedDomain: FacilityDomain,
    isEnglish: Boolean,
    onSearchChange: (String) -> Unit,
    onDomainSelected: (FacilityDomain) -> Unit,
    onSubmitSearch: () -> Unit
) {
    var categoryMenuExpanded by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxWidth()) {
        // Exact hero banner image from the user's mockup (no AI replacement or duplicate overlaid text)
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 28.dp)
                .height(228.dp)
                .testTag("home_hero_card"),
            shape = RoundedCornerShape(24.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_hero_mockup),
                contentDescription = if (isEnglish) "Your Guide To Youth & Sport in Bechar" else "دليلك للشباب والرياضة في بشار",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                alignment = Alignment.TopCenter
            )
        }

        // Overlapping floating white search pill with embedded category selector
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(horizontal = 10.dp)
                .height(58.dp)
                .shadow(
                    elevation = 10.dp,
                    shape = RoundedCornerShape(50),
                    ambientColor = Color.Black.copy(alpha = 0.12f),
                    spotColor = EmeraldPrimary.copy(alpha = 0.16f)
                )
                .testTag("home_floating_search_bar"),
            shape = RoundedCornerShape(50),
            color = CardWhite,
            border = BorderStroke(1.dp, Color(0xFFE7EFEA))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.Search,
                    contentDescription = null,
                    tint = EmeraldPrimary,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.CenterStart
                ) {
                    if (searchQuery.isEmpty()) {
                        Text(
                            text = if (isEnglish) "Search facility or city..." else "ابحث عن مرفق أو بلدية...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    BasicTextField(
                        value = searchQuery,
                        onValueChange = onSearchChange,
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Medium
                        ),
                        cursorBrush = SolidColor(EmeraldPrimary),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = { onSubmitSearch() }),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("home_search_input")
                    )
                }

                if (searchQuery.isNotEmpty()) {
                    IconButton(
                        onClick = { onSearchChange("") },
                        modifier = Modifier.testTag("home_clear_search_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = if (isEnglish) "Clear search" else "مسح البحث",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }

                VerticalDivider(
                    modifier = Modifier
                        .height(26.dp)
                        .padding(horizontal = 4.dp),
                    color = Color(0xFFDCE5DF)
                )

                Box {
                    Row(
                        modifier = Modifier
                            .height(48.dp)
                            .clip(RoundedCornerShape(50))
                            .clickable { categoryMenuExpanded = true }
                            .padding(horizontal = 8.dp)
                            .testTag("home_category_dropdown_trigger"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = if (selectedDomain == FacilityDomain.ALL) {
                                if (isEnglish) "All" else "كل التصنيفات"
                            } else {
                                selectedDomain.label(isEnglish)
                            },
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = EmeraldPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Icon(
                            imageVector = Icons.Rounded.KeyboardArrowDown,
                            contentDescription = if (isEnglish) "Choose category" else "اختر التصنيف",
                            tint = EmeraldPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    DropdownMenu(
                        expanded = categoryMenuExpanded,
                        onDismissRequest = { categoryMenuExpanded = false },
                        containerColor = CardWhite
                    ) {
                        FacilityDomain.entries.forEach { domain ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = domain.label(isEnglish),
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontWeight = if (selectedDomain == domain) FontWeight.Bold else FontWeight.Medium
                                        ),
                                        color = if (selectedDomain == domain) EmeraldPrimary else MaterialTheme.colorScheme.onSurface
                                    )
                                },
                                onClick = {
                                    onDomainSelected(domain)
                                    categoryMenuExpanded = false
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickCategoriesRow(
    isEnglish: Boolean,
    onSportsClick: () -> Unit,
    onScienceClick: () -> Unit,
    onHostelsClick: () -> Unit,
    onCoursesClick: () -> Unit,
    onMoreClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("quick_categories_row"),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        QuickCategoryTile(
            label = if (isEnglish) "Sports" else "رياضة",
            icon = Icons.Rounded.SportsSoccer,
            iconTint = Color(0xFF1A2E26),
            badgeBg = Color(0xFFEAF3EE),
            onClick = onSportsClick,
            testTag = "quick_cat_sports",
            modifier = Modifier.weight(1f)
        )
        QuickCategoryTile(
            label = if (isEnglish) "Science" else "تدريب",
            icon = if (isEnglish) Icons.Rounded.Biotech else Icons.Rounded.FitnessCenter,
            iconTint = Color(0xFFD97706),
            badgeBg = Color(0xFFFFF3E0),
            onClick = onScienceClick,
            testTag = "quick_cat_science",
            modifier = Modifier.weight(1f)
        )
        QuickCategoryTile(
            label = if (isEnglish) "Hostels" else "إيواء",
            icon = Icons.Rounded.Pool,
            iconTint = Color(0xFF0284C7),
            badgeBg = Color(0xFFE0F2FE),
            onClick = onHostelsClick,
            testTag = "quick_cat_hostels",
            modifier = Modifier.weight(1f)
        )
        QuickCategoryTile(
            label = if (isEnglish) "Courses" else "الدورات",
            icon = Icons.Rounded.School,
            iconTint = Color(0xFF0D4F43),
            badgeBg = Color(0xFFE6F4EE),
            onClick = onCoursesClick,
            testTag = "quick_cat_courses",
            modifier = Modifier.weight(1f)
        )
        QuickCategoryTile(
            label = if (isEnglish) "More" else "المزيد",
            icon = Icons.Rounded.MoreHoriz,
            iconTint = EmeraldPrimary,
            badgeBg = Color(0xFFE6F4EE),
            onClick = onMoreClick,
            testTag = "quick_cat_more",
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun QuickCategoryTile(
    label: String,
    icon: ImageVector,
    iconTint: Color,
    badgeBg: Color,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .height(80.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFFF6FAF8),
        tonalElevation = 1.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 4.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .background(badgeBg, RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = iconTint,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp
                ),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun FeaturedFacilitiesHeader(
    count: Int,
    totalCount: Int,
    isFiltered: Boolean,
    isEnglish: Boolean,
    onBadgeClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = if (isEnglish) "Featured Facilities" else "أبرز المرافق",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontWeight = FontWeight.ExtraBold,
                fontSize = 20.sp
            ),
            color = EmeraldPrimary
        )
        Surface(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .clickable(onClick = onBadgeClick)
                .testTag("home_count_pill"),
            shape = RoundedCornerShape(50),
            color = EmeraldContainer
        ) {
            val pillText = if (isEnglish) {
                if (isFiltered) "$count / $totalCount" else "$totalCount Facilities"
            } else {
                if (isFiltered) "$count / $totalCount مرفق" else "$totalCount مرفق"
            }
            Text(
                text = pillText,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = EmeraldPrimary,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp)
            )
        }
    }
}

@Composable
private fun HomeFacilityCard(
    facility: Facility,
    isEnglish: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("home_facility_card_${facility.id}")
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, Color(0xFFEAF0EC))
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(132.dp)
                    .clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))
            ) {
                Image(
                    painter = painterResource(id = facility.visualCategory.imageRes),
                    contentDescription = if (isEnglish) facility.nameEn else facility.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.22f))
                            )
                        )
                )
                // Solid emerald pill badge overlapping bottom-start corner exactly like mockup
                Surface(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(8.dp),
                    shape = RoundedCornerShape(50),
                    color = EmeraldPrimary
                ) {
                    Text(
                        text = facility.domain.label(isEnglish),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp
                        ),
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = if (isEnglish) facility.nameEn else facility.name,
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        lineHeight = 18.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    minLines = 2,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.LocationOn,
                        contentDescription = null,
                        tint = EmeraldSecondary,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = facility.municipality,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeEmptyCard(
    isEnglish: Boolean,
    onResetFilters: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        shape = RoundedCornerShape(18.dp),
        color = CardWhite,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.SearchOff,
                contentDescription = null,
                tint = EmeraldPrimary.copy(alpha = 0.65f),
                modifier = Modifier.size(44.dp)
            )
            Text(
                text = if (isEnglish) "No matching facilities" else "لا توجد نتائج مطابقة",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
            Button(
                onClick = onResetFilters,
                shape = RoundedCornerShape(50),
                colors = ButtonDefaults.buttonColors(containerColor = EmeraldPrimary)
            ) {
                Text(text = if (isEnglish) "Reset Search" else "إعادة ضبط البحث")
            }
        }
    }
}
