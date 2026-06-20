package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.LawyerEntity
import com.example.ui.LawyerViewModel
import com.example.ui.theme.*

@Composable
fun SavedLawyersScreen(
    viewModel: LawyerViewModel,
    onLawyerSelected: (LawyerEntity) -> Unit,
    onExploreClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bookmarkedList by viewModel.bookmarkedLawyers.collectAsState()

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
                    text = "Saved Professionals",
                    style = MaterialTheme.typography.displaySmall,
                    color = PolishNavy
                )
                Text(
                    text = "Quick access to your preferred legal counsel",
                    style = MaterialTheme.typography.bodySmall,
                    color = PolishTextSecondary
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (bookmarkedList.isEmpty()) {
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
                            imageVector = Icons.Default.BookmarkBorder,
                            contentDescription = "Empty Bookmarks",
                            tint = PolishNavy,
                            modifier = Modifier.size(36.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "No Saved Lawyers",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = PolishNavy
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Mark lawyers as favorites using the bookmark icon on their cards to easily find them later.",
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
                            .testTag("saved_explore_now_button")
                    ) {
                        Icon(imageVector = Icons.Default.Gavel, contentDescription = "Gavel symbol")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Search Lawyers")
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
                    items = bookmarkedList,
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

