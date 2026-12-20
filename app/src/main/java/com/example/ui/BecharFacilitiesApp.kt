package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.EventNote
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.EventNote
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.ui.components.YouthSpaceAppLogoHeader
import com.example.ui.screens.BookingFormSheet
import com.example.ui.screens.BookingsScreen
import com.example.ui.screens.CourseLightboxDialog
import com.example.ui.screens.CoursesGalleryScreen
import com.example.ui.screens.FacilitiesScreen
import com.example.ui.screens.FacilityDetailSheet
import com.example.ui.theme.CardWhite
import com.example.ui.theme.DesertGold
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.WarmSandBackground
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BecharFacilitiesApp(
    viewModel: MainViewModel
) {
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val selectedDomain by viewModel.selectedDomain.collectAsStateWithLifecycle()
    val filteredFacilities by viewModel.filteredFacilities.collectAsStateWithLifecycle()
    val selectedFacility by viewModel.selectedFacility.collectAsStateWithLifecycle()
    val lightboxItem by viewModel.lightboxItem.collectAsStateWithLifecycle()
    val bookingForm by viewModel.bookingForm.collectAsStateWithLifecycle()
    val bookings by viewModel.bookings.collectAsStateWithLifecycle()
    val bookingsCount by viewModel.bookingsCount.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(viewModel) {
        viewModel.snackbarEvents.collectLatest { message ->
            snackbarHostState.showSnackbar(message)
        }
    }

    // Back gesture returns from secondary tabs to Facilities home tab
    if (selectedTab != MainTab.FACILITIES) {
        BackHandler {
            viewModel.selectTab(MainTab.FACILITIES)
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = WarmSandBackground,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = { YouthSpaceAppLogoHeader() },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = CardWhite,
                    titleContentColor = EmeraldPrimary
                )
            )
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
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
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.testTag("bookings_fab")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Add,
                        contentDescription = stringResource(R.string.bookings_add_new)
                    )
                }
            }
        },
        bottomBar = {
            NavigationBar(
                containerColor = CardWhite,
                tonalElevation = 6.dp,
                windowInsets = WindowInsets.navigationBars,
                modifier = Modifier.testTag("bottom_navigation_bar")
            ) {
                // Tab 1: المرافق
                NavigationBarItem(
                    selected = selectedTab == MainTab.FACILITIES,
                    onClick = { viewModel.selectTab(MainTab.FACILITIES) },
                    modifier = Modifier.testTag("nav_tab_facilities"),
                    icon = {
                        Icon(
                            imageVector = if (selectedTab == MainTab.FACILITIES) {
                                Icons.Rounded.AccountBalance
                            } else {
                                Icons.Outlined.AccountBalance
                            },
                            contentDescription = stringResource(R.string.nav_facilities)
                        )
                    },
                    label = {
                        Text(
                            text = stringResource(R.string.nav_facilities),
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = if (selectedTab == MainTab.FACILITIES) FontWeight.Bold else FontWeight.Medium
                            )
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = EmeraldPrimary,
                        indicatorColor = EmeraldPrimary,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )

                // Tab 2: الدورات (Techouse Gallery)
                NavigationBarItem(
                    selected = selectedTab == MainTab.COURSES,
                    onClick = { viewModel.selectTab(MainTab.COURSES) },
                    modifier = Modifier.testTag("nav_tab_courses"),
                    icon = {
                        Icon(
                            imageVector = if (selectedTab == MainTab.COURSES) {
                                Icons.Rounded.School
                            } else {
                                Icons.Outlined.School
                            },
                            contentDescription = stringResource(R.string.nav_courses)
                        )
                    },
                    label = {
                        Text(
                            text = stringResource(R.string.nav_courses),
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = if (selectedTab == MainTab.COURSES) FontWeight.Bold else FontWeight.Medium
                            )
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = EmeraldPrimary,
                        indicatorColor = EmeraldPrimary,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )

                // Tab 3: الحجوزات (Live badge with total active bookings count)
                NavigationBarItem(
                    selected = selectedTab == MainTab.BOOKINGS,
                    onClick = { viewModel.selectTab(MainTab.BOOKINGS) },
                    modifier = Modifier.testTag("nav_tab_bookings"),
                    icon = {
                        BadgedBox(
                            badge = {
                                if (bookingsCount > 0) {
                                    Badge(
                                        containerColor = DesertGold,
                                        contentColor = Color(0xFF2B1A00),
                                        modifier = Modifier.testTag("bookings_nav_badge")
                                    ) {
                                        Text(
                                            text = bookingsCount.toString(),
                                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold)
                                        )
                                    }
                                }
                            }
                        ) {
                            Icon(
                                imageVector = if (selectedTab == MainTab.BOOKINGS) {
                                    Icons.Rounded.EventNote
                                } else {
                                    Icons.Outlined.EventNote
                                },
                                contentDescription = stringResource(R.string.nav_bookings)
                            )
                        }
                    },
                    label = {
                        Text(
                            text = stringResource(R.string.nav_bookings),
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = if (selectedTab == MainTab.BOOKINGS) FontWeight.Bold else FontWeight.Medium
                            )
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        selectedTextColor = EmeraldPrimary,
                        indicatorColor = EmeraldPrimary,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .windowInsetsPadding(WindowInsets(0, 0, 0, 0))
        ) {
            Crossfade(targetState = selectedTab, label = "tab_crossfade") { tab ->
                when (tab) {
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
                }
            }
        }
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
