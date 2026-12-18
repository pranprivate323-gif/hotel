package com.example.hotel.data

import com.example.hotel.model.Hotel
import com.example.hotel.model.Room
import com.example.hotel.model.Booking
import com.example.hotel.model.ChatMessage
import com.example.hotel.model.MessageSender

object HotelRepository {
    private val sampleHotels = listOf(
        Hotel(
            id = "1",
            name = "PRDHA Grand Palace & Spa",
            location = "Santorini, Greece",
            rating = 4.9,
            reviewCount = 328,
            pricePerNight = 299.0,
            imageUrl = "https://images.unsplash.com/photo-1566073771259-6a8506099945?auto=format&fit=crop&w=800&q=80",
            category = "Beachfront",
            description = "Experience ultimate luxury overlooking the azure caldera. Featuring private infinity pools, world-class spa treatments, and exquisite Mediterranean dining.",
            amenities = listOf("Free Wi-Fi", "Infinity Pool", "Luxury Spa", "Ocean View", "24/7 Room Service", "Airport Shuttle"),
            rooms = listOf(
                Room("r1", "Caldera Sunset Suite", "Suite", 299.0, 2, "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?auto=format&fit=crop&w=800&q=80", listOf("King Bed", "Private Balcony", "Jacuzzi", "Sea View")),
                Room("r2", "Executive Ocean Villa", "Villa", 499.0, 4, "https://images.unsplash.com/photo-1591088398332-8a7791972843?auto=format&fit=crop&w=800&q=80", listOf("2 King Beds", "Private Pool", "Butler Service", "Terrace"))
            )
        ),
        Hotel(
            id = "2",
            name = "PRDHA Alpine Resort & Retreat",
            location = "Zermatt, Switzerland",
            rating = 4.8,
            reviewCount = 215,
            pricePerNight = 350.0,
            imageUrl = "https://images.unsplash.com/photo-1542314831-068cd1dbfeeb?auto=format&fit=crop&w=800&q=80",
            category = "Mountain",
            description = "Nestled right at the foot of the Matterhorn, offering ski-in/ski-out luxury, cozy alpine fireplaces, and heated outdoor thermal pools.",
            amenities = listOf("Ski-in/Ski-out", "Thermal Pool", "Sauna & Spa", "Fireplace", "Ski Storage", "Gourmet Dining"),
            rooms = listOf(
                Room("r3", "Matterhorn View Chalet", "Chalet", 350.0, 2, "https://images.unsplash.com/photo-1618773928121-c32242e63f39?auto=format&fit=crop&w=800&q=80", listOf("Queen Bed", "Fireplace", "Mountain View", "Balcony")),
                Room("r4", "Alpine Presidential Suite", "Suite", 650.0, 5, "https://images.unsplash.com/photo-1590490360182-c33d57733427?auto=format&fit=crop&w=800&q=80", listOf("3 Bedrooms", "Private Sauna", "Lounge", "Panoramic Views"))
            )
        ),
        Hotel(
            id = "3",
            name = "PRDHA Urban Sky Tower",
            location = "Tokyo, Japan",
            rating = 4.7,
            reviewCount = 412,
            pricePerNight = 220.0,
            imageUrl = "https://images.unsplash.com/photo-1571896349842-33c89424de2d?auto=format&fit=crop&w=800&q=80",
            category = "Urban Luxury",
            description = "Soaring above Shibuya, this modern architectural masterpiece combines minimalist Japanese design with high-tech amenities and rooftop cocktail bars.",
            amenities = listOf("Rooftop Bar", "Fitness Center", "High-speed Wi-Fi", "Executive Lounge", "Subway Access", "Concierge"),
            rooms = listOf(
                Room("r5", "Skyline Deluxe Room", "Double", 220.0, 2, "https://images.unsplash.com/photo-1566665797739-1674de7a421a?auto=format&fit=crop&w=800&q=80", listOf("Double Bed", "City View", "Smart TV", "Work Desk")),
                Room("r6", "Zen Executive Suite", "Suite", 410.0, 3, "https://images.unsplash.com/photo-1591088398332-8a7791972843?auto=format&fit=crop&w=800&q=80", listOf("King Bed", "Tatami Area", "Deep Soak Tub", "Minibar"))
            )
        ),
        Hotel(
            id = "4",
            name = "PRDHA Tropical Oasis Resort",
            location = "Bali, Indonesia",
            rating = 4.9,
            reviewCount = 502,
            pricePerNight = 180.0,
            imageUrl = "https://images.unsplash.com/photo-1520250497591-112f2f40a3f4?auto=format&fit=crop&w=800&q=80",
            category = "Beachfront",
            description = "Surrounded by lush emerald rice terraces and pristine beaches, experience traditional Balinese hospitality paired with modern resort luxury.",
            amenities = listOf("Lagoon Pool", "Yoga Pavilion", "Spa & Wellness", "Beach Access", "Organic Dining", "Scooter Rental"),
            rooms = listOf(
                Room("r7", "Jungle View Villa", "Villa", 180.0, 2, "https://images.unsplash.com/photo-1590490360182-c33d57733427?auto=format&fit=crop&w=800&q=80", listOf("King Bed", "Outdoor Rain Shower", "Balcony", "Garden View"))
            )
        ),
        Hotel(
            id = "5",
            name = "PRDHA Taj Lake Palace",
            location = "Udaipur, Rajasthan, India",
            rating = 4.95,
            reviewCount = 612,
            pricePerNight = 420.0,
            imageUrl = "https://images.unsplash.com/photo-1590073844006-33379778ae09?auto=format&fit=crop&w=800&q=80",
            category = "Heritage",
            description = "Floating like a vision on Lake Pichola, this legendary 18th-century marble palace offers royal courtyards, heritage suites, and private boat transfers.",
            amenities = listOf("Lake View", "Royal Butler", "Private Boat", "Heritage Spa", "Fine Dining", "Historic Tours"),
            rooms = listOf(
                Room("r8", "Mewar Royal Suite", "Suite", 420.0, 2, "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?auto=format&fit=crop&w=800&q=80", listOf("King Bed", "Lake View", "Antique Furnishing", "Jharokha Balcony")),
                Room("r9", "Grand Presidential Palace", "Palace", 850.0, 4, "https://images.unsplash.com/photo-1591088398332-8a7791972843?auto=format&fit=crop&w=800&q=80", listOf("2 King Beds", "Private Terrace", "Jacuzzi", "Dedicated Butler"))
            )
        ),
        Hotel(
            id = "6",
            name = "PRDHA Goa Beach & Sunset Resort",
            location = "Goa, India",
            rating = 4.8,
            reviewCount = 480,
            pricePerNight = 190.0,
            imageUrl = "https://images.unsplash.com/photo-1512343879784-a960bf40e7f2?auto=format&fit=crop&w=800&q=80",
            category = "Beachfront",
            description = "Located on the pristine shores of Palolem Beach, featuring beachfront luxury cottages, palm-fringed infinity pools, and vibrant sunset beachside dining.",
            amenities = listOf("Beachfront", "Infinity Pool", "Sunset Bar", "Water Sports", "Ayurvedic Spa", "Free Wi-Fi"),
            rooms = listOf(
                Room("r10", "Palolem Beach Cottage", "Cottage", 190.0, 2, "https://images.unsplash.com/photo-1566665797739-1674de7a421a?auto=format&fit=crop&w=800&q=80", listOf("Queen Bed", "Sea Breeze Deck", "Hammock", "Rain Shower")),
                Room("r11", "Goan Sunset Villa", "Villa", 340.0, 4, "https://images.unsplash.com/photo-1590490360182-c33d57733427?auto=format&fit=crop&w=800&q=80", listOf("2 Bedrooms", "Private Plunge Pool", "Lounge", "Ocean View"))
            )
        ),
        Hotel(
            id = "7",
            name = "PRDHA Kumarakom Lake & Backwaters",
            location = "Kerala, India",
            rating = 4.9,
            reviewCount = 345,
            pricePerNight = 260.0,
            imageUrl = "https://images.unsplash.com/photo-1602216056096-3b40cc0c9944?auto=format&fit=crop&w=800&q=80",
            category = "Nature & Spa",
            description = "Experience the tranquil backwaters of Kerala in traditional restored heritage villas with private pools, houseboat cruises, and authentic Ayurvedic treatments.",
            amenities = listOf("Backwater Cruise", "Ayurvedic Spa", "Traditional Villas", "Infinity Pool", "Kerala Cuisine", "Yoga Deck"),
            rooms = listOf(
                Room("r12", "Heritage Lake View Villa", "Villa", 260.0, 2, "https://images.unsplash.com/photo-1582719478250-c89cae4dc85b?auto=format&fit=crop&w=800&q=80", listOf("King Bed", "Open-air Bathroom", "Verandah", "Lagoon View"))
            )
        ),
        Hotel(
            id = "8",
            name = "PRDHA Amar Vilas Heritage",
            location = "Agra, Uttar Pradesh, India",
            rating = 4.96,
            reviewCount = 589,
            pricePerNight = 480.0,
            imageUrl = "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=800&q=80",
            category = "Heritage",
            description = "Unmatched luxury with an unobstructed view of the Taj Mahal from every room. Inspired by Mughal architecture with fountains, terraced lawns, and reflecting pools.",
            amenities = listOf("Taj Mahal View", "Mughal Spa", "Fine Dining", "Butler Service", "Terraced Gardens", "Valet Parking"),
            rooms = listOf(
                Room("r13", "Kohinoor Taj View Suite", "Suite", 480.0, 2, "https://images.unsplash.com/photo-1591088398332-8a7791972843?auto=format&fit=crop&w=800&q=80", listOf("King Bed", "Direct Taj View", "Marble Tub", "Private Balcony"))
            )
        ),
        Hotel(
            id = "9",
            name = "PRDHA Jaipur Fort Palace",
            location = "Jaipur, Rajasthan, India",
            rating = 4.88,
            reviewCount = 430,
            pricePerNight = 310.0,
            imageUrl = "https://images.unsplash.com/photo-1599661046827-dacff0c0f09a?auto=format&fit=crop&w=800&q=80",
            category = "Heritage",
            description = "Perched amidst the Aravali hills, this majestic fort palace blends regal Rajasthani architecture, royal courtyards, and starlit rooftop dining.",
            amenities = listOf("Aravali Views", "Royal Courtyard", "Heritage Pool", "Polo Bar", "Traditional Spa", "Cultural Shows"),
            rooms = listOf(
                Room("r14", "Maharaja Heritage Room", "Room", 310.0, 2, "https://images.unsplash.com/photo-1566665797739-1674de7a421a?auto=format&fit=crop&w=800&q=80", listOf("King Bed", "Hand-painted Frescoes", "Courtyard View", "Soaking Tub"))
            )
        )
    )

    fun getHotels(): List<Hotel> = sampleHotels

    fun getHotelById(id: String): Hotel? = sampleHotels.find { it.id == id }

    val initialBookings = mutableListOf(
        Booking(
            id = "BK-8942",
            hotelName = "PRDHA Grand Palace & Spa",
            roomTitle = "Caldera Sunset Suite",
            checkInDate = "Oct 15, 2026",
            checkOutDate = "Oct 20, 2026",
            guests = 2,
            totalPrice = 1495.0,
            qrCodeData = "PRDHA-PASS-BK-8942-SANTORINI",
            status = "Confirmed"
        )
    )

    val initialChatMessages = mutableListOf(
        ChatMessage(
            id = "m1",
            sender = MessageSender.AI,
            text = "Hello! I am your PRDHA AI Travel Concierge. How can I assist you with your stay, room upgrades, local dining recommendations, or booking today?",
            timestamp = "10:00 AM"
        )
    )
}
