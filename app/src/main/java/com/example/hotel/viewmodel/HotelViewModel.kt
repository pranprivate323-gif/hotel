package com.example.hotel.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.hotel.data.HotelRepository
import com.example.hotel.model.Booking
import com.example.hotel.model.ChatMessage
import com.example.hotel.model.Hotel
import com.example.hotel.model.MessageSender
import com.example.hotel.model.Room
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HotelViewModel : ViewModel() {
    var hotels by mutableStateOf(HotelRepository.getHotels())
        private set

    var searchQuery by mutableStateOf("")
        private set

    var selectedCategory by mutableStateOf("All")
        private set

    var selectedHotel by mutableStateOf<Hotel?>(null)
        private set

    var selectedRoom by mutableStateOf<Room?>(null)
        private set

    var bookings by mutableStateOf<List<Booking>>(HotelRepository.initialBookings)
        private set

    var chatMessages by mutableStateOf<List<ChatMessage>>(HotelRepository.initialChatMessages)
        private set

    var favoriteHotelIds by mutableStateOf(setOf<String>())
        private set

    var isManagerLoggedIn by mutableStateOf(false)
        private set

    var managerLoginError by mutableStateOf<String?>(null)
        private set

    var isCustomerLoggedIn by mutableStateOf(false)
        private set

    var customerName by mutableStateOf("Eleanor Vance")
        private set

    var customerEmail by mutableStateOf("eleanor.vance@example.com")
        private set

    var paymentScreenshotAttached by mutableStateOf(false)
        private set

    fun loginWithGoogle(name: String, email: String) {
        customerName = name.ifBlank { "Valued Customer" }
        customerEmail = email.ifBlank { "customer@gmail.com" }
        isCustomerLoggedIn = true
    }

    fun logoutCustomer() {
        isCustomerLoggedIn = false
    }

    fun setPaymentScreenshot(attached: Boolean) {
        paymentScreenshotAttached = attached
    }

    val categories = listOf("All", "Beachfront", "Mountain", "Urban Luxury", "Heritage", "Nature & Spa")

    fun loginManager(pin: String): Boolean {
        if (pin == "1234" || pin == "admin") {
            isManagerLoggedIn = true
            managerLoginError = null
            return true
        } else {
            managerLoginError = "Invalid PIN. Try '1234'"
            return false
        }
    }

    fun logoutManager() {
        isManagerLoggedIn = false
        managerLoginError = null
    }

    fun updateHotelPrice(hotelId: String, newPrice: Double) {
        hotels = hotels.map { h ->
            if (h.id == hotelId) h.copy(pricePerNight = newPrice) else h
        }
        if (selectedHotel?.id == hotelId) {
            selectedHotel = selectedHotel?.copy(pricePerNight = newPrice)
        }
    }

    fun updateRoomPrice(hotelId: String, roomId: String, newPrice: Double) {
        hotels = hotels.map { h ->
            if (h.id == hotelId) {
                val updatedRooms = h.rooms.map { r ->
                    if (r.id == roomId) r.copy(price = newPrice) else r
                }
                h.copy(rooms = updatedRooms)
            } else {
                h
            }
        }
        if (selectedHotel?.id == hotelId) {
            selectedHotel = selectedHotel?.copy(
                rooms = selectedHotel!!.rooms.map { r -> if (r.id == roomId) r.copy(price = newPrice) else r }
            )
        }
    }

    fun addCustomHotel(name: String, location: String, price: Double, category: String, description: String, imageUrl: String) {
        val newHotel = Hotel(
            id = "custom_${System.currentTimeMillis()}",
            name = name,
            location = location,
            rating = 4.9,
            reviewCount = 1,
            pricePerNight = price,
            imageUrl = imageUrl.ifBlank { "https://images.unsplash.com/photo-1566073771259-6a8506099945?auto=format&fit=crop&w=800&q=80" },
            category = category.ifBlank { "Heritage" },
            description = description.ifBlank { "Custom manager-added luxury tourist stay." },
            amenities = listOf("Free Wi-Fi", "Luxury Suite", "Concierge", "Swimming Pool", "Spa"),
            rooms = listOf(
                Room("rc_${System.currentTimeMillis()}", "Deluxe Suite", "Suite", price, 2, "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?auto=format&fit=crop&w=800&q=80", listOf("King Bed", "Scenic View", "Balcony"))
            )
        )
        hotels = listOf(newHotel) + hotels
    }

    fun updateSearchQuery(query: String) {
        searchQuery = query
    }

    fun selectCategory(category: String) {
        selectedCategory = category
    }

    fun selectHotel(hotel: Hotel?) {
        selectedHotel = hotel
    }

    fun selectRoom(room: Room?) {
        selectedRoom = room
    }

    fun toggleFavorite(hotelId: String) {
        val current = favoriteHotelIds
        favoriteHotelIds = if (current.contains(hotelId)) {
            current - hotelId
        } else {
            current + hotelId
        }
    }

    fun filteredHotels(): List<Hotel> {
        return hotels.filter { hotel ->
            val matchesCategory = selectedCategory == "All" || hotel.category.equals(selectedCategory, ignoreCase = true)
            val matchesSearch = searchQuery.isBlank() ||
                    hotel.name.contains(searchQuery, ignoreCase = true) ||
                    hotel.location.contains(searchQuery, ignoreCase = true)
            matchesCategory && matchesSearch
        }
    }

    fun addBooking(hotelName: String, roomTitle: String, checkIn: String, checkOut: String, guests: Int, price: Double): Booking {
        val newBooking = Booking(
            id = "BK-${(1000..9999).random()}",
            hotelName = hotelName,
            roomTitle = roomTitle,
            checkInDate = checkIn,
            checkOutDate = checkOut,
            guests = guests,
            totalPrice = price,
            qrCodeData = "PRDHA-PASS-${System.currentTimeMillis()}",
            status = "Confirmed"
        )
        bookings = listOf(newBooking) + bookings
        return newBooking
    }

    fun sendUserMessage(text: String) {
        if (text.isBlank()) return
        val timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
        val currentTime = timeFormat.format(Date())

        val userMsg = ChatMessage(
            id = "m_${System.currentTimeMillis()}",
            sender = MessageSender.USER,
            text = text,
            timestamp = currentTime
        )
        chatMessages = chatMessages + userMsg

        // AI Concierge response logic
        val aiResponseText = generateAiResponse(text)
        val aiMsg = ChatMessage(
            id = "m_ai_${System.currentTimeMillis()}",
            sender = MessageSender.AI,
            text = aiResponseText,
            timestamp = currentTime
        )
        chatMessages = chatMessages + aiMsg
    }

    private fun generateAiResponse(query: String): String {
        val q = query.lowercase()
        return when {
            q.contains("pool") || q.contains("swimming") ->
                "Our resorts feature stunning infinity pools and heated thermal baths. PRDHA Grand Palace in Santorini and PRDHA Tropical Oasis in Bali have direct poolside cocktail service!"
            q.contains("spa") || q.contains("massage") ->
                "All PRDHA hotels feature world-class wellness spas offering holistic massages, aromatherapy, and hydrotherapy. You can request a spa booking directly through me!"
            q.contains("cancel") || q.contains("refund") ->
                "PRDHA offers flexible cancellation up to 48 hours before check-in with full refunds. You can manage your bookings under 'My Bookings'."
            q.contains("recommend") || q.contains("best") || q.contains("suggest") ->
                "If you love breathtaking ocean views, I highly recommend PRDHA Grand Palace in Santorini. For winter sports and cozy fireplaces, PRDHA Alpine Resort in Zermatt is unmatched!"
            q.contains("breakfast") || q.contains("dining") ->
                "Complimentary gourmet artisan breakfast is included with all Suite and Villa bookings. Room service is available 24/7."
            else ->
                "That's a great question! As your PRDHA AI Concierge, I can help you find luxury rooms, recommend top dining spots, book spa treatments, or answer any hotel policy questions. How else can I assist your journey?"
        }
    }
}
