package com.example.data.repository

import android.content.Context
import com.example.data.local.BookingDao
import com.example.data.local.BookingEntity
import kotlinx.coroutines.flow.Flow

class BookingRepository(
    context: Context,
    private val bookingDao: BookingDao
) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    val allBookings: Flow<List<BookingEntity>> = bookingDao.getAllBookings()
    val bookingsCount: Flow<Int> = bookingDao.getBookingsCount()

    suspend fun ensureInitialBookingSeeded() {
        if (!prefs.getBoolean(KEY_SEEDED, false)) {
            bookingDao.insertBooking(
                BookingEntity(
                    placeName = "Debdd",
                    fullName = "test",
                    email = "tes@test.Test",
                    phone = "0672023497",
                    date = "2026-12-12",
                    time = "12:12",
                    createdAt = 1765541520000L
                )
            )
            prefs.edit().putBoolean(KEY_SEEDED, true).apply()
        }
    }

    suspend fun addBooking(
        placeName: String,
        fullName: String,
        email: String,
        phone: String,
        date: String,
        time: String
    ) {
        bookingDao.insertBooking(
            BookingEntity(
                placeName = placeName.trim(),
                fullName = fullName.trim(),
                email = email.trim(),
                phone = phone.trim(),
                date = date.trim(),
                time = time.trim(),
                createdAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun deleteBooking(id: Int) {
        bookingDao.deleteBookingById(id)
    }

    companion object {
        private const val PREFS_NAME = "bechar_bookings_prefs"
        private const val KEY_SEEDED = "has_seeded_initial_booking_v1"
    }
}
