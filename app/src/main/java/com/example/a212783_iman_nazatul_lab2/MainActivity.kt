package com.example.a212783_iman_nazatul_lab2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeVoltMainLayout()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeVoltMainLayout() {
    val boltBlue = Color(0xFF0056D6)
    val boltYellow = Color(0xFFFFD700)

    // --- LAB 2 STATE & TOOLS ---
    var searchInput by remember { mutableStateOf("") }
    var statusText by remember { mutableStateOf("Where to bolt?") }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val focusManager = LocalFocusManager.current

    // Scaffold provides the "host" for the Snackbar (the popup)
    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            // 1. BACKGROUND
            Image(
                painter = painterResource(id = R.drawable.grey_background),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                alpha = 0.12f
            )

            // 2. MAIN CONTENT
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                // HEADER & INTERACTIVE SEARCH
                Column(modifier = Modifier.padding(top = 25.dp, start = 20.dp, end = 20.dp, bottom = 15.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "we", fontSize = 28.sp, color = boltBlue)
                        Text(text = "VOLT", fontSize = 28.sp, fontWeight = FontWeight.Black, color = boltBlue, fontStyle = FontStyle.Italic)
                        Text(text = " ⚡", fontSize = 22.sp)
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // DYNAMIC STATUS TEXT
                    Text(
                        text = statusText,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color.DarkGray,
                        modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
                    )

                    // KEYBOARD-READY SEARCH BAR
                    OutlinedTextField(
                        value = searchInput,
                        onValueChange = { searchInput = it },
                        placeholder = { Text("Search location...", color = Color.Gray) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(30.dp),
                        leadingIcon = { Text("📍", modifier = Modifier.padding(start = 10.dp)) },
                        trailingIcon = {
                            IconButton(onClick = {
                                if (searchInput.isNotEmpty()) {
                                    statusText = "Bolting to $searchInput..."
                                    focusManager.clearFocus() // Closes keyboard on click
                                }
                            }) {
                                Text("🔍", fontSize = 20.sp)
                            }
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Search
                        ),
                        keyboardActions = KeyboardActions(
                            onSearch = {
                                if (searchInput.isNotEmpty()) {
                                    statusText = "Bolting to $searchInput..."
                                    focusManager.clearFocus() // Closes keyboard on Enter
                                }
                            }
                        ),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedBorderColor = boltBlue,
                            unfocusedBorderColor = Color(0xFFEEEEEE)
                        )
                    )
                }

                // 3. CATEGORIES
                CategorySection()

                // 4. POPULAR SECTION (With Interactive Love Buttons + Popups)
                Column(modifier = Modifier.padding(vertical = 25.dp)) {
                    Text(text = "Popular Near You", fontWeight = FontWeight.Bold, fontSize = 22.sp, modifier = Modifier.padding(start = 20.dp, bottom = 15.dp))
                    Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
                        ChargerCard(R.drawable.bolt_station, "Bolt Station 01", "Kajang", "RM 0.80", boltBlue, "BOLT SPEED", boltYellow, "4.9") {
                            scope.launch { snackbarHostState.showSnackbar("Location saved to favorites!") }
                        }
                        Spacer(modifier = Modifier.width(20.dp))
                        ChargerCard(R.drawable.home_ac_charger, "Home Plug", "Bangi", "RM 0.70", boltBlue, "TOP RATED", boltBlue, "5.0") {
                            scope.launch { snackbarHostState.showSnackbar("Location saved to favorites!") }
                        }
                    }
                }

                // 5. ECO SECTION
                Column(modifier = Modifier.padding(top = 10.dp, bottom = 110.dp)) {
                    Text(text = "Eco-Friendly Charging", fontWeight = FontWeight.Bold, fontSize = 22.sp, modifier = Modifier.padding(start = 20.dp, bottom = 15.dp))
                    Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
                        ChargerCard(R.drawable.solar_ev_station, "Solar Base", "Putrajaya", "RM 0.50", boltBlue, "SOLAR", Color(0xFF4CAF50), "4.5") {
                            scope.launch { snackbarHostState.showSnackbar("Location saved to favorites!") }
                        }
                        Spacer(modifier = Modifier.width(20.dp))
                        ChargerCard(R.drawable.eco_friendly_charge, "Green Volt", "Nilai", "RM 0.60", boltBlue, "ECO", Color(0xFF4CAF50), "4.2") {
                            scope.launch { snackbarHostState.showSnackbar("Location saved to favorites!") }
                        }
                    }
                }
            }

            // 6. BOTTOM NAV
            BottomNavBox(boltBlue)
        }
    }
}

@Composable
fun ChargerCard(imgId: Int, name: String, loc: String, price: String, blue: Color, label: String, labelBg: Color, rating: String, onLike: () -> Unit) {
    var isLiked by remember { mutableStateOf(false) }

    Column(modifier = Modifier.width(260.dp)) {
        Box(modifier = Modifier.fillMaxWidth().height(170.dp).clip(RoundedCornerShape(14.dp))) {
            Image(painter = painterResource(id = imgId), contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())

            // OVERLAY: Badge & Heart
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Surface(color = labelBg, shape = RoundedCornerShape(6.dp)) {
                    Text(text = label, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = if(labelBg == Color(0xFFFFD700)) Color.Black else Color.White)
                }

                IconButton(
                    onClick = {
                        isLiked = !isLiked
                        if (isLiked) onLike() // Trigger Snackbar popup
                    },
                    modifier = Modifier.size(26.dp).background(Color.Black.copy(alpha = 0.15f), CircleShape)
                ) {
                    Icon(
                        imageVector = if (isLiked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = null,
                        tint = if (isLiked) Color.Red else Color.White,
                        modifier = Modifier.size(21.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = name, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(text = loc, color = Color.Gray, fontSize = 14.sp)
                Text(text = "$price/kWh", color = blue, fontWeight = FontWeight.Bold)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("⭐", fontSize = 12.sp)
                Text(text = rating, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 4.dp))
            }
        }
    }
}

@Composable
fun CategorySection() {
    Column(modifier = Modifier.fillMaxWidth().padding(top = 10.dp)) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(Color(0xFFE0E0E0)).align(Alignment.BottomCenter))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                CategoryItem("Fast DC", "🚀", true)
                CategoryItem("Home AC", "🏠", false)
                CategoryItem("Solar", "☀️", false)
            }
        }
    }
}

@Composable
fun BottomNavBox(boltBlue: Color) {
    Box(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth().height(90.dp).background(Color(0xFFF9F9F9)).border(0.5.dp, Color.LightGray)) {
            Row(modifier = Modifier.fillMaxSize().padding(bottom = 10.dp), horizontalArrangement = Arrangement.SpaceAround, verticalAlignment = Alignment.CenterVertically) {
                NavItem("Explore", "🔍", boltBlue)
                NavItem("Favourites", "🤍", Color.Gray)
                NavItem("Messages", "💬", Color.Gray)
                NavItem("Profile", "👤", Color.Gray)
            }
        }
    }
}

@Composable
fun CategoryItem(label: String, icon: String, isActive: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = icon, fontSize = 26.sp)
        Text(text = label, fontSize = 14.sp, color = if (isActive) Color.Black else Color.Gray, fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal)
        Spacer(modifier = Modifier.height(12.dp))
        Box(modifier = Modifier.width(55.dp).height(3.dp).background(if (isActive) Color.Black else Color.Transparent))
    }
}

@Composable
fun NavItem(label: String, icon: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = icon, fontSize = 26.sp, color = color)
        Text(text = label, fontSize = 12.sp, color = color)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Preview() {
    WeVoltMainLayout()
}