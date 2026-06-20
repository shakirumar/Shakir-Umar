package com.example.ui.screens

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ConsultationEntity
import com.example.data.LawyerEntity
import com.example.ui.LawyerViewModel
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminDashboardScreen(
    viewModel: LawyerViewModel,
    onBackToUserView: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isLoggedIn by remember { mutableStateOf(false) }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var loginError by remember { mutableStateOf("") }

    val context = LocalContext.current

    if (!isLoggedIn) {
        // --- ADMIN LOGIN SCREEN ---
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
                // Return to user view button at top left outer layer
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

                Spacer(modifier = Modifier.height(20.dp))

                // Vault Secure Header Icon
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .background(PolishBlueContainer, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.AdminPanelSettings,
                        contentDescription = "Admin lock logo",
                        tint = PolishNavy,
                        modifier = Modifier.size(44.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Advocate Admin Gateway",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = PolishNavy,
                    letterSpacing = (-0.5).sp,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Secure gateway for directory curation and briefs inspection",
                    fontSize = 12.sp,
                    color = PolishTextSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp, bottom = 24.dp)
                )

                // Login Card Form
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_login_card"),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, PolishBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp)
                    ) {
                        Text(
                            text = "Admin Username",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishTextDark,
                            letterSpacing = 0.5.sp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = username,
                            onValueChange = { 
                                username = it
                                loginError = ""
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("admin_username_input"),
                            placeholder = { Text("Enter username (hint: admin)", fontSize = 13.sp, color = PolishTextSecondary) },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PolishBlue,
                                unfocusedBorderColor = PolishBorder,
                                focusedContainerColor = PolishBg,
                                unfocusedContainerColor = PolishBg
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Security Key Definition",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishTextDark,
                            letterSpacing = 0.5.sp
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedTextField(
                            value = password,
                            onValueChange = { 
                                password = it
                                loginError = ""
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("admin_password_input"),
                            placeholder = { Text("Enter pass (hint: admin123)", fontSize = 13.sp, color = PolishTextSecondary) },
                            singleLine = true,
                            visualTransformation = PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PolishBlue,
                                unfocusedBorderColor = PolishBorder,
                                focusedContainerColor = PolishBg,
                                unfocusedContainerColor = PolishBg
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )

                        if (loginError.isNotEmpty()) {
                            Text(
                                text = loginError,
                                color = ErrorRed,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 10.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = {
                                if (username.trim().lowercase() == "admin" && password == "admin123") {
                                    isLoggedIn = true
                                    Toast.makeText(context, "Welcome back, System Admin", Toast.LENGTH_SHORT).show()
                                } else {
                                    loginError = "Signature matching failed: Password or Username mismatch."
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("admin_login_submit"),
                            colors = ButtonDefaults.buttonColors(containerColor = PolishBlue),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(imageVector = Icons.Default.VpnKey, contentDescription = "Lock key icon")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Initiate Session", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                    }
                }

                // Info Banner
                Spacer(modifier = Modifier.height(24.dp))
                Card(
                    colors = CardDefaults.cardColors(containerColor = PolishLightGray),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(imageVector = Icons.Outlined.Info, contentDescription = "Hint", tint = PolishBlue, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "To authorize access, match: 'admin' and safety string 'admin123'.",
                            fontSize = 11.sp,
                            color = PolishTextSecondary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
    } else {
        // --- SECURE LOGGED-IN ADMIN PANEL ---
        val lawyers by viewModel.allLawyers.collectAsState()
        val consultations by viewModel.allConsultations.collectAsState()

        var currentAdminTab by remember { mutableStateOf(AdminSection.Directory) }

        Scaffold(
            topBar = {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = Color.White,
                    tonalElevation = 2.dp,
                    shadowElevation = 4.dp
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
                                        .size(32.dp)
                                        .background(PolishNavy, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(imageVector = Icons.Default.AdminPanelSettings, contentDescription = "Admin Indicator", tint = Color.White, modifier = Modifier.size(16.dp))
                                }
                                Column {
                                    Text(
                                        text = "System Admin Portal",
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = PolishNavy,
                                        letterSpacing = (-0.3).sp
                                    )
                                    Text(
                                        text = "Online session active",
                                        fontSize = 9.sp,
                                        color = LeafGreen,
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
                                    Icon(imageVector = Icons.Default.Launch, contentDescription = "Go back", modifier = Modifier.size(12.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("User UI", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }

                                IconButton(
                                    onClick = {
                                        isLoggedIn = false
                                        username = ""
                                        password = ""
                                    },
                                    modifier = Modifier
                                        .size(34.dp)
                                        .background(PolishLightGray, CircleShape)
                                ) {
                                    Icon(imageVector = Icons.Default.Logout, contentDescription = "Log out of session", tint = ErrorRed, modifier = Modifier.size(16.dp))
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Admin Navigation Controls
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AdminTabButton(
                                text = "Directory (${lawyers.size})",
                                icon = Icons.Default.Widgets,
                                isChosen = currentAdminTab == AdminSection.Directory,
                                onClick = { currentAdminTab = AdminSection.Directory },
                                modifier = Modifier.weight(1f)
                            )
                            AdminTabButton(
                                text = "+ Add Counsel",
                                icon = Icons.Default.PersonAdd,
                                isChosen = currentAdminTab == AdminSection.AddCounsel,
                                onClick = { currentAdminTab = AdminSection.AddCounsel },
                                modifier = Modifier.weight(1f)
                            )
                            AdminTabButton(
                                text = "Briefs (${consultations.size})",
                                icon = Icons.Default.InsertInvitation,
                                isChosen = currentAdminTab == AdminSection.Briefs,
                                onClick = { currentAdminTab = AdminSection.Briefs },
                                modifier = Modifier.weight(1f)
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
                when (currentAdminTab) {
                    AdminSection.Directory -> {
                        AdminDirectoryView(
                            lawyerList = lawyers,
                            onDelete = { id -> 
                                viewModel.deleteLawyer(id)
                                Toast.makeText(context, "Counsel profile expunged from register.", Toast.LENGTH_SHORT).show()
                            }
                        )
                    }
                    AdminSection.AddCounsel -> {
                        AdminAddCounselView(
                            onAddSuccess = { name, specialty, fee, experience, bio, location, phone, email, days, times ->
                                viewModel.addLawyer(
                                    name = name,
                                    specialty = specialty,
                                    fees = fee,
                                    rating = 4.8,
                                    experienceYears = experience,
                                    location = location,
                                    bio = bio,
                                    phone = phone,
                                    email = email,
                                    availableDays = days,
                                    availableTimes = times
                                )
                                Toast.makeText(context, "Successful: $name has been enrolled.", Toast.LENGTH_SHORT).show()
                                currentAdminTab = AdminSection.Directory // Auto toggle view
                            }
                        )
                    }
                    AdminSection.Briefs -> {
                        AdminBriefsView(
                            consultations = consultations,
                            onCancel = { id -> 
                                viewModel.cancelConsultation(id)
                                Toast.makeText(context, "Appointment booking dismissed.", Toast.LENGTH_SHORT).show()
                            }
                        )
                    }
                }
            }
        }
    }
}

enum class AdminSection {
    Directory, AddCounsel, Briefs
}

@Composable
fun AdminTabButton(
    text: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    isChosen: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (isChosen) PolishNavy else PolishLightGray)
            .clickable(onClick = onClick)
            .border(BorderStroke(1.dp, if (isChosen) PolishNavy else Color.Transparent), RoundedCornerShape(12.dp))
            .padding(vertical = 8.dp, horizontal = 4.dp),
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
                modifier = Modifier.size(13.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = text,
                color = if (isChosen) Color.White else PolishTextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

// 1. ADMIN DIRECTORY VIEW
@Composable
fun AdminDirectoryView(
    lawyerList: List<LawyerEntity>,
    onDelete: (Int) -> Unit
) {
    if (lawyerList.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)) {
                Icon(imageVector = Icons.Default.FolderOpen, contentDescription = "Empty", tint = PolishTextSecondary, modifier = Modifier.size(50.dp))
                Spacer(modifier = Modifier.height(10.dp))
                Text("No Registered Lawyers", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = PolishNavy)
                Text("Add new profiles using the Add Counsel tab.", fontSize = 12.sp, color = PolishTextSecondary, textAlign = TextAlign.Center)
            }
        }
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Counsel Registry Roll",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PolishNavy
                    )
                    Text(
                        text = "${lawyerList.size} Active",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = PolishTextSecondary
                    )
                }
            }

            items(lawyerList, key = { it.id }) { lawyer ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_lawyer_card_${lawyer.id}"),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, PolishBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            // Mini Monogram
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(PolishNavy),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = lawyer.name.split(" ").map { it.firstOrNull() ?: "" }.joinToString("").uppercase(),
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }

                            Spacer(modifier = Modifier.width(12.dp))

                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = lawyer.name,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = PolishTextDark
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    if (lawyer.isVerified) {
                                        Icon(imageVector = Icons.Default.Verified, contentDescription = "Verified", tint = LeafGreen, modifier = Modifier.size(14.dp))
                                    }
                                }
                                Text(
                                    text = "${lawyer.specialty} • ${lawyer.experienceYears}y exp",
                                    fontSize = 11.sp,
                                    color = PolishBlue,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "$${lawyer.fees.toInt()}/hr • ${lawyer.rating}★",
                                    fontSize = 11.sp,
                                    color = PolishTextSecondary
                                )
                            }
                        }

                        var showConfirmDelete by remember { mutableStateOf(false) }

                        if (showConfirmDelete) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = { onDelete(lawyer.id) },
                                    modifier = Modifier.size(32.dp).background(ErrorRed, CircleShape)
                                ) {
                                    Icon(imageVector = Icons.Default.Check, contentDescription = "Confirm", tint = Color.White, modifier = Modifier.size(14.dp))
                                }
                                IconButton(
                                    onClick = { showConfirmDelete = false },
                                    modifier = Modifier.size(32.dp).background(PolishLightGray, CircleShape)
                                ) {
                                    Icon(imageVector = Icons.Default.Close, contentDescription = "Cancel", tint = PolishTextSecondary, modifier = Modifier.size(14.dp))
                                }
                            }
                        } else {
                            IconButton(
                                onClick = { showConfirmDelete = true },
                                modifier = Modifier
                                    .size(36.dp)
                                    .background(PolishLightGray, CircleShape)
                                    .testTag("admin_delete_lawyer_${lawyer.id}")
                            ) {
                                Icon(imageVector = Icons.Default.DeleteOutline, contentDescription = "Delete", tint = ErrorRed, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

// 2. ADMIN ADD COUNSEL VIEW
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdminAddCounselView(
    onAddSuccess: (String, String, Double, Int, String, String, String, String, String, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var specialty by remember { mutableStateOf("Family & Divorce") }
    var fee by remember { mutableStateOf("") }
    var experience by remember { mutableStateOf("") }
    var bio by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var days by remember { mutableStateOf("Mon, Wed, Fri") }
    var times by remember { mutableStateOf("09:00 AM, 11:30 AM, 02:00 PM") }

    val specialtiesOptions = listOf(
        "Family & Divorce",
        "Criminal Defense",
        "Tech & Corporate Intel",
        "Corporate & Tax",
        "Immigration & Visas",
        "Maritime disputes",
        "Real Estate Planning"
    )

    var expandedSpecialty by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Presets helper to test instantly
        Card(
            colors = CardDefaults.cardColors(containerColor = PolishBlueContainer),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = "💡 Quick Testing presets",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = PolishNavy
                )
                Text(
                    text = "Tap a preset to auto-complete credentials for rapid system sanity checks.",
                    fontSize = 11.sp,
                    color = PolishTextSecondary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    PresetChip(text = "Patent Attorney") {
                        name = "Attorney Sarah Jenkins"
                        specialty = "Tech & Corporate Intel"
                        fee = "290"
                        experience = "15"
                        bio = "Patent prosecution and trademark defense for high-growth tech platforms."
                        location = "Silicon Harbor Plaza"
                        phone = "(555) 304-1299"
                        email = "s.jenkins@techintel.com"
                        days = "Mon, Wed, Thu"
                        times = "10:30 AM, 02:30 PM"
                    }

                    PresetChip(text = "Estate Guard") {
                        name = "Counselor Robert Vance"
                        specialty = "Real Estate Planning"
                        fee = "195"
                        experience = "8"
                        bio = "Secure structuring of property registries, trust frameworks, and heritage wills."
                        location = "East Hill Offices"
                        phone = "(555) 244-1022"
                        email = "vance@estatelaw.org"
                        days = "Tue, Thu"
                        times = "09:00 AM, 01:00 PM"
                    }
                }
            }
        }

        Card(
            colors = CardDefaults.cardColors(containerColor = Color.White),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, PolishBorder)
        ) {
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Curation Specifications", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = PolishNavy)

                // Name
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Professional Full Name") },
                    placeholder = { Text("e.g. Adv. Harvey Specter") },
                    modifier = Modifier.fillMaxWidth().testTag("admin_add_name"),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                )

                // Specialty Dropdown
                ExposedDropdownMenuBox(
                    expanded = expandedSpecialty,
                    onExpandedChange = { expandedSpecialty = !expandedSpecialty }
                ) {
                    OutlinedTextField(
                        readOnly = true,
                        value = specialty,
                        onValueChange = {},
                        label = { Text("Specialty Practice Field") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedSpecialty) },
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder),
                        modifier = Modifier.fillMaxWidth().menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = expandedSpecialty,
                        onDismissRequest = { expandedSpecialty = false }
                    ) {
                        specialtiesOptions.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option) },
                                onClick = {
                                    specialty = option
                                    expandedSpecialty = false
                                }
                            )
                        }
                    }
                }

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    // Hourly Fee
                    OutlinedTextField(
                        value = fee,
                        onValueChange = { fee = it },
                        label = { Text("Hourly Fee ($)") },
                        modifier = Modifier.weight(1f).testTag("admin_add_fee"),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                    )

                    // Experience
                    OutlinedTextField(
                        value = experience,
                        onValueChange = { experience = it },
                        label = { Text("Experience (Yrs)") },
                        modifier = Modifier.weight(1f).testTag("admin_add_experience"),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                    )
                }

                // Bio Description
                OutlinedTextField(
                    value = bio,
                    onValueChange = { bio = it },
                    label = { Text("Professional Biography") },
                    modifier = Modifier.fillMaxWidth().height(80.dp).testTag("admin_add_bio"),
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                )

                // Office Location
                OutlinedTextField(
                    value = location,
                    onValueChange = { location = it },
                    label = { Text("Office Address Location") },
                    placeholder = { Text("e.g. Legal Chambers Bldg, Suite 405") },
                    modifier = Modifier.fillMaxWidth().testTag("admin_add_location"),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                )

                // Phone & Email
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text("Phone") },
                        modifier = Modifier.weight(1f).testTag("admin_add_phone"),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                    )
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email") },
                        modifier = Modifier.weight(1f).testTag("admin_add_email"),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                    )
                }

                // Calendar Slots
                OutlinedTextField(
                    value = days,
                    onValueChange = { days = it },
                    label = { Text("Available Days (comma strings)") },
                    placeholder = { Text("e.g. Mon, Wed, Fri") },
                    modifier = Modifier.fillMaxWidth().testTag("admin_add_days"),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                )

                OutlinedTextField(
                    value = times,
                    onValueChange = { times = it },
                    label = { Text("Available Times (comma strings)") },
                    placeholder = { Text("e.g. 09:00 AM, 11:30 AM") },
                    modifier = Modifier.fillMaxWidth().testTag("admin_add_times"),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PolishBlue, unfocusedBorderColor = PolishBorder)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Button(
                    onClick = {
                        if (name.isBlank() || fee.isBlank() || experience.isBlank()) {
                            // Validation alert
                            return@Button
                        }
                        onAddSuccess(
                            name,
                            specialty,
                            fee.toDoubleOrNull() ?: 150.0,
                            experience.toIntOrNull() ?: 5,
                            bio.ifBlank { "Experienced general legal practitioner helping clients protect their civil, economic, and security interests." },
                            location.ifBlank { "Downtown Courthouse Offices" },
                            phone.ifBlank { "(555) 700-1100" },
                            email.ifBlank { "contact@legalfirms.org" },
                            days,
                            times
                        )
                    },
                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("admin_add_submit"),
                    colors = ButtonDefaults.buttonColors(containerColor = PolishBlue),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(imageVector = Icons.Default.Save, contentDescription = "Enlist")
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Enlist Advocate", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                }
            }
        }
    }
}

@Composable
fun PresetChip(
    text: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(8.dp))
            .background(PolishNavy)
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(text = text, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White)
    }
}

// 3. ADMIN BRIEFS VIEW
@Composable
fun AdminBriefsView(
    consultations: List<ConsultationEntity>,
    onCancel: (Int) -> Unit
) {
    val activeBriefs = consultations.filter { it.status != "Cancelled" }

    if (activeBriefs.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)) {
                Icon(imageVector = Icons.Default.Inbox, contentDescription = "Empty Case Briefs", tint = PolishTextSecondary, modifier = Modifier.size(50.dp))
                Spacer(modifier = Modifier.height(10.dp))
                Text("No Scheduled Bookings", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = PolishNavy)
                Text("Client booked briefings will appear here globally in real-time.", fontSize = 12.sp, color = PolishTextSecondary, textAlign = TextAlign.Center)
            }
        }
    } else {
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Global Briefings Queue",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PolishNavy
                    )
                    Text(
                        text = "${activeBriefs.size} Scheduled",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = PolishTextSecondary
                    )
                }
            }

            items(activeBriefs, key = { it.id }) { brief ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_brief_card_${brief.id}"),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, PolishBorder)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column {
                                Text(
                                    text = "Client: Anonymous System User",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = PolishTextSecondary
                                )
                                Text(
                                    text = brief.lawyerName,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = PolishTextDark
                                )
                                Text(
                                    text = brief.lawyerSpecialty,
                                    fontSize = 11.sp,
                                    color = PolishBlue,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .background(LeafGreenBg, RoundedCornerShape(6.dp))
                                    .padding(horizontal = 6.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = brief.status.uppercase(),
                                    fontSize = 9.sp,
                                    color = LeafGreen,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        HorizontalDivider(color = PolishBorder, thickness = 1.dp)
                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(imageVector = Icons.Default.CalendarToday, contentDescription = "Date", tint = PolishTextSecondary, modifier = Modifier.size(12.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(text = brief.appointmentDate, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = PolishTextDark)
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(imageVector = Icons.Default.AccessTime, contentDescription = "Time", tint = PolishTextSecondary, modifier = Modifier.size(12.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(text = brief.appointmentTime, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = PolishTextDark)
                                }
                            }

                            Column(horizontalAlignment = Alignment.End) {
                                Text(text = "CONSULT FEE", fontSize = 9.sp, color = PolishTextSecondary, fontWeight = FontWeight.SemiBold)
                                Text(text = "$${brief.feePaid.toInt()}", fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = PolishNavy)
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        
                        // User Briefing Notes
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(PolishLightGray, RoundedCornerShape(10.dp))
                                .padding(10.dp)
                        ) {
                            Column {
                                Text(
                                    text = "CLIENT CASE BRIEF:",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = PolishTextSecondary
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = brief.notes,
                                    fontSize = 11.sp,
                                    color = PolishTextDark,
                                    lineHeight = 15.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        var showConfirmCancel by remember { mutableStateOf(false) }

                        if (showConfirmCancel) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Dismiss appointment slot? ", fontSize = 11.sp, color = ErrorRed, fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.width(6.dp))
                                Button(
                                    onClick = { onCancel(brief.id) },
                                    colors = ButtonDefaults.buttonColors(containerColor = ErrorRed),
                                    shape = RoundedCornerShape(8.dp),
                                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                                    modifier = Modifier.height(28.dp)
                                ) {
                                    Text("Confirm", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                                Spacer(modifier = Modifier.width(4.dp))
                                TextButton(
                                    onClick = { showConfirmCancel = false },
                                    colors = ButtonDefaults.textButtonColors(contentColor = PolishTextSecondary),
                                    modifier = Modifier.height(28.dp)
                                ) {
                                    Text("Keep", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        } else {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                TextButton(
                                    onClick = { showConfirmCancel = true },
                                    colors = ButtonDefaults.textButtonColors(contentColor = ErrorRed)
                                ) {
                                    Icon(imageVector = Icons.Default.Cancel, contentDescription = "Cancel Slot", modifier = Modifier.size(13.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Cancel Counsel Slot", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
