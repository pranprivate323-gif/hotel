package com.example.hotel.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hotel.viewmodel.HotelViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingScreen(
    viewModel: HotelViewModel,
    onBackClick: () -> Unit,
    onConfirmBooking: (String, String, String, String, Int, Double) -> Unit
) {
    val hotel = viewModel.selectedHotel
    val room = viewModel.selectedRoom

    var checkIn by remember { mutableStateOf("Oct 20, 2026") }
    var checkOut by remember { mutableStateOf("Oct 25, 2026") }
    var guests by remember { mutableIntStateOf(2) }
    var includeBreakfast by remember { mutableStateOf(true) }
    var includeAirportPickup by remember { mutableStateOf(false) }
    var showErrorDialog by remember { mutableStateOf(false) }

    val basePrice = (room?.price ?: 200.0) * 5
    val breakfastPrice = if (includeBreakfast) 100.0 else 0.0
    val pickupPrice = if (includeAirportPickup) 75.0 else 0.0
    val totalPrice = basePrice + breakfastPrice + pickupPrice

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Complete Reservation") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = hotel?.name ?: "Hotel", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text(text = room?.title ?: "Room", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "$${room?.price?.toInt() ?: 200} / night • 5 nights", fontWeight = FontWeight.Medium, color = MaterialTheme.colorScheme.primary)
                }
            }

            Text("Reservation Details", fontWeight = FontWeight.Bold, fontSize = 18.sp)

            OutlinedTextField(
                value = checkIn,
                onValueChange = { checkIn = it },
                label = { Text("Check-in Date") },
                leadingIcon = { Icon(Icons.Default.DateRange, contentDescription = null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            OutlinedTextField(
                value = checkOut,
                onValueChange = { checkOut = it },
                label = { Text("Check-out Date") },
                leadingIcon = { Icon(Icons.Default.DateRange, contentDescription = null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Guests", fontWeight = FontWeight.Medium)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { if (guests > 1) guests-- }) { Text("-", fontWeight = FontWeight.Bold, fontSize = 20.sp) }
                    Text("$guests", fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.padding(horizontal = 8.dp))
                    IconButton(onClick = { guests++ }) { Text("+", fontWeight = FontWeight.Bold, fontSize = 20.sp) }
                }
            }

            HorizontalDivider()

            Text("Add-on Experiences", fontWeight = FontWeight.Bold, fontSize = 18.sp)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Gourmet Artisan Breakfast", fontWeight = FontWeight.Medium)
                    Text("Daily breakfast for all guests ($100 total)", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(checked = includeBreakfast, onCheckedChange = { includeBreakfast = it })
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("VIP Airport Chauffeur Pickup", fontWeight = FontWeight.Medium)
                    Text("Private luxury transfer ($75)", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Switch(checked = includeAirportPickup, onCheckedChange = { includeAirportPickup = it })
            }

            HorizontalDivider()

            Text("Payment & Billing Information", fontWeight = FontWeight.Bold, fontSize = 18.sp)

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Official PRDHA Payment Contact:", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    Text("📱 Phone / WhatsApp Pay: +91 98765 43210", fontSize = 14.sp)
                    Text("🏦 UPI / Bank ID: prdha.hotels@okhdfcbank", fontSize = 14.sp)
                    Text("Transfer total amount to the contact above, then attach your payment success screenshot below.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            // Screenshot Upload Option
            OutlinedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Payment Success Screenshot", fontWeight = FontWeight.Bold)
                        Text(
                            if (viewModel.paymentScreenshotAttached) "Receipt attached successfully ✓" else "Required: Upload payment success receipt",
                            style = MaterialTheme.typography.bodySmall,
                            color = if (viewModel.paymentScreenshotAttached) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                        )
                    }
                    Button(
                        onClick = {
                            viewModel.setPaymentScreenshot(!viewModel.paymentScreenshotAttached)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (viewModel.paymentScreenshotAttached) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text(if (viewModel.paymentScreenshotAttached) "Change" else "Upload Receipt")
                    }
                }
            }

            HorizontalDivider()

            Text("Price Summary", fontWeight = FontWeight.Bold, fontSize = 18.sp)

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Room (5 nights)")
                        Text("$${basePrice.toInt()}")
                    }
                    if (includeBreakfast) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Breakfast")
                            Text("$100")
                        }
                    }
                    if (includeAirportPickup) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Airport Pickup")
                            Text("$75")
                        }
                    }
                    HorizontalDivider()
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Total Amount", fontWeight = FontWeight.Bold)
                        Text("$${totalPrice.toInt()}", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary, fontSize = 18.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    if (!viewModel.paymentScreenshotAttached) {
                        showErrorDialog = true
                    } else {
                        onConfirmBooking(
                            hotel?.name ?: "PRDHA Resort",
                            room?.title ?: "Luxury Suite",
                            checkIn,
                            checkOut,
                            guests,
                            totalPrice
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.CreditCard, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Confirm & Submit Payment", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }

    if (showErrorDialog) {
        AlertDialog(
            onDismissRequest = { showErrorDialog = false },
            title = { Text("Payment Receipt Required") },
            text = { Text("Please attach your payment successful screenshot/receipt before confirming your reservation.") },
            confirmButton = {
                Button(onClick = { showErrorDialog = false }) {
                    Text("OK")
                }
            }
        )
    }
}
