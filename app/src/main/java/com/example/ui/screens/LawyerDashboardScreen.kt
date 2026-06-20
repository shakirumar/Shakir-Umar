package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ConsultationEntity
import com.example.data.LawyerEntity
import com.example.ui.LawyerViewModel
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LawyerDashboardScreen(
    viewModel: LawyerViewModel,
    onBackToUserView: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lawyers by viewModel.allLawyers.collectAsState()
    val consultations by viewModel.allConsultations.collectAsState()

    var loggedInLawyerId by remember { mutableStateOf<Int?>(null) }
    var emailInput by remember { mutableStateOf("") }
    var loginErrorMsg by remember { mutableStateOf("") }

    val activeLawyer = lawyers.find { it.id == loggedInLawyerId }
    val context = LocalContext.current

    if (activeLawyer == null) {
        // --- LAWYER PORTAL LOGIN ---
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(PolishBg)
                .statusBarsPadding(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Top Go Back Button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Start
                ) {
                    TextButton(
                        onClick = onBackToUserView,
                        colors = ButtonDefaults.textButtonColors(contentColor = PolishBlue)
                    ) {
                        Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Return", modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("User Portal", fontWeight = FontWeight.Bold, fontSize = 13.sp)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Custom Graphic Icon
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(PolishBlueContainer, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.BusinessCenter,
                        contentDescription = "Lawyer Portfolio lock graphic",
                        tint = PolishNavy,
                        modifier = Modifier.size(44.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Professional Counsel Portal",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = PolishNavy,
                    letterSpacing = (-0.5).sp,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Secure sync portal for legal consultants to curate schedules and review calendar briefs.",
                    fontSize = 12.sp,
                    color = PolishTextSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
                )

                // Login card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("lawyer_login_card"),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, PolishBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = "Professional Profile Email",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishTextDark,
                            letterSpacing = 0.5.sp
                        )

                        OutlinedTextField(
                            value = emailInput,
                            onValueChange = { 
                                emailInput = it
                                loginErrorMsg = ""
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("lawyer_email_input"),
                            placeholder = { Text("e.g. m.sterling@sterlingdefense.com", fontSize = 13.sp, color = PolishTextSecondary) },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PolishBlue,
                                unfocusedBorderColor = PolishBorder,
                                focusedContainerColor = PolishBg,
                                unfocusedContainerColor = PolishBg
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )

                        if (loginErrorMsg.isNotEmpty()) {
                            Text(
                                text = loginErrorMsg,
                                color = ErrorRed,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Button(
                            onClick = {
                                if (emailInput.isBlank()) {
                                    loginErrorMsg = "Please enter your professional electronic mail address."
                                    return@Button
                                }
                                val lawyerMatch = lawyers.find { it.email.trim().lowercase() == emailInput.trim().lowercase() }
                                if (lawyerMatch != null) {
                                    loggedInLawyerId = lawyerMatch.id
                                    Toast.makeText(context, "Welcome counselor, ${lawyerMatch.name}", Toast.LENGTH_SHORT).show()
                                } else {
                                    loginErrorMsg = "No enrolled advocate matches this email address. Please consult system archives."
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("lawyer_login_submit"),
                            colors = ButtonDefaults.buttonColors(containerColor = PolishNavy),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(imageVector = Icons.Default.VpnKey, contentDescription = "Enter portal")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Open Counsel Portal", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // --- QUICK TESTING AREA (PRESET CLICKS) ---
                Text(
                    text = "🔒 Quick Access Presets (Rapid Testing)",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = PolishNavy,
                    modifier = Modifier.align(Alignment.Start)
                )
                Spacer(modifier = Modifier.height(8.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = PolishBlueContainer.copy(alpha = 0.3f)),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, PolishBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp)
                    ) {
                        Text(
                            text = "Standard demo accounts are cataloged below. Click any card to log in instantly as that advocate:",
                            fontSize = 11.sp,
                            color = PolishTextSecondary,
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        if (lawyers.isEmpty()) {
                            Text("No advocates loaded. Please return to User UI or wait for initialization.", fontSize = 11.sp, color = PolishTextSecondary)
                        } else {
                            LazyRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                items(lawyers) { prepopulatedLawyer ->
                                    Card(
                                        modifier = Modifier
                                            .width(160.dp)
                                            .clickable {
                                                emailInput = prepopulatedLawyer.email
                                                loggedInLawyerId = prepopulatedLawyer.id
                                                Toast.makeText(context, "Logged in as ${prepopulatedLawyer.name}", Toast.LENGTH_SHORT).show()
                                            },
                                        colors = CardDefaults.cardColors(containerColor = Color.White),
                                        shape = RoundedCornerShape(12.dp),
                                        border = BorderStroke(1.dp, PolishBorder)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(10.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(34.dp)
                                                    .clip(CircleShape)
                                                    .background(PolishNavy),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = prepopulatedLawyer.name.split(" ").map { it.firstOrNull() ?: "" }.joinToString("").uppercase(),
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Color.White
                                                )
                                            }
                                            Spacer(modifier = Modifier.height(6.dp))
                                            Text(
                                                text = prepopulatedLawyer.name,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = PolishTextDark,
                                                textAlign = TextAlign.Center,
                                                maxLines = 1
                                            )
                                            Text(
                                                text = prepopulatedLawyer.specialty,
                                                fontSize = 9.sp,
                                                color = PolishBlue,
                                                fontWeight = FontWeight.SemiBold,
                                                textAlign = TextAlign.Center,
                                                maxLines = 1
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    } else {
        // --- SECURE AUTHORIZED LAWYER DASHBOARD ---
        var lawyerTab by remember { mutableStateOf(LawyerTabSelection.Briefings) }

        // Local state copies of fields to edit
        var stateFees by remember(activeLawyer) { mutableStateOf(activeLawyer.fees.toString()) }
        var stateBio by remember(activeLawyer) { mutableStateOf(activeLawyer.bio) }
        var statePhone by remember(activeLawyer) { mutableStateOf(activeLawyer.phone) }
        var stateEmail by remember(activeLawyer) { mutableStateOf(activeLawyer.email) }
        var stateLocation by remember(activeLawyer) { mutableStateOf(activeLawyer.location) }
        var stateDays by remember(activeLawyer) { mutableStateOf(activeLawyer.availableDays ?: "") }
        var stateTimes by remember(activeLawyer) { mutableStateOf(activeLawyer.availableTimes ?: "") }

        Scaffold(
            topBar = {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.White,
                    shadowElevation = 4.dp,
                    tonalElevation = 2.dp
                ) {
                    Column(
                        modifier = Modifier
                            .statusBarsPadding()
                            .padding(horizontal = 16.dp, vertical = 14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .background(PolishBlue, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(imageVector = Icons.Default.Badge, contentDescription = "Lawyer Emblem", tint = Color.White, modifier = Modifier.size(18.dp))
                                }
                                Column {
                                    Text(
                                        text = activeLawyer.name,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = PolishNavy
                                    )
                                    Text(
                                        text = "${activeLawyer.specialty} • Counselor Hub",
                                        fontSize = 10.sp,
                                        color = PolishTextSecondary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(
                                    onClick = onBackToUserView,
                                    colors = ButtonDefaults.buttonColors(containerColor = PolishBlueContainer, contentColor = PolishNavy),
                                    shape = RoundedCornerShape(10.dp),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                    modifier = Modifier.height(34.dp)
                                ) {
                                    Icon(imageVector = Icons.Default.Launch, contentDescription = "Close session", modifier = Modifier.size(12.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Client App", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }

                                IconButton(
                                    onClick = {
                                        loggedInLawyerId = null
                                        emailInput = ""
                                    },
                                    modifier = Modifier
                                        .size(34.dp)
                                        .background(PolishLightGray, CircleShape)
                                ) {
                                    Icon(imageVector = Icons.Default.Logout, contentDescription = "Disconnect session", tint = ErrorRed, modifier = Modifier.size(16.dp))
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Custom Tab Layout
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            val counselorConsults = consultations.filter { it.lawyerId == activeLawyer.id && it.status != "Cancelled" }
                            
                            LawyerTabButton(
                                text = "Briefings (${counselorConsults.size})",
                                icon = Icons.Default.Assignment,
                                isChosen = lawyerTab == LawyerTabSelection.Briefings,
                                onClick = { lawyerTab = LawyerTabSelection.Briefings },
                                modifier = Modifier.weight(1.1f)
                            )
                            LawyerTabButton(
                                text = "Cal Sync",
                                icon = Icons.Default.CalendarMonth,
                                isChosen = lawyerTab == LawyerTabSelection.Availability,
                                onClick = { lawyerTab = LawyerTabSelection.Availability },
                                modifier = Modifier.weight(0.9f)
                            )
                            LawyerTabButton(
                                text = "Profile Specs",
                                icon = Icons.Default.ContactPage,
                                isChosen = lawyerTab == LawyerTabSelection.Profile,
                                onClick = { lawyerTab = LawyerTabSelection.Profile },
                                modifier = Modifier.weight(1.1f)
                            )
                            LawyerTabButton(
                                text = "KPI Stats",
                                icon = Icons.Default.Leaderboard,
                                isChosen = lawyerTab == LawyerTabSelection.Analytics,
                                onClick = { lawyerTab = LawyerTabSelection.Analytics },
                                modifier = Modifier.weight(0.9f)
                            )
                        }
                    }
                }
            },
            modifier = modifier.fillMaxSize(),
            containerColor = PolishBg
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                val counselorConsults = consultations.filter { it.lawyerId == activeLawyer.id }

                when (lawyerTab) {
                    LawyerTabSelection.Briefings -> {
                        // CONSULTATION BRIEFINGS FOR THIS LAWYER
                        BriefingsTabContent(
                            consults = counselorConsults,
                            onStatusChange = { brief, newStatus ->
                                val modifiedConsult = brief.copy(status = newStatus)
                                viewModel.confirmConsultation(modifiedConsult.id)
                                if (newStatus == "Cancelled") {
                                    viewModel.cancelConsultation(modifiedConsult.id)
                                }
                                Toast.makeText(context, "Consultation updated to $newStatus.", Toast.LENGTH_SHORT).show()
                            }
                        )
                    }
                    LawyerTabSelection.Availability -> {
                        // CALENDAR SYNC SETUP
                        AvailabilityTabContent(
                            initialDays = stateDays,
                            initialTimes = stateTimes,
                            onDaysChange = { stateDays = it },
                            onTimesChange = { stateTimes = it },
                            onSave = {
                                val updatedLawyer = activeLawyer.copy(
                                    availableDays = stateDays,
                                    availableTimes = stateTimes
                                )
                                viewModel.addLawyer(
                                    name = updatedLawyer.name,
                                    specialty = updatedLawyer.specialty,
                                    fees = updatedLawyer.fees,
                                    rating = updatedLawyer.rating,
                                    experienceYears = updatedLawyer.experienceYears,
                                    location = updatedLawyer.location,
                                    bio = updatedLawyer.bio,
                                    phone = updatedLawyer.phone,
                                    email = updatedLawyer.email,
                                    availableDays = stateDays,
                                    availableTimes = stateTimes
                                )
                                Toast.makeText(context, "Availability records synchronized.", Toast.LENGTH_SHORT).show()
                            }
                        )
                    }
                    LawyerTabSelection.Profile -> {
                        // EDIT PROFILE DETAILS
                        ProfileTabContent(
                            fee = stateFees,
                            bio = stateBio,
                            phone = statePhone,
                            email = stateEmail,
                            location = stateLocation,
                            onFeeChange = { stateFees = it },
                            onBioChange = { stateBio = it },
                            onPhoneChange = { statePhone = it },
                            onEmailChange = { stateEmail = it },
                            onLocationChange = { stateLocation = it },
                            onSave = {
                                val parsedFee = stateFees.toDoubleOrNull() ?: activeLawyer.fees
                                val updatedLawyer = activeLawyer.copy(
                                    fees = parsedFee,
                                    bio = stateBio,
                                    phone = statePhone,
                                    email = stateEmail,
                                    location = stateLocation
                                )
                                viewModel.addLawyer(
                                    name = updatedLawyer.name,
                                    specialty = updatedLawyer.specialty,
                                    fees = parsedFee,
                                    rating = updatedLawyer.rating,
                                    experienceYears = updatedLawyer.experienceYears,
                                    location = stateLocation,
                                    bio = stateBio,
                                    phone = statePhone,
                                    email = stateEmail,
                                    availableDays = updatedLawyer.availableDays ?: "",
                                    availableTimes = updatedLawyer.availableTimes ?: ""
                                )
                                Toast.makeText(context, "Profile specifications updated successfully.", Toast.LENGTH_SHORT).show()
                            }
                        )
                    }
                    LawyerTabSelection.Analytics -> {
                        // VIEW KPIS FOR THIS LAWYER
                        AnalyticsTabContent(
                            consults = counselorConsults,
                            lawyer = activeLawyer
                        )
                    }
                }
            }
        }
    }
}

enum class LawyerTabSelection {
    Briefings, Availability, Profile, Analytics
}

@Composable
fun LawyerTabButton(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isChosen: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(if (isChosen) PolishBlue else PolishLightGray)
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp, horizontal = 2.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isChosen) Color.White else PolishTextSecondary,
                modifier = Modifier.size(11.dp)
            )
            Spacer(modifier = Modifier.width(3.dp))
            Text(
                text = text,
                color = if (isChosen) Color.White else PolishTextSecondary,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// 1. BRIEFINGS QUEUE (CONSULTATIONS)
@Composable
fun BriefingsTabContent(
    consults: List<ConsultationEntity>,
    onStatusChange: (ConsultationEntity, String) -> Unit
) {
    val activeConsults = consults.filter { it.status != "Cancelled" }

    if (activeConsults.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)) {
                Icon(imageVector = Icons.Default.MarkunreadMailbox, contentDescription = "Inbox empty", tint = PolishTextSecondary, modifier = Modifier.size(54.dp))
                Spacer(modifier = Modifier.height(10.dp))
                Text("Your Diary has No Bookings", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = PolishNavy)
                Text("Initial brief bookings scheduled by clients will automatically show up here.", fontSize = 12.sp, color = PolishTextSecondary, textAlign = TextAlign.Center)
            }
        }
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(
                    text = "Client Scheduled Consultations Queue",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = PolishNavy,
                    modifier = Modifier.padding(bottom = 2.dp)
                )
            }

            items(activeConsults, key = { it.id }) { brief ->
                Card(
                    modifier = Modifier.fillMaxWidth().testTag("lawyer_brief_card_${brief.id}"),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, PolishBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .background(PolishNavy, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(imageVector = Icons.Default.Person, contentDescription = "Client avatar", tint = Color.White, modifier = Modifier.size(16.dp))
                                }
                                Column {
                                    Text(text = "Client: Anonymous User", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = PolishTextDark)
                                    Text(text = "Security verified brief", fontSize = 10.sp, color = LeafGreen, fontWeight = FontWeight.SemiBold)
                                }
                            }

                            // Status Chip
                            val isConfirmed = brief.status == "Confirmed"
                            Box(
                                modifier = Modifier
                                    .background(if (isConfirmed) LeafGreenBg else PolishBlueContainer, RoundedCornerShape(6.dp))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = brief.status.uppercase(),
                                    fontSize = 9.sp,
                                    color = if (isConfirmed) LeafGreen else PolishNavy,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider(color = PolishBorder, thickness = 1.dp)
                        Spacer(modifier = Modifier.height(12.dp))

                        // Briefing Specs Table
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(imageVector = Icons.Default.Event, contentDescription = null, tint = PolishTextSecondary, modifier = Modifier.size(13.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(text = brief.appointmentDate, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = PolishTextDark)
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(imageVector = Icons.Default.Schedule, contentDescription = null, tint = PolishTextSecondary, modifier = Modifier.size(13.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(text = brief.appointmentTime, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = PolishTextDark)
                                }
                            }

                            Column(horizontalAlignment = Alignment.End) {
                                Text(text = "EARNING", fontSize = 9.sp, color = PolishTextSecondary, fontWeight = FontWeight.SemiBold)
                                Text(text = "$${brief.feePaid.toInt()}", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = PolishNavy)
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Case Note Card
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(PolishBg, RoundedCornerShape(10.dp))
                                .padding(12.dp)
                        ) {
                            Column {
                                Text(
                                    text = "CLIENT CASE OVERVIEW NOTE:",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = PolishTextSecondary
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = brief.notes.ifBlank { "No briefing description specified by client." },
                                    fontSize = 11.sp,
                                    color = PolishTextDark,
                                    lineHeight = 15.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Actions for Brief list
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            if (brief.status != "Confirmed") {
                                Button(
                                    onClick = { onStatusChange(brief, "Confirmed") },
                                    colors = ButtonDefaults.buttonColors(containerColor = LeafGreen),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.weight(1f).height(38.dp)
                                ) {
                                    Icon(imageVector = Icons.Default.Done, contentDescription = "Accept", modifier = Modifier.size(14.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Accept Briefing", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }

                            Button(
                                onClick = { onStatusChange(brief, "Cancelled") },
                                colors = ButtonDefaults.buttonColors(containerColor = PolishLightGray, contentColor = ErrorRed),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f).height(38.dp)
                            ) {
                                Icon(imageVector = Icons.Default.DeleteOutline, contentDescription = "Decline", modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Dismiss / Cancel", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

// 2. AVAILABILITY SYNC EDITOR
@Composable
fun AvailabilityTabContent(
    initialDays: String,
    initialTimes: String,
    onDaysChange: (String) -> Unit,
    onTimesChange: (String) -> Unit,
    onSave: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Availability Synchronization",
            fontSize = 14.sp,
            fontWeight = FontWeight.ExtraBold,
            color = PolishNavy
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, PolishBorder)
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Text(
                    text = "Calendar Sync Options",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PolishNavy
                )

                Text(
                    text = "Specify which days you are available for client consultations. Clients will select directly from these configurations in their app view.",
                    fontSize = 11.sp,
                    color = PolishTextSecondary,
                    lineHeight = 15.sp
                )

                // Quick selector Days
                OutlinedTextField(
                    value = initialDays,
                    onValueChange = onDaysChange,
                    label = { Text("Available Days (comma separated)") },
                    placeholder = { Text("Mon, Jun 22, Wed, Jun 24, Fri, Jun 26") },
                    modifier = Modifier.fillMaxWidth().testTag("lawyer_edit_days"),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Specify scheduled consultation hour blocks. Separate multi-blocks using commas (e.g. 09:00 AM, 11:30 AM).",
                    fontSize = 11.sp,
                    color = PolishTextSecondary,
                    lineHeight = 15.sp
                )

                // Quick selector Times
                OutlinedTextField(
                    value = initialTimes,
                    onValueChange = onTimesChange,
                    label = { Text("Available Times (comma separated)") },
                    placeholder = { Text("09:00 AM, 11:30 AM, 02:00 PM, 04:30 PM") },
                    modifier = Modifier.fillMaxWidth().testTag("lawyer_edit_times"),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = onSave,
                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("lawyer_save_availability_button"),
                    colors = ButtonDefaults.buttonColors(containerColor = PolishBlue),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(imageVector = Icons.Default.CloudSync, contentDescription = "Sync settings")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Apply & Synchronize Online", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }
    }
}

// 3. EDIT PROFILE CONTENT
@Composable
fun ProfileTabContent(
    fee: String,
    bio: String,
    phone: String,
    email: String,
    location: String,
    onFeeChange: (String) -> Unit,
    onBioChange: (String) -> Unit,
    onPhoneChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onLocationChange: (String) -> Unit,
    onSave: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Profile Configuration specs",
            fontSize = 14.sp,
            fontWeight = FontWeight.ExtraBold,
            color = PolishNavy
        )

        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, PolishBorder)
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                
                // Hourly Fee
                OutlinedTextField(
                    value = fee,
                    onValueChange = onFeeChange,
                    label = { Text("Hourly Consultant Fee ($)") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                )

                // Phone
                OutlinedTextField(
                    value = phone,
                    onValueChange = onPhoneChange,
                    label = { Text("Profile Phone") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                )

                // Email
                OutlinedTextField(
                    value = email,
                    onValueChange = onEmailChange,
                    label = { Text("Profile Contact Email") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                )

                // Location Office
                OutlinedTextField(
                    value = location,
                    onValueChange = onLocationChange,
                    label = { Text("Office Suite Address Location") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                )

                // Biography Description
                OutlinedTextField(
                    value = bio,
                    onValueChange = onBioChange,
                    label = { Text("Professional Biography Description") },
                    modifier = Modifier.fillMaxWidth().height(100.dp),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = onSave,
                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("lawyer_save_profile_button"),
                    colors = ButtonDefaults.buttonColors(containerColor = PolishBlue),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(imageVector = Icons.Default.Save, contentDescription = "Commit changes")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Apply Curation Changes", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }
    }
}

// 4. ANALYTICS KPI VIEW
@Composable
fun AnalyticsTabContent(
    consults: List<ConsultationEntity>,
    lawyer: LawyerEntity
) {
    val confirmedBriefs = consults.filter { it.status == "Confirmed" }
    val totalRevenue = confirmedBriefs.sumOf { it.feePaid }
    val ratingValue = lawyer.rating

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Counsel KPI Suite",
            fontSize = 14.sp,
            fontWeight = FontWeight.ExtraBold,
            color = PolishNavy
        )

        // KPI Card Row 1
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            KpiMetricBox(
                title = "Total Projected Revenue",
                value = "$${totalRevenue.toInt()}",
                subtitle = "${confirmedBriefs.size} Confirmed briefing consultations",
                icon = Icons.Default.MonetizationOn,
                modifier = Modifier.weight(1f)
            )

            KpiMetricBox(
                title = "Client Satisfaction",
                value = "$ratingValue ★",
                subtitle = "Across ${lawyer.reviewCount} total reviews in app",
                icon = Icons.Default.Star,
                modifier = Modifier.weight(1f)
            )
        }

        // KPI Card Row 2
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            KpiMetricBox(
                title = "Active Sessions",
                value = "${consults.filter { it.status != "Cancelled" }.size} Briefs",
                subtitle = "Includes pending and accepted",
                icon = Icons.Default.TrendingUp,
                modifier = Modifier.weight(1f)
            )

            KpiMetricBox(
                title = "Experience Benchmark",
                value = "${lawyer.experienceYears} Years",
                subtitle = "Verified professional history",
                icon = Icons.Default.VerifiedUser,
                modifier = Modifier.weight(1f)
            )
        }

        // Graphical simulation / Information Block
        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, PolishBorder)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Advocate Network Health Rating",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = PolishNavy
                )

                Text(
                    text = "Your counselor profile is healthy and highly active. You are matching 95% of incoming initial consultant notifications in under 24 hours.",
                    fontSize = 11.sp,
                    color = PolishTextSecondary,
                    lineHeight = 15.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                // Progress Bar representation of activity ranking
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Active client demand forecast", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = PolishTextDark)
                        Text("85% High Activity", fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = PolishBlue)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    LinearProgressIndicator(
                        progress = { 0.85f },
                        color = PolishBlue,
                        trackColor = PolishLightGray,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(CircleShape)
                    )
                }
            }
        }
    }
}

@Composable
fun KpiMetricBox(
    title: String,
    value: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, PolishBorder)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .background(PolishBlueContainer, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = PolishNavy, modifier = Modifier.size(16.dp))
            }

            Column {
                Text(text = title, fontSize = 10.sp, color = PolishTextSecondary, fontWeight = FontWeight.SemiBold)
                Text(text = value, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = PolishNavy)
                Spacer(modifier = Modifier.height(2.dp))
                Text(text = subtitle, fontSize = 9.sp, color = PolishTextSecondary, lineHeight = 11.sp)
            }
        }
    }
}
