package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notes
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.outlined.EventBusy
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material.icons.filled.NotificationsActive
import com.example.data.ConsultationEntity
import com.example.ui.LawyerViewModel
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyConsultationsScreen(
    viewModel: LawyerViewModel,
    onExploreClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val consultations by viewModel.allConsultations.collectAsState()

    var consultationToCancel by remember { mutableStateOf<ConsultationEntity?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(PolishBg)
            .statusBarsPadding()
    ) {
        // Professional Polish header card/surface matching explore layout
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color.White,
            tonalElevation = 1.dp,
            shadowElevation = 2.dp
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp)
            ) {
                Text(
                    text = "My Consultations",
                    style = MaterialTheme.typography.displaySmall,
                    color = PolishNavy
                )
                Text(
                    text = "Monitor booked slots and case briefs",
                    style = MaterialTheme.typography.bodySmall,
                    color = PolishTextSecondary
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Notification Alert Status Panel
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            colors = CardDefaults.cardColors(
                containerColor = PolishBlueContainer.copy(alpha = 0.4f)
            ),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, PolishBlue.copy(alpha = 0.15f))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(PolishBlue.copy(alpha = 0.1f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.NotificationsActive,
                        contentDescription = "Notifications active icon",
                        tint = PolishBlue,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = "Notification System Active",
                        style = MaterialTheme.typography.titleSmall,
                        color = PolishNavy,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "You will get instant push alerts for status changes (Confirm/Cancel/Book) and automated alarms 8 seconds post-scheduling.",
                        style = MaterialTheme.typography.bodySmall,
                        color = PolishTextSecondary,
                        lineHeight = 15.sp
                    )
                }

                val currentContext = LocalContext.current
                Button(
                    onClick = {
                        com.example.util.NotificationHelper.showReminderNotification(
                            currentContext,
                            9999,
                            "Demo Consultation Reminder",
                            "This is a preview reminder for your upcoming legal appointment. Notification flows are fully configured!"
                        )
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = PolishBlue),
                    shape = RoundedCornerShape(8.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                    modifier = Modifier.height(30.dp).testTag("trigger_demo_notification_button")
                ) {
                    Text("Test Alert", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (consultations.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .background(
                                color = PolishBlueContainer,
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.CalendarMonth,
                            contentDescription = "Empty sessions icon",
                            tint = PolishNavy,
                            modifier = Modifier.size(36.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "No Scheduled Counsel",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = PolishNavy
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "You haven't booked any legal consultations yet. Search verified practitioners to seek counsel support.",
                        fontSize = 13.sp,
                        color = PolishTextSecondary,
                        textAlign = TextAlign.Center,
                        lineHeight = 18.sp,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(
                        onClick = onExploreClicked,
                        colors = ButtonDefaults.buttonColors(containerColor = PolishBlue),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .height(44.dp)
                            .testTag("explore_verified_now_button")
                    ) {
                        Icon(imageVector = Icons.Default.Gavel, contentDescription = "Gavel")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Find Lawyers Now")
                    }
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(bottom = 16.dp, start = 16.dp, end = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                items(
                    items = consultations,
                    key = { it.id }
                ) { appointment ->
                    ConsultationCard(
                        appointment = appointment,
                        onCancelClick = { consultationToCancel = appointment }
                    )
                }
            }
        }

        // Cancellation Confirmation Alert Window
        if (consultationToCancel != null) {
            AlertDialog(
                onDismissRequest = { consultationToCancel = null },
                confirmButton = {
                    TextButton(
                        colors = ButtonDefaults.textButtonColors(contentColor = ErrorRed),
                        onClick = {
                            consultationToCancel?.let {
                                viewModel.cancelConsultation(it.id)
                            }
                            consultationToCancel = null
                        },
                        modifier = Modifier.testTag("confirm_cancel_button")
                    ) {
                        Text("Yes, Cancel Consultation", fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = { consultationToCancel = null }
                    ) {
                        Text("Keep Appointment")
                    }
                },
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(imageVector = Icons.Outlined.EventBusy, contentDescription = "Warning", tint = ErrorRed)
                        Text(text = "Cancel Consultation?", fontSize = 17.sp, fontWeight = FontWeight.Bold, color = PolishNavy)
                    }
                },
                text = {
                    Text(
                        text = "Are you sure you want to cancel your consultation with ${consultationToCancel?.lawyerName}? This action cannot be undone.",
                        fontSize = 13.sp,
                        color = PolishTextSecondary
                    )
                },
                shape = RoundedCornerShape(24.dp),
                containerColor = Color.White
            )
        }
    }
}

@Composable
fun ConsultationCard(
    appointment: ConsultationEntity,
    onCancelClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("consultation_card_${appointment.id}"),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, PolishBorder)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Header: Counselor title + cancel button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(
                                color = PolishBlueContainer,
                                shape = RoundedCornerShape(10.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Gavel,
                            contentDescription = "Gavel symbol",
                            tint = PolishNavy,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = appointment.lawyerName,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishTextDark
                        )
                        Text(
                            text = appointment.lawyerSpecialty,
                            fontSize = 11.sp,
                            color = PolishBlue,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // Active status badge
                Box(
                    modifier = Modifier
                        .background(
                            color = LeafGreenBg,
                            shape = RoundedCornerShape(6.dp)
                        )
                        .padding(horizontal = 8.dp, vertical = 3.dp)
                ) {
                    Text(
                        text = appointment.status.uppercase(),
                        fontSize = 10.sp,
                        color = LeafGreen,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = PolishBorder, thickness = 1.dp)
            Spacer(modifier = Modifier.height(10.dp))

            // Scheduling slots
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = "Calendar",
                        tint = PolishTextSecondary,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = appointment.appointmentDate,
                        fontSize = 12.sp,
                        color = PolishTextSecondary,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = "Clock",
                        tint = PolishTextSecondary,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = appointment.appointmentTime,
                        fontSize = 12.sp,
                        color = PolishTextSecondary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Briefing notes summary
            if (appointment.notes.isNotBlank()) {
                Row(
                    verticalAlignment = Alignment.Top,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            color = PolishLightGray,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Notes,
                        contentDescription = "Notes icon",
                        tint = PolishTextSecondary,
                        modifier = Modifier
                            .size(14.dp)
                            .padding(top = 2.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = appointment.notes,
                        fontSize = 11.sp,
                        lineHeight = 15.sp,
                        color = PolishTextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Bottom action block: total price + cancel execution
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Consultation Cost: ",
                        fontSize = 11.sp,
                        color = PolishTextSecondary
                    )
                    Text(
                        text = "$${appointment.feePaid.toInt()}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PolishNavy
                    )
                }

                TextButton(
                    onClick = onCancelClick,
                    colors = ButtonDefaults.textButtonColors(contentColor = ErrorRed),
                    modifier = Modifier
                        .height(36.dp)
                        .testTag("cancel_booking_button_${appointment.id}")
                ) {
                    Icon(
                        imageVector = Icons.Default.Cancel,
                        contentDescription = "Cancel",
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Cancel Booking",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

