package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.theme.WeightLossBorder
import com.example.ui.theme.WeightLossPrimary
import com.example.ui.theme.WeightLossSecondary
import com.example.ui.theme.WeightLossSurfaceElevated
import com.example.ui.theme.WeightLossTextMuted
import com.example.ui.theme.WeightLossTextPrimary
import com.example.ui.theme.WeightLossTextSecondary

// ============================================================================
// DAILY ANALYSIS HISTORY — Weight Loss module only.
//
// Implements the 3 approved UX/UI reference screens: a daily nutrition ring
// + macro summary, a chronological "journal" of scanned meals (grouped by
// Breakfast / Lunch / Dinner / Snack, expandable for full AI detail), and a
// closing "VitaAI Daily Reflection" card.
//
// Entirely read-only. All figures come from the existing food-analysis data
// (TemporaryFoodHistoryManager) and existing daily targets
// (PermanentHistoryManager) via DailyAnalysisHistoryViewModel — no new
// storage is introduced and no other screen is touched.
// ============================================================================

private val ScreenBackground = Color(0xFFF6FAF7)
private val CardBorder = WeightLossBorder
private val ProteinChipBg = Color(0xFFFFF3E0)
private val ProteinChipText = Color(0xFFB4690E)
private val CarbChipBg = Color(0xFFE6F4EC)
private val CarbChipText = WeightLossPrimary
private val FatChipBg = Color(0xFFEFF7F2)
private val FatChipText = Color(0xFF2E8B6B)
private val FiberChipBg = Color(0xFFE6F4EC)
private val FiberChipText = WeightLossPrimary
private val WaterChipBg = Color(0xFFFDECEC)
private val WaterChipText = Color(0xFFC65454)
private val AiCompletePillBg = Color(0xFFE6F4EC)
private val AiCompletePillText = WeightLossPrimary
private val JournalLabelColor = WeightLossSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DailyAnalysisHistoryScreen(
    onBack: () -> Unit,
    onNavigate: (String) -> Unit = {},
    viewModel: DailyAnalysisHistoryViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val expandedIds by viewModel.expandedIds.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    var showSearch by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White)
                    .padding(horizontal = 12.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier
                            .size(36.dp)
                            .testTag("btn_daily_history_back")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = WeightLossTextPrimary
                        )
                    }

                    Text(
                        text = "Daily Analysis History",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp,
                            color = WeightLossTextPrimary
                        ),
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center
                    )

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { /* Date navigation — read-only, today's journal shown */ },
                            modifier = Modifier
                                .size(36.dp)
                                .testTag("btn_daily_history_calendar")
                        ) {
                            Icon(
                                imageVector = Icons.Default.CalendarToday,
                                contentDescription = "Calendar",
                                tint = WeightLossTextPrimary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        IconButton(
                            onClick = {
                                showSearch = !showSearch
                                if (!showSearch) viewModel.updateSearchQuery("")
                            },
                            modifier = Modifier
                                .size(36.dp)
                                .testTag("btn_daily_history_search")
                        ) {
                            Icon(
                                imageVector = if (showSearch) Icons.Default.Close else Icons.Default.Search,
                                contentDescription = if (showSearch) "Close search" else "Search",
                                tint = WeightLossTextPrimary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                AnimatedVisibility(visible = showSearch) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { viewModel.updateSearchQuery(it) },
                        placeholder = { Text("Search meals…", fontSize = 13.sp) },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = WeightLossPrimary,
                            unfocusedBorderColor = CardBorder
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                            .testTag("field_daily_history_search")
                    )
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onNavigate(com.example.navigation.Screen.FoodAnalysis.route) },
                shape = CircleShape,
                containerColor = Color.Black,
                contentColor = Color.White,
                modifier = Modifier.testTag("fab_scan_food_daily_analysis_history")
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Scan Food",
                    tint = Color.White
                )
            }
        },
        containerColor = ScreenBackground,
        modifier = Modifier.testTag("daily_analysis_history_screen")
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            item {
                DailyNutritionSummaryCard(uiState = uiState)
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "CHRONOLOGICAL JOURNAL",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            letterSpacing = 1.sp,
                            color = JournalLabelColor
                        )
                    )
                }
            }

            if (uiState.sections.isEmpty()) {
                item {
                    EmptyJournalCard()
                }
            } else {
                uiState.sections.forEach { section ->
                    item {
                        Text(
                            text = section.category,
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = WeightLossTextPrimary
                            )
                        )
                    }
                    section.entries.forEach { entry ->
                        item(key = entry.item.id) {
                            DailyMealEntryCard(
                                entry = entry,
                                isExpanded = expandedIds.contains(entry.item.id),
                                onToggle = { viewModel.toggleExpanded(entry.item.id) }
                            )
                        }
                    }
                }
            }

            item {
                DailyReflectionCard(uiState = uiState)
            }

            item { Spacer(modifier = Modifier.height(8.dp)) }
        }
    }
}

@Composable
@OptIn(ExperimentalLayoutApi::class)
private fun DailyNutritionSummaryCard(uiState: DailyAnalysisHistoryUiState) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, CardBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(
                        text = "DAILY NUTRITION",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            letterSpacing = 1.sp,
                            color = JournalLabelColor
                        )
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = uiState.headline,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = WeightLossTextPrimary
                        )
                    )
                }

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = WeightLossSurfaceElevated
                ) {
                    Text(
                        text = "${uiState.analysesCount} analyses",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            color = WeightLossPrimary
                        ),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier.size(84.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        progress = { uiState.caloriePercent / 100f },
                        modifier = Modifier.fillMaxSize(),
                        color = WeightLossPrimary,
                        trackColor = WeightLossPrimary.copy(alpha = 0.12f),
                        strokeWidth = 7.dp
                    )
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${uiState.caloriePercent}%",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 18.sp,
                                color = WeightLossTextPrimary
                            )
                        )
                        Text(
                            text = "goal",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 9.sp,
                                color = WeightLossTextMuted
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.width(18.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            text = "${uiState.totalCalories}",
                            style = MaterialTheme.typography.headlineSmall.copy(
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 24.sp,
                                color = WeightLossTextPrimary
                            )
                        )
                        Text(
                            text = " kcal",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontSize = 14.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = WeightLossTextSecondary
                            ),
                            modifier = Modifier.padding(bottom = 3.dp)
                        )
                    }
                    Text(
                        text = "of ${uiState.calorieTarget} kcal daily target",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 12.sp,
                            color = WeightLossTextSecondary
                        )
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.AutoAwesome,
                            contentDescription = null,
                            tint = WeightLossPrimary,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = uiState.goalStatusText,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = WeightLossPrimary
                            )
                        )
                    }
                }
            }

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                maxItemsInEachRow = 3
            ) {
                NutrientStatChip(
                    label = "Protein",
                    value = "${uiState.totalProteinG}g",
                    bg = ProteinChipBg,
                    text = ProteinChipText,
                    modifier = Modifier.weight(1f)
                )
                NutrientStatChip(
                    label = "Carbs",
                    value = "${uiState.totalCarbsG}g",
                    bg = CarbChipBg,
                    text = CarbChipText,
                    modifier = Modifier.weight(1f)
                )
                NutrientStatChip(
                    label = "Fat",
                    value = "${uiState.totalFatG}g",
                    bg = FatChipBg,
                    text = FatChipText,
                    modifier = Modifier.weight(1f)
                )
                NutrientStatChip(
                    label = "Fiber",
                    value = "${uiState.totalFiberG}g",
                    bg = FiberChipBg,
                    text = FiberChipText,
                    modifier = Modifier.weight(1f)
                )
                NutrientStatChip(
                    label = "Water",
                    value = "${formatLiters(uiState.waterLiters)}L",
                    bg = WaterChipBg,
                    text = WaterChipText,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun NutrientStatChip(
    label: String,
    value: String,
    bg: Color,
    text: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = bg,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 10.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = text.copy(alpha = 0.85f)
                )
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = text
                )
            )
        }
    }
}

@Composable
private fun EmptyJournalCard() {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(1.dp, CardBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "📓", fontSize = 40.sp)
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "No analyses yet today",
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = WeightLossTextPrimary
                )
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Scanned meals will appear here as a chronological journal.",
                style = MaterialTheme.typography.bodySmall.copy(
                    fontSize = 12.sp,
                    color = WeightLossTextSecondary,
                    textAlign = TextAlign.Center
                )
            )
        }
    }
}

@Composable
@OptIn(ExperimentalLayoutApi::class)
private fun DailyMealEntryCard(
    entry: DailyMealEntry,
    isExpanded: Boolean,
    onToggle: () -> Unit
) {
    val item = entry.item
    val scoreColor = Color(item.scoreColorHex)
    val scoreLabel = when {
        item.score >= 85 -> "Excellent balance"
        item.score >= 70 -> "Healthy choice"
        item.score >= 50 -> "Balanced"
        else -> "Needs improvement"
    }

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, CardBorder),
        modifier = Modifier
            .fillMaxWidth()
            .animateContentSize()
            .clickable { onToggle() }
            .testTag("card_daily_meal_${item.id}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(WeightLossSurfaceElevated),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = item.emoji, fontSize = 26.sp)
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = item.foodName,
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = WeightLossTextPrimary
                            ),
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = AiCompletePillBg
                        ) {
                            Text(
                                text = "AI complete",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 9.sp,
                                    color = AiCompletePillText
                                ),
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Text(
                        text = entry.servingLabel,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 11.sp,
                            color = WeightLossTextSecondary
                        )
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Outlined.AccessTime,
                    contentDescription = null,
                    tint = WeightLossTextMuted,
                    modifier = Modifier.size(12.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = entry.timeLabel,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 11.sp,
                        color = WeightLossTextMuted
                    )
                )
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                MacroPill("${entry.calories} kcal")
                MacroPill("P ${entry.proteinG}g")
                MacroPill("C ${entry.carbsG}g")
                MacroPill("F ${entry.fatG}g")
                if (entry.fiberG > 0) MacroPill("Fiber ${entry.fiberG}g")
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = scoreColor.copy(alpha = 0.12f)
                    ) {
                        Text(
                            text = "${item.score}/100",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                color = scoreColor
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = scoreLabel,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = WeightLossTextSecondary
                        )
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.testTag("toggle_daily_meal_${item.id}")
                ) {
                    Text(
                        text = if (isExpanded) "Hide AI insight" else "View AI insight & details",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = WeightLossPrimary
                        )
                    )
                    Icon(
                        imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                        contentDescription = null,
                        tint = WeightLossPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            AnimatedVisibility(
                visible = isExpanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                DailyMealExpandedDetail(entry = entry)
            }
        }
    }
}

@Composable
private fun MacroPill(text: String) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = WeightLossSurfaceElevated
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = WeightLossTextSecondary
            ),
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

@Composable
@OptIn(ExperimentalLayoutApi::class)
private fun DailyMealExpandedDetail(entry: DailyMealEntry) {
    val item = entry.item
    val scoreColor = Color(item.scoreColorHex)
    val insight = item.aiNutritionInsight
        ?: "Balanced meal with good nutrient intake. Consider adding more vegetables for extra fiber."
    val ingredients = item.ingredients.split(",").map { it.trim() }.filter { it.isNotEmpty() }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Nutrition score card
        Card(
            shape = RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = scoreColor.copy(alpha = 0.06f)),
            border = androidx.compose.foundation.BorderStroke(1.dp, scoreColor.copy(alpha = 0.25f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Nutrition score ${item.score}/100",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = WeightLossTextPrimary
                        )
                    )
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = scoreColor
                    ) {
                        Text(
                            text = if (item.score >= 70) "Healthy choice" else "Room to improve",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp,
                                color = Color.White
                            ),
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
                Text(
                    text = insight,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 12.sp,
                        color = WeightLossTextSecondary,
                        lineHeight = 17.sp
                    )
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SuggestionChip(text = "Add vegetables")
                    SuggestionChip(text = "Drink more water")
                }
            }
        }

        // Analysis details (detected ingredients + AI note)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = "ANALYSIS DETAILS",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 10.sp,
                    letterSpacing = 0.8.sp,
                    color = WeightLossTextMuted
                )
            )

            if (ingredients.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "DETECTED INGREDIENTS",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 9.sp,
                            color = WeightLossTextMuted
                        )
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        ingredients.forEach { ingredient ->
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = WeightLossSurfaceElevated
                            ) {
                                Text(
                                    text = ingredient,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontSize = 11.sp,
                                        color = WeightLossTextPrimary
                                    ),
                                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "AI NOTE",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 9.sp,
                        color = WeightLossTextMuted
                    )
                )
                Text(
                    text = item.aiRecommendation ?: insight,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 12.sp,
                        color = WeightLossTextSecondary,
                        lineHeight = 17.sp
                    )
                )
            }
        }

        Column {
            Text(
                text = "Analysis completed • ${item.scanTimestamp}",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 10.sp,
                    color = WeightLossTextMuted
                )
            )
            Text(
                text = "Micronutrient estimate available",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 10.sp,
                    color = WeightLossTextMuted
                )
            )
        }
    }
}

@Composable
private fun SuggestionChip(text: String) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, CardBorder)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall.copy(
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = WeightLossTextSecondary
            ),
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
        )
    }
}

@Composable
private fun DailyReflectionCard(uiState: DailyAnalysisHistoryUiState) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = WeightLossPrimary),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.18f),
                    modifier = Modifier.size(30.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Outlined.AutoAwesome,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "VitaAI Daily Reflection",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.85f)
                    )
                )
            }

            Text(
                text = uiState.reflectionTitle,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.White
                )
            )

            Text(
                text = uiState.reflectionBody,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontSize = 12.5.sp,
                    color = Color.White.copy(alpha = 0.9f),
                    lineHeight = 18.sp
                )
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.WaterDrop,
                            contentDescription = null,
                            tint = Color.White.copy(alpha = 0.85f),
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Nutrition Quality",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 10.sp,
                                color = Color.White.copy(alpha = 0.75f)
                            )
                        )
                    }
                    Text(
                        text = uiState.qualityLabel,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = Color.White
                        )
                    )
                    Text(
                        text = uiState.qualitySubLabel,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 10.sp,
                            color = Color.White.copy(alpha = 0.75f)
                        )
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Outlined.AutoAwesome,
                            contentDescription = null,
                            tint = Color.White.copy(alpha = 0.85f),
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Daily Goal",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 10.sp,
                                color = Color.White.copy(alpha = 0.75f)
                            )
                        )
                    }
                    Text(
                        text = uiState.goalStatusText,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = Color.White
                        )
                    )
                    Text(
                        text = "${uiState.caloriePercent}% of caloric target",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 10.sp,
                            color = Color.White.copy(alpha = 0.75f)
                        )
                    )
                }
            }
        }
    }
}

private fun formatLiters(value: Double): String {
    val rounded = (value * 10).let { kotlin.math.round(it) } / 10.0
    return if (rounded == rounded.toLong().toDouble()) rounded.toLong().toString() else rounded.toString()
}
