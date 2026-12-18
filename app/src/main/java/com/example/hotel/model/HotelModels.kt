package com.example.hotel.model

data class Hotel(
    val id: String,
    val name: String,
    val location: String,
    val rating: Double,
    val reviewCount: Int,
    val pricePerNight: Double,
    val imageUrl: String,
    val category: String,
    val description: String,
    val amenities: List<String>,
    val rooms: List<Room>
)

data class Room(
    val id: String,
    val title: String,
    val type: String,
    val price: Double,
    val capacity: Int,
    val imageUrl: String,
    val amenities: List<String>
)

data class Booking(
    val id: String,
    val hotelName: String,
    val roomTitle: String,
    val checkInDate: String,
    val checkOutDate: String,
    val guests: Int,
    val totalPrice: Double,
    val qrCodeData: String,
    val status: String = "Confirmed"
)

data class ChatMessage(
    val id: String,
    val sender: MessageSender,
    val text: String,
    val timestamp: String
)

enum class MessageSender {
    USER, AI
}
