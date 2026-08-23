package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.AddPhotoAlternate
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.NutritionGoal
import com.example.navigation.Screen
import com.example.repository.GoalManager
import com.example.ui.theme.WeightLossBackground
import com.example.ui.theme.WeightLossBorder
import com.example.ui.theme.WeightLossDivider
import com.example.ui.theme.WeightLossInputBackground
import com.example.ui.theme.WeightLossPrimary
import com.example.ui.theme.WeightLossSecondary
import com.example.ui.theme.WeightLossTextMuted
import com.example.ui.theme.WeightLossTextPrimary
import com.example.ui.theme.WeightLossTextSecondary
import kotlinx.coroutines.delay

// Shared design system palette (matches AiProcessingScreen / FoodAnalysisResultScreen)
private val PrimaryBlue = Color(0xFF2563EB)
private val HealthcareTeal = Color(0xFF0D9488)
private val AppBackground = Color(0xFFF8FAFC)
private val PrimaryTextColor = Color(0xFF1F2937)
private val SecondaryTextColor = Color(0xFF6B7280)
private val CardBorderColor = Color(0xFFE5E7EB)
private val ScanAreaBg = Color(0xFFEFF6FF)

// Weight-Loss-only color treatment (per official Weight Loss color system).
// Applied only when the active goal is WEIGHT_LOSS; every other goal keeps
// this screen's existing shared styling untouched. Layout, structure,
// content, and functionality are unchanged — this file only swaps colors.
private val WeightLossScanAreaBg = WeightLossInputBackground

/**
 * Entry point for the Food Analysis flow, opened from Home's "Scan Food" action.
 * Local/mock only — no real camera capture or AI API calls happen here.
 * On starting an analysis this screen hands off to the existing AiProcessing
 * loading screen, which in turn navigates to the existing Food Analysis Result screen.
 */
@Composable
fun FoodAnalysisEntryScreen(
    onNavigate: (String) -> Unit,
    onBack: () -> Unit
) {
    var isAnalyzing by remember { mutableStateOf(false) }
    var analyzingLabel by remember { mutableStateOf("Analyzing your food...") }
    val activeGoal by GoalManager.selectedGoal.collectAsState()
    val isWeightLoss = activeGoal == NutritionGoal.WEIGHT_LOSS

    LaunchedEffect(isAnalyzing) {
        if (isAnalyzing) {
            delay(900)
            onNavigate(Screen.AiProcessing.route)
        }
    }

    fun startAnalysis(label: String) {
        analyzingLabel = label
        isAnalyzing = true
    }

    // Android system photo picker for the Gallery / Add Photo option.
    // Selecting a photo simply feeds into the existing mock startAnalysis flow;
    // cancelling (uri == null) does nothing.
    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            startAnalysis("Analyzing your photo...")
        }
    }

    Scaffold(
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBack,
                    enabled = !isAnalyzing,
                    modifier = Modifier
                        .size(36.dp)
                        .testTag("btn_food_analysis_back")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = if (isWeightLoss) WeightLossTextPrimary else PrimaryTextColor
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Food Analysis",
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = if (isWeightLoss) WeightLossTextPrimary else PrimaryTextColor
                        )
                    )
                    Text(
                        text = "Scan, search, or speak to log your meal",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 11.sp,
                            color = if (isWeightLoss) WeightLossTextSecondary else SecondaryTextColor
                        )
                    )
                }
            }
        },
        containerColor = if (isWeightLoss) WeightLossBackground else AppBackground,
        modifier = Modifier.testTag("food_analysis_entry_screen")
    ) { innerPadding ->
        if (isAnalyzing) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .testTag("food_analysis_loading_state"),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator(
                    color = if (isWeightLoss) WeightLossPrimary else PrimaryBlue,
                    strokeWidth = 3.dp,
                    modifier = Modifier.size(48.dp)
                )
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = analyzingLabel,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = if (isWeightLoss) WeightLossTextPrimary else PrimaryTextColor,
                        fontSize = 20.sp
                    ),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Hold on while we get things ready.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = if (isWeightLoss) WeightLossTextSecondary else SecondaryTextColor,
                        fontSize = 13.sp
                    ),
                    textAlign = TextAlign.Center
                )
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Point your camera at a meal, upload a photo, or tell us what you ate.",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = if (isWeightLoss) WeightLossTextSecondary else SecondaryTextColor,
                        fontSize = 13.sp
                    ),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Large scan area — clean empty state before a food is selected
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(if (isWeightLoss) WeightLossScanAreaBg else ScanAreaBg)
                        .border(
                            width = 1.5.dp,
                            color = if (isWeightLoss) WeightLossPrimary.copy(alpha = 0.35f) else PrimaryBlue.copy(alpha = 0.35f),
                            shape = RoundedCornerShape(24.dp)
                        )
                        .clickable { startAnalysis("Analyzing your food...") }
                        .testTag("food_scan_area"),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = Color.White,
                            border = androidx.compose.foundation.BorderStroke(
                                1.dp,
                                if (isWeightLoss) WeightLossBorder else CardBorderColor
                            ),
                            modifier = Modifier.size(72.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Filled.PhotoCamera,
                                    contentDescription = null,
                                    tint = if (isWeightLoss) WeightLossPrimary else PrimaryBlue,
                                    modifier = Modifier.size(32.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Tap to scan your food",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (isWeightLoss) WeightLossTextPrimary else PrimaryTextColor,
                                fontSize = 15.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Align your meal within the frame",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = if (isWeightLoss) WeightLossTextSecondary else SecondaryTextColor,
                                fontSize = 12.sp
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = { startAnalysis("Analyzing your food...") },
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isWeightLoss) WeightLossPrimary else PrimaryBlue
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("btn_scan_food")
                ) {
                    Icon(
                        imageVector = Icons.Filled.PhotoCamera,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Scan Food",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 15.sp
                        )
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    androidx.compose.material3.HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        color = if (isWeightLoss) WeightLossDivider else CardBorderColor
                    )
                    Text(
                        text = "  OR  ",
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = if (isWeightLoss) WeightLossTextMuted else SecondaryTextColor,
                            fontSize = 12.sp
                        )
                    )
                    androidx.compose.material3.HorizontalDivider(
                        modifier = Modifier.weight(1f),
                        color = if (isWeightLoss) WeightLossDivider else CardBorderColor
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                FoodEntryOptionRow(
                    icon = Icons.Filled.Search,
                    iconTint = if (isWeightLoss) WeightLossSecondary else HealthcareTeal,
                    title = "Search Food",
                    subtitle = "Find a meal from our food database",
                    onClick = { startAnalysis("Searching for your food...") },
                    testTag = "btn_search_food",
                    isWeightLoss = isWeightLoss
                )

                Spacer(modifier = Modifier.height(12.dp))

                FoodEntryOptionRow(
                    icon = Icons.Filled.Mic,
                    iconTint = if (isWeightLoss) WeightLossPrimary else PrimaryBlue,
                    title = "Voice Input",
                    subtitle = "Tell us what you ate",
                    onClick = { startAnalysis("Listening and analyzing...") },
                    testTag = "btn_voice_input",
                    isWeightLoss = isWeightLoss
                )

                Spacer(modifier = Modifier.height(12.dp))

                FoodEntryOptionRow(
                    icon = Icons.Filled.AddPhotoAlternate,
                    iconTint = if (isWeightLoss) WeightLossSecondary else HealthcareTeal,
                    title = "Gallery / Add Photo",
                    subtitle = "Choose a photo from your gallery",
                    onClick = {
                        galleryLauncher.launch(
                            androidx.activity.result.PickVisualMediaRequest(
                                ActivityResultContracts.PickVisualMedia.ImageOnly
                            )
                        )
                    },
                    testTag = "btn_gallery_add_photo",
                    isWeightLoss = isWeightLoss
                )

                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Composable
private fun FoodEntryOptionRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconTint: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    testTag: String,
    isWeightLoss: Boolean = false
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            if (isWeightLoss) WeightLossBorder else CardBorderColor
        ),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = iconTint.copy(alpha = 0.12f),
                modifier = Modifier.size(40.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = if (isWeightLoss) WeightLossTextPrimary else PrimaryTextColor,
                        fontSize = 14.sp
                    )
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = if (isWeightLoss) WeightLossTextSecondary else SecondaryTextColor,
                        fontSize = 12.sp
                    )
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = null,
                tint = if (isWeightLoss) WeightLossTextMuted else SecondaryTextColor,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}
