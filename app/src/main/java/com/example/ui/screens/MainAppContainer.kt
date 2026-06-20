package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import com.example.data.LawyerEntity
import com.example.ui.LawyerViewModel

enum class NavigationTab {
    Explore,
    Saved,
    Consultations
}

@Composable
fun MainAppContainer(
    viewModel: LawyerViewModel,
    modifier: Modifier = Modifier
) {
    var showAdminPortal by remember { mutableStateOf(false) }
    var showLawyerPortal by remember { mutableStateOf(false) }
    var currentTab by remember { mutableStateOf(NavigationTab.Explore) }
    var selectedLawyer by remember { mutableStateOf<LawyerEntity?>(null) }

    // Direct collection of live lawyer state to reflect bookmark toggles inside the detail screen instantly
    val filteredLawyers by viewModel.filteredLawyers.collectAsState()
    val activeDetailLawyer = selectedLawyer?.let { lawyer ->
        filteredLawyers.find { it.id == lawyer.id } ?: lawyer
    }

    if (showAdminPortal) {
        AdminDashboardScreen(
            viewModel = viewModel,
            onBackToUserView = { showAdminPortal = false },
            modifier = modifier.fillMaxSize()
        )
    } else if (showLawyerPortal) {
        LawyerDashboardScreen(
            viewModel = viewModel,
            onBackToUserView = { showLawyerPortal = false },
            modifier = modifier.fillMaxSize()
        )
    } else {
        Scaffold(
            bottomBar = {
                Column {
                    HorizontalDivider(color = PolishBorder, thickness = 1.dp)
                    NavigationBar(
                        containerColor = Color.White,
                        modifier = Modifier.testTag("app_navigation_bar")
                    ) {
                        val navItemColors = NavigationBarItemDefaults.colors(
                            selectedIconColor = PolishNavy,
                            selectedTextColor = PolishBlue,
                            indicatorColor = PolishBlueContainer,
                            unselectedIconColor = PolishTextSecondary,
                            unselectedTextColor = PolishTextSecondary
                        )

                        NavigationBarItem(
                            selected = currentTab == NavigationTab.Explore,
                            onClick = { currentTab = NavigationTab.Explore },
                            colors = navItemColors,
                            label = { Text("Explore", fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                            icon = {
                                Icon(
                                    imageVector = if (currentTab == NavigationTab.Explore) Icons.Default.Gavel else Icons.Outlined.Gavel,
                                    contentDescription = "Search Lawyers"
                                )
                            },
                            modifier = Modifier.testTag("nav_tab_explore")
                        )

                        NavigationBarItem(
                            selected = currentTab == NavigationTab.Saved,
                            onClick = { currentTab = NavigationTab.Saved },
                            colors = navItemColors,
                            label = { Text("Saved", fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                            icon = {
                                Icon(
                                    imageVector = if (currentTab == NavigationTab.Saved) Icons.Default.Bookmark else Icons.Outlined.BookmarkBorder,
                                    contentDescription = "Saved Lawyers"
                                )
                            },
                            modifier = Modifier.testTag("nav_tab_saved")
                        )

                        NavigationBarItem(
                            selected = currentTab == NavigationTab.Consultations,
                            onClick = { currentTab = NavigationTab.Consultations },
                            colors = navItemColors,
                            label = { Text("Bookings", fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                            icon = {
                                Icon(
                                    imageVector = if (currentTab == NavigationTab.Consultations) Icons.Default.CalendarMonth else Icons.Outlined.CalendarMonth,
                                    contentDescription = "My Consultations"
                                )
                            },
                            modifier = Modifier.testTag("nav_tab_consultations")
                        )
                    }
                }
            },
            modifier = modifier.fillMaxSize()
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                when (currentTab) {
                    NavigationTab.Explore -> {
                        ExploreLawyersScreen(
                            viewModel = viewModel,
                            onLawyerSelected = { selectedLawyer = it },
                            onAdminClicked = { showAdminPortal = true },
                            onLawyerPortalClicked = { showLawyerPortal = true }
                        )
                    }
                    NavigationTab.Saved -> {
                        SavedLawyersScreen(
                            viewModel = viewModel,
                            onLawyerSelected = { selectedLawyer = it },
                            onExploreClicked = { currentTab = NavigationTab.Explore }
                        )
                    }
                    NavigationTab.Consultations -> {
                        MyConsultationsScreen(
                            viewModel = viewModel,
                            onExploreClicked = { currentTab = NavigationTab.Explore }
                        )
                    }
                }
            }
        }

        // Full screen Slide transition for details view acting as robust backstack overlay
        AnimatedVisibility(
            visible = activeDetailLawyer != null,
            enter = slideInHorizontally(initialOffsetX = { it }),
            exit = slideOutHorizontally(targetOffsetX = { it })
        ) {
            if (activeDetailLawyer != null) {
                LawyerDetailScreen(
                    lawyer = activeDetailLawyer,
                    viewModel = viewModel,
                    onBackClicked = { selectedLawyer = null },
                    onBookingSuccess = {
                        selectedLawyer = null
                        currentTab = NavigationTab.Consultations
                    }
                )
            }
        }
    }
}
