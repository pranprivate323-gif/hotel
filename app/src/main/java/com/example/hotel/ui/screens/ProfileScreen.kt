package com.example.hotel.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hotel.viewmodel.HotelViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    viewModel: HotelViewModel
) {
    val favoritesCount = viewModel.favoriteHotelIds.size
    var showLoginDialog by remember { mutableStateOf(false) }
    var showGoogleLoginDialog by remember { mutableStateOf(false) }
    var showManagerPanel by remember { mutableStateOf(false) }
    var showAddHotelDialog by remember { mutableStateOf(false) }
    var editingHotelId by remember { mutableStateOf<String?>(null) }
    var pinInput by remember { mutableStateOf("") }
    var editPriceInput by remember { mutableStateOf("") }

    // New hotel form states
    var newHotelName by remember { mutableStateOf("") }
    var newHotelLocation by remember { mutableStateOf("") }
    var newHotelPrice by remember { mutableStateOf("") }
    var newHotelCategory by remember { mutableStateOf("Heritage") }
    var newHotelDescription by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("PRDHA Member Profile", fontWeight = FontWeight.Bold) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(4.dp))

            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.size(80.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(45.dp), tint = MaterialTheme.colorScheme.onPrimaryContainer)
                }
            }

            Text(if (viewModel.isCustomerLoggedIn) viewModel.customerName else "Eleanor Vance", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Text(
                if (viewModel.isManagerLoggedIn) "Hotel Manager (Account Control Active)" else if (viewModel.isCustomerLoggedIn) "${viewModel.customerEmail} • Google Verified Customer" else "eleanor.vance@example.com • Gold Tier Member",
                style = MaterialTheme.typography.bodyMedium,
                color = if (viewModel.isManagerLoggedIn || viewModel.isCustomerLoggedIn) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = if (viewModel.isManagerLoggedIn || viewModel.isCustomerLoggedIn) FontWeight.Bold else FontWeight.Normal
            )

            // Customer Google Login Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (viewModel.isCustomerLoggedIn) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (viewModel.isCustomerLoggedIn) "Signed in as ${viewModel.customerName}" else "Customer Google Login",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            Text(
                                text = if (viewModel.isCustomerLoggedIn) viewModel.customerEmail else "Any customer can sign in using Google",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Button(
                        onClick = {
                            if (viewModel.isCustomerLoggedIn) {
                                viewModel.logoutCustomer()
                            } else {
                                showGoogleLoginDialog = true
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (viewModel.isCustomerLoggedIn) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text(if (viewModel.isCustomerLoggedIn) "Sign Out" else "Sign in with Google")
                    }
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("PRDHA Rewards Points", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("12,450 pts", fontWeight = FontWeight.Bold, fontSize = 22.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primary
                    ) {
                        Text("Redeem", modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Manager Access / Account Control Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        if (viewModel.isManagerLoggedIn) {
                            showManagerPanel = true
                        } else {
                            showLoginDialog = true
                        }
                    },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (viewModel.isManagerLoggedIn) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Lock,
                        contentDescription = null,
                        tint = if (viewModel.isManagerLoggedIn) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (viewModel.isManagerLoggedIn) "Manager Control Panel (Active)" else "Manager Access & Price Control",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                        Text(
                            text = if (viewModel.isManagerLoggedIn) "Tap to manage prices & add Indian tourist stays" else "Requires Manager PIN login to edit pricing & listings",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                ProfileMenuItem(icon = Icons.Default.Favorite, title = "Saved Wishlist ($favoritesCount hotels)") {}
                ProfileMenuItem(icon = Icons.Default.CardGiftcard, title = "Vouchers & Member Perks") {}
                ProfileMenuItem(icon = Icons.Default.Notifications, title = "Notification Preferences") {}
                ProfileMenuItem(icon = Icons.Default.Settings, title = "App Settings & Currency") {}
            }
        }
    }

    // Google Login Dialog
    if (showGoogleLoginDialog) {
        var nameInput by remember { mutableStateOf("Aarav Sharma") }
        var emailInput by remember { mutableStateOf("aarav.sharma@gmail.com") }

        AlertDialog(
            onDismissRequest = { showGoogleLoginDialog = false },
            title = { Text("Customer Google Sign-In") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Any customer can log in using Google:")
                    OutlinedTextField(value = nameInput, onValueChange = { nameInput = it }, label = { Text("Full Name") }, singleLine = true)
                    OutlinedTextField(value = emailInput, onValueChange = { emailInput = it }, label = { Text("Google Email") }, singleLine = true)
                }
            },
            confirmButton = {
                Button(onClick = {
                    viewModel.loginWithGoogle(nameInput, emailInput)
                    showGoogleLoginDialog = false
                }) {
                    Text("Continue with Google")
                }
            },
            dismissButton = {
                TextButton(onClick = { showGoogleLoginDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    // Manager Login Dialog
    if (showLoginDialog) {
        AlertDialog(
            onDismissRequest = { showLoginDialog = false },
            title = { Text("Manager Account Login") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Enter Manager PIN (Hint: 1234):")
                    OutlinedTextField(
                        value = pinInput,
                        onValueChange = { pinInput = it },
                        label = { Text("Manager PIN") },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true
                    )
                    if (viewModel.managerLoginError != null) {
                        Text(viewModel.managerLoginError!!, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                    }
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (viewModel.loginManager(pinInput)) {
                        showLoginDialog = false
                        pinInput = ""
                        showManagerPanel = true
                    }
                }) {
                    Text("Login")
                }
            },
            dismissButton = {
                TextButton(onClick = { showLoginDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    // Manager Control Panel Dialog
    if (showManagerPanel) {
        AlertDialog(
            onDismissRequest = { showManagerPanel = false },
            title = {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Manager Price & Stay Control", fontWeight = FontWeight.Bold)
                    TextButton(onClick = {
                        viewModel.logoutManager()
                        showManagerPanel = false
                    }) {
                        Text("Logout", color = MaterialTheme.colorScheme.error)
                    }
                }
            },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(380.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = { showAddHotelDialog = true },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Add Indian Tourist Stay / Custom Hotel")
                    }

                    Text("Manage Hotel Prices Per Night:", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)

                    LazyColumn(
                        modifier = Modifier.fillMaxWidth().weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(viewModel.hotels) { hotel ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(hotel.name, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                        Text(hotel.location, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        Text("\$${hotel.pricePerNight.toInt()} / night", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    }
                                    IconButton(onClick = {
                                        editingHotelId = hotel.id
                                        editPriceInput = hotel.pricePerNight.toInt().toString()
                                    }) {
                                        Icon(Icons.Default.Edit, contentDescription = "Edit Price", tint = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(onClick = { showManagerPanel = false }) {
                    Text("Done")
                }
            }
        )
    }

    // Edit Price Dialog
    if (editingHotelId != null) {
        AlertDialog(
            onDismissRequest = { editingHotelId = null },
            title = { Text("Edit Price Amount") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Enter new price per night ($):")
                    OutlinedTextField(
                        value = editPriceInput,
                        onValueChange = { editPriceInput = it },
                        label = { Text("Price ($)") },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    val newPrice = editPriceInput.toDoubleOrNull()
                    if (newPrice != null && editingHotelId != null) {
                        viewModel.updateHotelPrice(editingHotelId!!, newPrice)
                        editingHotelId = null
                    }
                }) {
                    Text("Save Price")
                }
            },
            dismissButton = {
                TextButton(onClick = { editingHotelId = null }) {
                    Text("Cancel")
                }
            }
        )
    }

    // Add Custom Hotel Dialog
    if (showAddHotelDialog) {
        AlertDialog(
            onDismissRequest = { showAddHotelDialog = false },
            title = { Text("Add Indian Tourist Stay") },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(value = newHotelName, onValueChange = { newHotelName = it }, label = { Text("Resort / Hotel Name") }, singleLine = true)
                    OutlinedTextField(value = newHotelLocation, onValueChange = { newHotelLocation = it }, label = { Text("Location (e.g. Udaipur, India)") }, singleLine = true)
                    OutlinedTextField(value = newHotelPrice, onValueChange = { newHotelPrice = it }, label = { Text("Price Per Night ($)") }, singleLine = true)
                    OutlinedTextField(value = newHotelCategory, onValueChange = { newHotelCategory = it }, label = { Text("Category (Heritage / Beachfront)") }, singleLine = true)
                    OutlinedTextField(value = newHotelDescription, onValueChange = { newHotelDescription = it }, label = { Text("Description") })
                }
            },
            confirmButton = {
                Button(onClick = {
                    val price = newHotelPrice.toDoubleOrNull() ?: 250.0
                    if (newHotelName.isNotBlank() && newHotelLocation.isNotBlank()) {
                        viewModel.addCustomHotel(
                            name = newHotelName,
                            location = newHotelLocation,
                            price = price,
                            category = newHotelCategory,
                            description = newHotelDescription,
                            imageUrl = "https://images.unsplash.com/photo-1566073771259-6a8506099945?auto=format&fit=crop&w=800&q=80"
                        )
                        showAddHotelDialog = false
                        newHotelName = ""
                        newHotelLocation = ""
                        newHotelPrice = ""
                        newHotelDescription = ""
                    }
                }) {
                    Text("Add Stay")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddHotelDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
fun ProfileMenuItem(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = title, fontWeight = FontWeight.Medium, fontSize = 16.sp, modifier = Modifier.weight(1f))
        }
    }
}
