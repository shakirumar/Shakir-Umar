package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LawyerEntity
import com.example.ui.LawyerViewModel
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LawyerDetailScreen(
    lawyer: LawyerEntity,
    viewModel: LawyerViewModel,
    onBackClicked: () -> Unit,
    onBookingSuccess: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    // Form states
    val days = remember(lawyer) {
        if (!lawyer.availableDays.isNullOrBlank()) {
            lawyer.availableDays.split(",").map { it.trim() }
        } else {
            listOf("Mon, Jun 22", "Tue, Jun 23", "Wed, Jun 24", "Thu, Jun 25", "Fri, Jun 26")
        }
    }
    val times = remember(lawyer) {
        if (!lawyer.availableTimes.isNullOrBlank()) {
            lawyer.availableTimes.split(",").map { it.trim() }
        } else {
            listOf("09:00 AM", "10:30 AM", "01:00 PM", "02:30 PM", "04:00 PM")
        }
    }

    var selectedDate by remember(days) { mutableStateOf(days.firstOrNull() ?: "") }
    var selectedTime by remember(times) { mutableStateOf(times.firstOrNull() ?: "") }
    var userNotes by remember { mutableStateOf("") }
    var isBookingComplete by remember { mutableStateOf(false) }

    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }

    val daysWithCustom = remember(days, selectedDate) {
        if (selectedDate.isNotEmpty() && !days.contains(selectedDate)) {
            days + selectedDate
        } else {
            days
        }
    }

    val timesWithCustom = remember(times, selectedTime) {
        if (selectedTime.isNotEmpty() && !times.contains(selectedTime)) {
            times + selectedTime
        } else {
            times
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(PolishBg)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(bottom = 90.dp) // Leave space for bottom button
        ) {
            // Top App Bar Area (Aligned with the design theme header style)
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color.White,
                tonalElevation = 1.dp,
                shadowElevation = 2.dp
            ) {
                Row(
                    modifier = Modifier
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBackClicked,
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color.White, CircleShape)
                            .border(BorderStroke(1.dp, PolishBorder), CircleShape)
                            .testTag("detail_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Navigate back",
                            tint = PolishNavy
                        )
                    }

                    Text(
                        text = "Counsel Profile",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = PolishNavy,
                        letterSpacing = (-0.3).sp
                    )

                    IconButton(
                        onClick = { viewModel.toggleSaveLawyer(lawyer) },
                        modifier = Modifier
                            .size(40.dp)
                            .background(Color.White, CircleShape)
                            .border(BorderStroke(1.dp, PolishBorder), CircleShape)
                            .testTag("detail_bookmark_button")
                    ) {
                        Icon(
                            imageVector = if (lawyer.isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = "Save status",
                            tint = if (lawyer.isSaved) PolishBlue else PolishTextSecondary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Lawyer Profile Header Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, PolishBorder)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Profile Monogram with exact gradients for rich Professional Polish aesthetics
                    val gradients = listOf(
                        listOf(Color(0xFF94A3B8), Color(0xFF475569)), // Slate
                        listOf(Color(0xFF818CF8), Color(0xFF4F46E5)), // Indigo
                        listOf(Color(0xFFF472B6), Color(0xFFDB2777)), // Rose
                        listOf(Color(0xFF34D399), Color(0xFF059669)), // Emerald
                        listOf(Color(0xFF60A5FA), Color(0xFF2563EB))  // Blue
                    )
                    val gradientIndex = (lawyer.name.hashCode() % gradients.size + gradients.size) % gradients.size
                    val gradientColors = gradients[gradientIndex]

                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(Brush.linearGradient(gradientColors)),
                        contentAlignment = Alignment.Center
                    ) {
                        val initials = lawyer.name.split(" ").map { it.firstOrNull() ?: "" }.joinToString("")
                        Text(
                            text = initials.uppercase(),
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White,
                            letterSpacing = 1.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = lawyer.name,
                            fontSize = 21.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishTextDark,
                            letterSpacing = (-0.5).sp
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = "Verified status indicator",
                            tint = LeafGreen,
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    Text(
                        text = lawyer.specialty.uppercase(),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PolishBlue,
                        letterSpacing = 1.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // Stats indicators inside elegant inner card matching design instructions
                    Card(
                        colors = CardDefaults.cardColors(containerColor = PolishLightGray),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 14.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "EXPERIENCE",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishTextSecondary,
                                    letterSpacing = 0.5.sp
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "${lawyer.experienceYears} Years",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishTextDark
                                )
                            }
                            VerticalDivider(
                                modifier = Modifier.height(26.dp),
                                color = PolishBorder,
                                thickness = 1.dp
                            )
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "HOURLY FEE",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishTextSecondary,
                                    letterSpacing = 0.5.sp
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "$${lawyer.fees.toInt()} / hr",
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishNavy
                                )
                            }
                            VerticalDivider(
                                modifier = Modifier.height(26.dp),
                                color = PolishBorder,
                                thickness = 1.dp
                            )
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "RATING",
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishTextSecondary,
                                    letterSpacing = 0.5.sp
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Star,
                                        contentDescription = "Rating Stars",
                                        tint = StarGold,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Spacer(modifier = Modifier.width(3.dp))
                                    Text(
                                        text = "${lawyer.rating}",
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PolishTextDark
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // About, Phone, Location Contacts Column
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, PolishBorder)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "Professional Biography",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = PolishNavy,
                        letterSpacing = (-0.3).sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = lawyer.bio,
                        fontSize = 13.sp,
                        color = PolishTextSecondary,
                        lineHeight = 20.sp
                    )

                    Spacer(modifier = Modifier.height(18.dp))
                    HorizontalDivider(color = PolishBorder, thickness = 1.dp)
                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(PolishBlueContainer, RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = "Office Location",
                                tint = PolishNavy,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text(
                                text = "Office Address",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = PolishTextSecondary
                            )
                            Text(
                                text = lawyer.location + ", City Center Offices",
                                fontSize = 13.sp,
                                color = PolishTextDark,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(PolishBlueContainer, RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Phone,
                                contentDescription = "Phone Line",
                                tint = PolishNavy,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text(
                                text = "Direct Callback Line",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = PolishTextSecondary
                            )
                            Text(
                                text = lawyer.phone,
                                fontSize = 13.sp,
                                color = PolishTextDark,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .background(PolishBlueContainer, RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Email,
                                contentDescription = "Email address",
                                tint = PolishNavy,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column {
                            Text(
                                text = "Secure Digital Email",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = PolishTextSecondary
                            )
                            Text(
                                text = lawyer.email,
                                fontSize = 13.sp,
                                color = PolishTextDark,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Real-time Booking / Consultation scheduler
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, PolishBorder)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "Schedule Consultation",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = PolishNavy,
                        letterSpacing = (-0.3).sp
                    )
                    Text(
                        text = "Select a convenient time slot below for a secure virtual Zoom briefing.",
                        fontSize = 11.sp,
                        color = PolishTextSecondary,
                        modifier = Modifier.padding(bottom = 14.dp)
                    )

                    // 1. Date Selection
                    Text(
                        text = "Available Days",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PolishTextDark,
                        letterSpacing = 0.5.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(daysWithCustom) { day ->
                            val isChosen = day == selectedDate
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(
                                        if (isChosen) PolishBlue else PolishLightGray
                                    )
                                    .clickable { selectedDate = day }
                                    .border(
                                        BorderStroke(1.dp, if (isChosen) PolishBlue else Color.Transparent),
                                        RoundedCornerShape(12.dp)
                                    )
                                    .padding(horizontal = 14.dp, vertical = 10.dp)
                                    .testTag("day_chip_${day.replace(", ", "_").replace(" ", "_").lowercase()}")
                            ) {
                                Text(
                                    text = day,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isChosen) Color.White else PolishTextSecondary
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Or choose a custom consultation date:",
                            style = MaterialTheme.typography.bodySmall,
                            color = PolishTextSecondary
                        )
                        Button(
                            onClick = { showDatePicker = true },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PolishLightGray,
                                contentColor = PolishNavy
                            ),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier.height(32.dp).testTag("select_custom_date_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.CalendarToday,
                                contentDescription = "Pick custom date",
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Custom...", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // 2. Time Selection
                    Text(
                        text = "Available Hours",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PolishTextDark,
                        letterSpacing = 0.5.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(timesWithCustom) { time ->
                            val isChosen = time == selectedTime
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(
                                        if (isChosen) PolishBlue else PolishLightGray
                                    )
                                    .clickable { selectedTime = time }
                                    .border(
                                        BorderStroke(1.dp, if (isChosen) PolishBlue else Color.Transparent),
                                        RoundedCornerShape(12.dp)
                                    )
                                    .padding(horizontal = 14.dp, vertical = 10.dp)
                                    .testTag("time_chip_${time.replace(":", "_").replace(" ", "_").lowercase()}")
                            ) {
                                Text(
                                    text = time,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isChosen) Color.White else PolishTextSecondary
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Or specify a custom time block:",
                            style = MaterialTheme.typography.bodySmall,
                            color = PolishTextSecondary
                        )
                        Button(
                            onClick = { showTimePicker = true },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = PolishLightGray,
                                contentColor = PolishNavy
                            ),
                            shape = RoundedCornerShape(10.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                            modifier = Modifier.height(32.dp).testTag("select_custom_time_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Schedule,
                                contentDescription = "Pick custom time",
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Custom...", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    // 3. User Brief Notes
                    Text(
                        text = "Case Details & Brief (Optional)",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PolishTextDark,
                        letterSpacing = 0.5.sp,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    OutlinedTextField(
                        value = userNotes,
                        onValueChange = { userNotes = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp)
                            .background(PolishLightGray, RoundedCornerShape(14.dp))
                            .testTag("consultation_brief_input"),
                        placeholder = { 
                            Text(
                                "Describe your issue, e.g. custody planning, tax optimization, or commercial dispute...",
                                fontSize = 12.sp,
                                color = PolishTextSecondary
                            ) 
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = PolishBlue,
                            unfocusedBorderColor = PolishBorder,
                            focusedTextColor = PolishTextDark,
                            unfocusedTextColor = PolishTextDark
                        ),
                        shape = RoundedCornerShape(14.dp)
                    )
                }
            }
        }

        // Action Booking bar anchored/pinned to bottom with premium styled surface
        Surface(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth(),
            tonalElevation = 6.dp,
            shadowElevation = 10.dp,
            color = Color.White
        ) {
            Column {
                HorizontalDivider(color = PolishBorder, thickness = 1.dp)
                Row(
                    modifier = Modifier
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .padding(horizontal = 20.dp, vertical = 14.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "TOTAL FEE DUE",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = PolishTextSecondary,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "$${lawyer.fees.toInt()} (Session)",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = PolishNavy
                        )
                    }

                    Button(
                        onClick = {
                            val notesToUse = userNotes.ifBlank { "No initial case description files added." }
                            viewModel.bookConsultation(
                                lawyerId = lawyer.id,
                                lawyerName = lawyer.name,
                                lawyerSpecialty = lawyer.specialty,
                                date = selectedDate,
                                time = selectedTime,
                                notes = notesToUse,
                                fee = lawyer.fees
                            )
                            isBookingComplete = true
                        },
                        modifier = Modifier
                            .width(180.dp)
                            .height(48.dp)
                            .testTag("book_consultation_button"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = PolishBlue,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CalendarToday,
                            contentDescription = "Calendar slot",
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Book Session",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Elegant success confirmation dialog overlay
        AnimatedVisibility(
            visible = isBookingComplete,
            enter = fadeIn() + expandIn(),
            exit = fadeOut() + shrinkOut()
        ) {
            AlertDialog(
                onDismissRequest = {
                    isBookingComplete = false
                    onBookingSuccess()
                },
                confirmButton = {
                    Button(
                        onClick = {
                            isBookingComplete = false
                            onBookingSuccess() // return to dashboards
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = PolishBlue),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("dismiss_success_dialog_button")
                    ) {
                        Text("View Bookings", fontWeight = FontWeight.Bold)
                    }
                },
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Success",
                            tint = LeafGreen,
                            modifier = Modifier.size(28.dp)
                        )
                        Text(
                            text = "Consultation Reserved!",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishNavy
                        )
                    }
                },
                text = {
                    Column {
                        Text(
                            text = "Your legal briefing has been lock-secured with ${lawyer.name}.",
                            fontSize = 13.sp,
                            color = PolishTextSecondary,
                            lineHeight = 18.sp
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Card(
                            colors = CardDefaults.cardColors(containerColor = PolishLightGray),
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, PolishBorder)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(text = "📅 Date:", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = PolishTextSecondary)
                                    Text(text = selectedDate, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = PolishTextDark)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(text = "⏰ Time:", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = PolishTextSecondary)
                                    Text(text = selectedTime, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = PolishTextDark)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(text = "💼 Practice:", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = PolishTextSecondary)
                                    Text(text = lawyer.specialty, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = PolishTextDark)
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(text = "💵 Fee:", fontSize = 12.sp, fontWeight = FontWeight.SemiBold, color = PolishTextSecondary)
                                    Text(text = "$${lawyer.fees.toInt()} (Zoom)", fontSize = 12.sp, fontWeight = FontWeight.ExtraBold, color = PolishNavy)
                                }
                            }
                        }
                    }
                },
                shape = RoundedCornerShape(24.dp),
                containerColor = Color.White
            )
        }

        val datePickerState = rememberDatePickerState()
        if (showDatePicker) {
            DatePickerDialog(
                onDismissRequest = { showDatePicker = false },
                confirmButton = {
                    TextButton(
                        onClick = {
                            val selectedMillis = datePickerState.selectedDateMillis
                            if (selectedMillis != null) {
                                val sdf = java.text.SimpleDateFormat("EEE, MMM dd", java.util.Locale.getDefault())
                                val dateStr = sdf.format(java.util.Date(selectedMillis))
                                selectedDate = dateStr
                            }
                            showDatePicker = false
                        },
                        modifier = Modifier.testTag("date_picker_confirm")
                    ) {
                        Text("OK", fontWeight = FontWeight.Bold, color = PolishBlue)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDatePicker = false }) {
                        Text("Cancel", color = PolishTextSecondary)
                    }
                }
            ) {
                DatePicker(state = datePickerState)
            }
        }

        if (showTimePicker) {
            var tempHour by remember { mutableStateOf("09") }
            var tempMinute by remember { mutableStateOf("00") }
            var tempAmpm by remember { mutableStateOf("AM") }

            AlertDialog(
                onDismissRequest = { showTimePicker = false },
                confirmButton = {
                    Button(
                        onClick = {
                            selectedTime = "$tempHour:$tempMinute $tempAmpm"
                            showTimePicker = false
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = PolishBlue),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.testTag("time_picker_confirm")
                    ) {
                        Text("Select Time", fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showTimePicker = false }) {
                        Text("Cancel", color = PolishTextSecondary)
                    }
                },
                title = {
                    Text("Select Consultation Time", style = MaterialTheme.typography.titleMedium, color = PolishNavy)
                },
                text = {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                    ) {
                        Text(
                            text = "Choose your preferred hour and minute slot:",
                            style = MaterialTheme.typography.bodySmall,
                            color = PolishTextSecondary
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            // Hour Selector
                            Box(modifier = Modifier.weight(1f)) {
                                var expandedHour by remember { mutableStateOf(false) }
                                ExposedDropdownMenuBox(
                                    expanded = expandedHour,
                                    onExpandedChange = { expandedHour = !expandedHour }
                                ) {
                                    OutlinedTextField(
                                        value = tempHour,
                                        onValueChange = {},
                                        readOnly = true,
                                        label = { Text("Hour") },
                                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedHour) },
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedBorderColor = PolishBlue,
                                            unfocusedBorderColor = PolishBorder
                                        ),
                                        modifier = Modifier.menuAnchor()
                                    )
                                    ExposedDropdownMenu(
                                        expanded = expandedHour,
                                        onDismissRequest = { expandedHour = false }
                                    ) {
                                        (1..12).forEach { h ->
                                            val hStr = h.toString().padStart(2, '0')
                                            DropdownMenuItem(
                                                text = { Text(hStr) },
                                                onClick = {
                                                    tempHour = hStr
                                                    expandedHour = false
                                                }
                                            )
                                        }
                                    }
                                }
                            }

                            // Minute Selector
                            Box(modifier = Modifier.weight(1f)) {
                                var expandedMin by remember { mutableStateOf(false) }
                                ExposedDropdownMenuBox(
                                    expanded = expandedMin,
                                    onExpandedChange = { expandedMin = !expandedMin }
                                ) {
                                    OutlinedTextField(
                                        value = tempMinute,
                                        onValueChange = {},
                                        readOnly = true,
                                        label = { Text("Min") },
                                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedMin) },
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedBorderColor = PolishBlue,
                                            unfocusedBorderColor = PolishBorder
                                        ),
                                        modifier = Modifier.menuAnchor()
                                    )
                                    ExposedDropdownMenu(
                                        expanded = expandedMin,
                                        onDismissRequest = { expandedMin = false }
                                    ) {
                                        listOf("00", "15", "30", "45").forEach { m ->
                                            DropdownMenuItem(
                                                text = { Text(m) },
                                                onClick = {
                                                    tempMinute = m
                                                    expandedMin = false
                                                }
                                            )
                                        }
                                    }
                                }
                            }

                            // AM/PM Selector
                            Box(modifier = Modifier.weight(1f)) {
                                var expandedAmPm by remember { mutableStateOf(false) }
                                ExposedDropdownMenuBox(
                                    expanded = expandedAmPm,
                                    onExpandedChange = { expandedAmPm = !expandedAmPm }
                                ) {
                                    OutlinedTextField(
                                        value = tempAmpm,
                                        onValueChange = {},
                                        readOnly = true,
                                        label = { Text("AM/PM") },
                                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedAmPm) },
                                        colors = OutlinedTextFieldDefaults.colors(
                                            focusedBorderColor = PolishBlue,
                                            unfocusedBorderColor = PolishBorder
                                        ),
                                        modifier = Modifier.menuAnchor()
                                    )
                                    ExposedDropdownMenu(
                                        expanded = expandedAmPm,
                                        onDismissRequest = { expandedAmPm = false }
                                    ) {
                                        listOf("AM", "PM").forEach { ap ->
                                            DropdownMenuItem(
                                                text = { Text(ap) },
                                                onClick = {
                                                    tempAmpm = ap
                                                    expandedAmPm = false
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                },
                shape = RoundedCornerShape(24.dp),
                containerColor = Color.White
            )
        }
    }
}
