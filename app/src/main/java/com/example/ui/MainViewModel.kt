package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.BookingEntity
import com.example.data.model.CourseGalleryItem
import com.example.data.model.Facility
import com.example.data.model.FacilityDomain
import com.example.data.model.TechouseCourse
import com.example.data.repository.BecharFacilitiesData
import com.example.data.repository.BookingRepository
import com.example.data.repository.TechouseCoursesData
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class MainTab {
    HOME,
    FACILITIES,
    COURSES,
    BOOKINGS,
    ACCOUNT
}

enum class AppLanguage {
    AR,
    EN
}

data class BookingFormState(
    val isVisible: Boolean = false,
    val placeName: String = "",
    val fullName: String = "",
    val email: String = "",
    val phone: String = "",
    val date: String = "2026-12-20",
    val time: String = "14:00",
    val placeError: String? = null,
    val fullNameError: String? = null,
    val emailError: String? = null,
    val phoneError: String? = null,
    val dateError: String? = null,
    val timeError: String? = null
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.getInstance(application)
    private val bookingRepository = BookingRepository(application, database.bookingDao())
    private val uiPrefs = application.getSharedPreferences("bechar_ui_prefs", android.content.Context.MODE_PRIVATE)

    val allFacilities: List<Facility> = BecharFacilitiesData.allFacilities
    val techouseCourses: List<TechouseCourse> = TechouseCoursesData.courses

    private val _selectedTab = MutableStateFlow(MainTab.HOME)
    val selectedTab: StateFlow<MainTab> = _selectedTab.asStateFlow()

    private val _language = MutableStateFlow(
        if (uiPrefs.getString("app_lang", "AR") == "EN") AppLanguage.EN else AppLanguage.AR
    )
    val language: StateFlow<AppLanguage> = _language.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedDomain = MutableStateFlow(FacilityDomain.ALL)
    val selectedDomain: StateFlow<FacilityDomain> = _selectedDomain.asStateFlow()

    private val _selectedFacility = MutableStateFlow<Facility?>(null)
    val selectedFacility: StateFlow<Facility?> = _selectedFacility.asStateFlow()

    private val _lightboxItem = MutableStateFlow<CourseGalleryItem?>(null)
    val lightboxItem: StateFlow<CourseGalleryItem?> = _lightboxItem.asStateFlow()

    private val _bookingForm = MutableStateFlow(BookingFormState())
    val bookingForm: StateFlow<BookingFormState> = _bookingForm.asStateFlow()

    private val _snackbarEvents = MutableSharedFlow<String>()
    val snackbarEvents: SharedFlow<String> = _snackbarEvents.asSharedFlow()

    val filteredFacilities: StateFlow<List<Facility>> = combine(
        _searchQuery,
        _selectedDomain
    ) { query, domain ->
        val normalized = query.trim().lowercase()
        allFacilities.filter { facility ->
            val matchesDomain = domain == FacilityDomain.ALL || facility.domain == domain
            val matchesQuery = normalized.isEmpty() ||
                facility.name.lowercase().contains(normalized) ||
                facility.nameEn.lowercase().contains(normalized) ||
                facility.subtype.lowercase().contains(normalized) ||
                facility.municipality.lowercase().contains(normalized) ||
                facility.description.lowercase().contains(normalized) ||
                facility.domain.labelAr.lowercase().contains(normalized) ||
                facility.domain.labelEn.lowercase().contains(normalized)
            matchesDomain && matchesQuery
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = allFacilities
    )

    val bookings: StateFlow<List<BookingEntity>> = bookingRepository.allBookings
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val bookingsCount: StateFlow<Int> = bookingRepository.bookingsCount
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = 0
        )

    init {
        viewModelScope.launch {
            bookingRepository.ensureInitialBookingSeeded()
        }
    }

    fun selectTab(tab: MainTab) {
        _selectedTab.value = tab
    }

    fun setLanguage(lang: AppLanguage) {
        _language.value = lang
        uiPrefs.edit().putString("app_lang", lang.name).apply()
    }

    fun openDomainFromHome(domain: FacilityDomain) {
        _selectedDomain.value = domain
        _selectedTab.value = MainTab.FACILITIES
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectDomain(domain: FacilityDomain) {
        _selectedDomain.value = domain
    }

    fun resetFilters() {
        _searchQuery.value = ""
        _selectedDomain.value = FacilityDomain.ALL
    }

    fun openFacilityDetail(facility: Facility) {
        _selectedFacility.value = facility
    }

    fun closeFacilityDetail() {
        _selectedFacility.value = null
    }

    fun openLightbox(item: CourseGalleryItem) {
        _lightboxItem.value = item
    }

    fun closeLightbox() {
        _lightboxItem.value = null
    }

    fun openBookingForm(prefilledFacilityName: String = "") {
        _selectedFacility.value = null
        _bookingForm.value = BookingFormState(
            isVisible = true,
            placeName = prefilledFacilityName.ifBlank { allFacilities.firstOrNull()?.name.orEmpty() }
        )
    }

    fun closeBookingForm() {
        _bookingForm.update { it.copy(isVisible = false) }
    }

    fun updateFormPlace(value: String) {
        _bookingForm.update { it.copy(placeName = value, placeError = null) }
    }

    fun updateFormName(value: String) {
        _bookingForm.update { it.copy(fullName = value, fullNameError = null) }
    }

    fun updateFormEmail(value: String) {
        _bookingForm.update { it.copy(email = value, emailError = null) }
    }

    fun updateFormPhone(value: String) {
        _bookingForm.update { it.copy(phone = value, phoneError = null) }
    }

    fun updateFormDate(value: String) {
        _bookingForm.update { it.copy(date = value, dateError = null) }
    }

    fun updateFormTime(value: String) {
        _bookingForm.update { it.copy(time = value, timeError = null) }
    }

    fun submitBooking() {
        val current = _bookingForm.value
        val placeError = if (current.placeName.isBlank()) "يرجى اختيار المرفق" else null
        val nameError = if (current.fullName.trim().length < 2) "يرجى إدخال الاسم الكامل" else null
        val emailPattern = Regex("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")
        val emailError = if (!emailPattern.matches(current.email.trim())) "يرجى إدخال بريد إلكتروني صحيح" else null
        val digitsOnly = current.phone.filter { it.isDigit() }
        val phoneError = if (digitsOnly.length < 8) "يرجى إدخال رقم هاتف صحيح" else null
        val dateError = if (current.date.isBlank()) "يرجى تحديد تاريخ الحجز" else null
        val timeError = if (current.time.isBlank()) "يرجى تحديد وقت الحجز" else null

        if (listOf(placeError, nameError, emailError, phoneError, dateError, timeError).any { it != null }) {
            _bookingForm.update {
                it.copy(
                    placeError = placeError,
                    fullNameError = nameError,
                    emailError = emailError,
                    phoneError = phoneError,
                    dateError = dateError,
                    timeError = timeError
                )
            }
            return
        }

        viewModelScope.launch {
            bookingRepository.addBooking(
                placeName = current.placeName,
                fullName = current.fullName,
                email = current.email,
                phone = current.phone,
                date = current.date,
                time = current.time
            )
            _bookingForm.value = BookingFormState(isVisible = false)
            _selectedTab.value = MainTab.BOOKINGS
            _snackbarEvents.emit("تم حفظ الحجز بنجاح")
        }
    }

    fun deleteBooking(id: Int) {
        viewModelScope.launch {
            bookingRepository.deleteBooking(id)
            _snackbarEvents.emit("تم حذف الحجز بنجاح")
        }
    }

    fun showMessage(message: String) {
        viewModelScope.launch {
            _snackbarEvents.emit(message)
        }
    }
}
