package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import com.example.ui.theme.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LawyerEntity
import com.example.ui.LawyerViewModel
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExploreLawyersScreen(
    viewModel: LawyerViewModel,
    onLawyerSelected: (LawyerEntity) -> Unit,
    onAdminClicked: () -> Unit,
    onLawyerPortalClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lawyers by viewModel.filteredLawyers.collectAsState()
    val selectedSpecialty by viewModel.selectedSpecialty.collectAsState()
    val maxFeeLimit by viewModel.maxFeeLimit.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    // Default specialties
    val categoryList = listOf("All", "Family & Divorce", "Criminal Defense", "Corporate & Tax", "Immigration Law", "Intellectual Property")

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        // App header with Professional Polish white container and shadow-sm feel
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 1.dp,
            shadowElevation = 2.dp
        ) {
            Column(
                modifier = Modifier.padding(bottom = 16.dp, top = 8.dp)
            ) {
                // Top Brand Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(
                                    color = PolishBlueContainer,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Gavel,
                                contentDescription = "Law Scale Icon",
                                tint = PolishNavy,
                                modifier = Modifier.size(20.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Column {
                            Text(
                                text = "Find My Lawyer",
                                style = MaterialTheme.typography.titleLarge,
                                color = PolishNavy
                            )
                            Text(
                                text = "Verified legal counselors near you",
                                style = MaterialTheme.typography.bodySmall,
                                color = PolishTextSecondary
                            )
                        }
                    }

                    // Account and Admin Portal controls
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Lawyer Portal Entry Button
                        IconButton(
                            onClick = onLawyerPortalClicked,
                            modifier = Modifier
                                .size(40.dp)
                                .background(PolishLightGray, CircleShape)
                                .testTag("lawyer_portal_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Badge,
                                contentDescription = "Counsel portal",
                                tint = PolishBlue,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        // Admin Gateway Icon Button
                        IconButton(
                            onClick = onAdminClicked,
                            modifier = Modifier
                                .size(40.dp)
                                .background(PolishLightGray, CircleShape)
                                .testTag("admin_portal_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.AdminPanelSettings,
                                contentDescription = "Security portal",
                                tint = PolishNavy,
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        // Account circle placeholder
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .background(PolishLightGray, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AccountCircle,
                                contentDescription = "Profile Icon",
                                tint = PolishTextSecondary,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Modern Search Field with PolishLightGray Background
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.setSearchQuery(it) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .testTag("search_lawyers_input"),
                    placeholder = { 
                        Text(
                            text = "Specialty, name, or firm...",
                            color = PolishTextSecondary.copy(alpha = 0.7f),
                            fontSize = 14.sp
                        ) 
                    },
                    leadingIcon = { 
                        Icon(
                            imageVector = Icons.Outlined.Search, 
                            contentDescription = "Search Icon",
                            tint = PolishTextSecondary
                        ) 
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { viewModel.setSearchQuery("") }) {
                                Icon(
                                    imageVector = Icons.Default.Close, 
                                    contentDescription = "Clear Search",
                                    tint = PolishTextSecondary
                                )
                            }
                        }
                    },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = PolishTextDark,
                        unfocusedTextColor = PolishTextDark,
                        focusedContainerColor = PolishLightGray,
                        unfocusedContainerColor = PolishLightGray,
                        disabledContainerColor = PolishLightGray,
                        focusedBorderColor = PolishBlue,
                        unfocusedBorderColor = Color.Transparent,
                        disabledBorderColor = Color.Transparent,
                    ),
                    shape = RoundedCornerShape(16.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Section: Specialty Filters (Horizontal list directly embedded in header)
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(categoryList) { specialty ->
                        val isSelected = specialty == selectedSpecialty
                        FilterChip(
                            selected = isSelected,
                            onClick = { viewModel.setSpecialty(specialty) },
                            label = { 
                                Text(
                                    text = specialty,
                                    fontSize = 12.sp,
                                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium
                                ) 
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = PolishBlue,
                                selectedLabelColor = Color.White,
                                containerColor = PolishLightGray,
                                labelColor = PolishTextSecondary
                            ),
                            border = null,
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .testTag("specialty_chip_${specialty.lowercase().replace(" & ", "_").replace(" ", "_")}")
                                .height(36.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Section: Consultation Fee Slider Filter
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            shape = RoundedCornerShape(24.dp),
            border = BorderStroke(1.dp, PolishBorder)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Max Consultation Fee",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = PolishTextDark
                    )
                    Text(
                        text = "$${maxFeeLimit.toInt()} / session",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = PolishBlue
                    )
                }
                Spacer(modifier = Modifier.height(2.dp))
                Slider(
                    value = maxFeeLimit.toFloat(),
                    onValueChange = { viewModel.setMaxFee(it.toDouble()) },
                    valueRange = 100f..350f,
                    steps = 5,
                    colors = SliderDefaults.colors(
                        thumbColor = PolishBlue,
                        activeTrackColor = PolishBlue,
                        inactiveTrackColor = PolishLightGray
                    ),
                    modifier = Modifier
                        .testTag("price_filter_slider")
                        .padding(horizontal = 4.dp)
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Verified Listings (${lawyers.size})",
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "All verified",
                fontSize = 11.sp,
                color = Color(0xFF2E7D32),
                fontWeight = FontWeight.SemiBold
            )
        }

        // Lawyer Listing Feed
        if (lawyers.isEmpty()) {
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
                    Icon(
                        imageVector = Icons.Default.SearchOff,
                        contentDescription = "No Lawyers Found",
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "No Attorneys Found",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Try adjusting your search criteria, raising the consultation fee, or selecting a different specialty.",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                        lineHeight = 18.sp,
                        modifier = Modifier.padding(horizontal = 16.dp),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(bottom = 16.dp, start = 16.dp, end = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                items(
                    items = lawyers,
                    key = { it.id }
                ) { lawyer ->
                    LawyerCardRow(
                        lawyer = lawyer,
                        onCardClicked = { onLawyerSelected(lawyer) },
                        onBookmarkToggled = { viewModel.toggleSaveLawyer(lawyer) }
                    )
                }
            }
        }
    }
}

@Composable
fun LawyerCardRow(
    lawyer: LawyerEntity,
    onCardClicked: () -> Unit,
    onBookmarkToggled: () -> Unit
) {
    // Determine dynamic background gradient based on lawyer name
    val gradients = listOf(
        listOf(Color(0xFF94A3B8), Color(0xFF475569)), // Slate
        listOf(Color(0xFF818CF8), Color(0xFF4F46E5)), // Indigo
        listOf(Color(0xFFF472B6), Color(0xFFDB2777)), // Rose
        listOf(Color(0xFF34D399), Color(0xFF059669)), // Emerald
        listOf(Color(0xFF60A5FA), Color(0xFF2563EB))  // Blue
    )
    val gradientIndex = (lawyer.name.hashCode() % gradients.size + gradients.size) % gradients.size
    val chosenColors = gradients[gradientIndex]

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onCardClicked)
            .testTag("lawyer_card_${lawyer.id}"),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.dp, PolishBorder)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Elegant Photo Monogram Placeholder with dynamic gradient and rounded-2xl feel
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        brush = androidx.compose.ui.graphics.Brush.linearGradient(chosenColors)
                    ),
                contentAlignment = Alignment.Center
            ) {
                val initials = lawyer.name.split(" ").mapNotNull { it.firstOrNull() }.take(2).joinToString("")
                Text(
                    text = initials,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Body info
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = lawyer.name,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishTextDark,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = lawyer.specialty,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = PolishBlue,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    // Rating Badge
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Rating Star",
                            tint = StarGold,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = lawyer.rating.toString(),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishTextDark
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Soft green verified label
                    Row(
                        modifier = Modifier
                            .background(LeafGreenBg, RoundedCornerShape(4.dp))
                            .padding(horizontal = 8.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Verified,
                            contentDescription = "Verified Icon",
                            tint = LeafGreen,
                            modifier = Modifier.size(12.dp)
                        )
                        Text(
                            text = "VERIFIED",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = LeafGreen
                        )
                    }

                    // Price and Save/Bookmark Icon Container
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "$${lawyer.fees.toInt()} / consult",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = PolishTextDark
                        )

                        IconButton(
                            onClick = onBookmarkToggled,
                            modifier = Modifier
                                .size(32.dp)
                                .testTag("bookmark_button_${lawyer.id}")
                        ) {
                            Icon(
                                imageVector = if (lawyer.isSaved) Icons.Default.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = if (lawyer.isSaved) "Remove Bookmark" else "Save Lawyer",
                                tint = if (lawyer.isSaved) PolishBlue else PolishTextSecondary.copy(alpha = 0.5f),
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
