package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.model.FacilityDomain
import com.example.ui.screens.AccountScreen
import com.example.ui.screens.BookingFormSheet
import com.example.ui.screens.BookingsScreen
import com.example.ui.screens.CourseLightboxDialog
import com.example.ui.screens.CoursesGalleryScreen
import com.example.ui.screens.FacilitiesScreen
import com.example.ui.screens.FacilityDetailSheet
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LanguageTogglePill
import com.example.ui.theme.CardWhite
import com.example.ui.theme.DesertGold
import com.example.ui.theme.EmeraldPrimary
import kotlinx.coroutines.flow.collectLatest

@Composable
fun BecharFacilitiesApp(
    viewModel: MainViewModel
) {
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val language by viewModel.language.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedDomain by viewModel.selectedDomain.collectAsStateWithLifecycle()
    val filteredFacilities by viewModel.filteredFacilities.collectAsStateWithLifecycle()
    val selectedFacility by viewModel.selectedFacility.collectAsStateWithLifecycle()
    val lightboxItem by viewModel.lightboxItem.collectAsStateWithLifecycle()
    val bookingForm by viewModel.bookingForm.collectAsStateWithLifecycle()
    val bookings by viewModel.bookings.collectAsStateWithLifecycle()
    val bookingsCount by viewModel.bookingsCount.collectAsStateWithLifecycle()

    val isEnglish = language == AppLanguage.EN
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(viewModel) {
        viewModel.snackbarEvents.collectLatest { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    if (selectedTab != MainTab.HOME) {
        BackHandler {
            viewModel.selectTab(MainTab.HOME)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color.White,
            contentWindowInsets = WindowInsets.safeDrawing,
            topBar = {
                CleanYouthSpaceTopBar(
                    language = language,
                    onLanguageChange = viewModel::setLanguage,
                    onLogoClick = { viewModel.selectTab(MainTab.HOME) }
                )
            },
            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier.padding(bottom = 86.dp)
                ) { data ->
                    Snackbar(
                        snackbarData = data,
                        containerColor = EmeraldPrimary,
                        contentColor = Color.White,
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            },
            floatingActionButton = {
                if (selectedTab == MainTab.BOOKINGS) {
                    FloatingActionButton(
                        onClick = { viewModel.openBookingForm() },
                        containerColor = DesertGold,
                        contentColor = Color(0xFF2B1A00),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier
                            .padding(bottom = 84.dp)
                            .testTag("bookings_fab")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = stringResource(R.string.bookings_add_new)
                        )
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = innerPadding.calculateTopPadding())
            ) {
                Crossfade(targetState = selectedTab, label = "tab_crossfade") { tab ->
                    when (tab) {
                        MainTab.HOME -> HomeScreen(
                            facilities = filteredFacilities,
                            totalFacilityCount = viewModel.allFacilities.size,
                            searchQuery = searchQuery,
                            selectedDomain = selectedDomain,
                            isEnglish = isEnglish,
                            onSearchChange = viewModel::updateSearchQuery,
                            onDomainSelected = viewModel::selectDomain,
                            onQuickSportsClick = { viewModel.openDomainFromHome(FacilityDomain.SPORTS) },
                            onQuickScienceClick = { viewModel.openDomainFromHome(FacilityDomain.SCIENTIFIC) },
                            onQuickHostelsClick = { viewModel.openDomainFromHome(FacilityDomain.TOURISM) },
                            onQuickCoursesClick = { viewModel.selectTab(MainTab.COURSES) },
                            onQuickMoreClick = { viewModel.openDomainFromHome(FacilityDomain.ALL) },
                            onViewAllClick = { viewModel.selectTab(MainTab.FACILITIES) },
                            onResetFilters = viewModel::resetFilters,
                            onFacilityClick = viewModel::openFacilityDetail
                        )

                        MainTab.FACILITIES -> FacilitiesScreen(
                            facilities = filteredFacilities,
                            totalFacilityCount = viewModel.allFacilities.size,
                            searchQuery = searchQuery,
                            selectedDomain = selectedDomain,
                            onSearchChange = viewModel::updateSearchQuery,
                            onDomainSelected = viewModel::selectDomain,
                            onResetFilters = viewModel::resetFilters,
                            onFacilityClick = viewModel::openFacilityDetail
                        )

                        MainTab.COURSES -> CoursesGalleryScreen(
                            courses = viewModel.techouseCourses,
                            onGalleryItemClick = viewModel::openLightbox
                        )

                        MainTab.BOOKINGS -> BookingsScreen(
                            bookings = bookings,
                            onAddBookingClick = { viewModel.openBookingForm() },
                            onDeleteBooking = viewModel::deleteBooking
                        )

                        MainTab.ACCOUNT -> AccountScreen(
                            language = language,
                            totalFacilities = viewModel.allFacilities.size,
                            totalCourses = viewModel.techouseCourses.size,
                            bookingsCount = bookingsCount,
                            onLanguageChange = viewModel::setLanguage,
                            onOpenBookings = { viewModel.selectTab(MainTab.BOOKINGS) },
                            onNewBookingClick = { viewModel.openBookingForm() },
                            onOpenFacilities = { viewModel.selectTab(MainTab.FACILITIES) },
                            onOpenCourses = { viewModel.selectTab(MainTab.COURSES) }
                        )
                    }
                }
            }
        }

        // Floating pill bottom navigation bar matching the attached mockup
        FloatingBottomNavBar(
            selectedTab = selectedTab,
            bookingsCount = bookingsCount,
            isEnglish = isEnglish,
            onTabSelected = viewModel::selectTab,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 14.dp, vertical = 12.dp)
        )
    }

    selectedFacility?.let { facility ->
        FacilityDetailSheet(
            facility = facility,
            onDismiss = viewModel::closeFacilityDetail,
            onBookClick = { selected -> viewModel.openBookingForm(selected.name) },
            onIntentError = viewModel::showMessage
        )
    }

    if (bookingForm.isVisible) {
        BookingFormSheet(
            formState = bookingForm,
            facilities = viewModel.allFacilities,
            onPlaceChange = viewModel::updateFormPlace,
            onNameChange = viewModel::updateFormName,
            onEmailChange = viewModel::updateFormEmail,
            onPhoneChange = viewModel::updateFormPhone,
            onDateChange = viewModel::updateFormDate,
            onTimeChange = viewModel::updateFormTime,
            onSubmit = viewModel::submitBooking,
            onDismiss = viewModel::closeBookingForm
        )
    }

    lightboxItem?.let { item ->
        CourseLightboxDialog(
            item = item,
            onDismiss = viewModel::closeLightbox
        )
    }
}

@Composable
private fun CleanYouthSpaceTopBar(
    language: AppLanguage,
    onLanguageChange: (AppLanguage) -> Unit,
    onLogoClick: () -> Unit
) {
    Surface(
        color = Color.White,
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Youth Space logo mark (Start: Right in RTL, Left in LTR)
            Box(
                modifier = Modifier
                    .height(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable(onClick = onLogoClick)
                    .padding(horizontal = 2.dp),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_youth_space_logo),
                    contentDescription = stringResource(R.string.cd_youth_space_logo),
                    modifier = Modifier
                        .height(34.dp)
                        .width(74.dp),
                    contentScale = ContentScale.Fit
                )
            }

            // AR / EN language toggle pill (End: Left in RTL, Right in LTR)
            LanguageTogglePill(
                language = language,
                onLanguageChange = onLanguageChange
            )
        }
    }
}

@Composable
private fun FloatingBottomNavBar(
    selectedTab: MainTab,
    bookingsCount: Int,
    isEnglish: Boolean,
    onTabSelected: (MainTab) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 14.dp,
                shape = RoundedCornerShape(28.dp),
                ambientColor = Color.Black.copy(alpha = 0.14f),
                spotColor = EmeraldPrimary.copy(alpha = 0.22f)
            )
            .testTag("bottom_navigation_bar"),
        shape = RoundedCornerShape(28.dp),
        color = CardWhite.copy(alpha = 0.98f),
        border = BorderStroke(1.dp, Color(0xFFE7EFEA))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            FloatingNavItem(
                label = if (isEnglish) "Home" else "الرئيسية",
                selected = selectedTab == MainTab.HOME,
                icon = if (selectedTab == MainTab.HOME) Icons.Rounded.Home else Icons.Outlined.Home,
                onClick = { onTabSelected(MainTab.HOME) },
                testTag = "nav_tab_home",
                modifier = Modifier.weight(1f)
            )
            FloatingNavItem(
                label = if (isEnglish) "Places" else "المرافق",
                selected = selectedTab == MainTab.FACILITIES,
                icon = if (selectedTab == MainTab.FACILITIES) Icons.Rounded.Explore else Icons.Outlined.Explore,
                onClick = { onTabSelected(MainTab.FACILITIES) },
                testTag = "nav_tab_facilities",
                modifier = Modifier.weight(1f)
            )
            FloatingNavItem(
                label = if (isEnglish) "Courses" else "الدورات",
                selected = selectedTab == MainTab.COURSES,
                icon = if (selectedTab == MainTab.COURSES) Icons.Rounded.School else Icons.Outlined.School,
                onClick = { onTabSelected(MainTab.COURSES) },
                testTag = "nav_tab_courses",
                modifier = Modifier.weight(1f)
            )
            FloatingNavItem(
                label = if (isEnglish) "Bookings" else "الحجوزات",
                selected = selectedTab == MainTab.BOOKINGS,
                icon = if (selectedTab == MainTab.BOOKINGS) Icons.Rounded.GridView else Icons.Outlined.GridView,
                badgeCount = bookingsCount,
                onClick = { onTabSelected(MainTab.BOOKINGS) },
                testTag = "nav_tab_bookings",
                modifier = Modifier.weight(1f)
            )
            FloatingNavItem(
                label = if (isEnglish) "Account" else "حسابي",
                selected = selectedTab == MainTab.ACCOUNT,
                icon = if (selectedTab == MainTab.ACCOUNT) Icons.Rounded.Person else Icons.Outlined.Person,
                onClick = { onTabSelected(MainTab.ACCOUNT) },
                testTag = "nav_tab_account",
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun FloatingNavItem(
    label: String,
    selected: Boolean,
    icon: ImageVector,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier,
    badgeCount: Int = 0
) {
    val containerColor = if (selected) EmeraldPrimary else Color.Transparent
    val contentColor = if (selected) Color.White else Color(0xFF3E4E47)

    Box(
        modifier = modifier
            .height(58.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(containerColor)
            .clickable(onClick = onClick)
            .testTag(testTag),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 4.dp)
        ) {
            if (badgeCount > 0) {
                BadgedBox(
                    badge = {
                        Badge(
                            containerColor = DesertGold,
                            contentColor = Color(0xFF2B1A00),
                            modifier = Modifier.testTag("bookings_nav_badge")
                        ) {
                            Text(
                                text = badgeCount.toString(),
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 9.sp
                                )
                            )
                        }
                    }
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        tint = contentColor,
                        modifier = Modifier.size(22.dp)
                    )
                }
            } else {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = contentColor,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                    fontSize = 10.sp
                ),
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
