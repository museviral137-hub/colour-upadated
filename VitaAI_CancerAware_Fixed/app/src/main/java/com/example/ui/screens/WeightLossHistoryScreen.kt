package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Checklist
import androidx.compose.material.icons.outlined.DirectionsWalk
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navigation.Screen
import com.example.ui.components.AppBottomBar
import com.example.ui.theme.WeightLossBackground
import com.example.ui.theme.WeightLossBorder
import com.example.ui.theme.WeightLossError
import com.example.ui.theme.WeightLossInfo
import com.example.ui.theme.WeightLossPrimary
import com.example.ui.theme.WeightLossSuccess
import com.example.ui.theme.WeightLossSurface
import com.example.ui.theme.WeightLossTextMuted
import com.example.ui.theme.WeightLossTextPrimary
import com.example.ui.theme.WeightLossTextSecondary
import com.example.ui.theme.WeightLossWarning

/**
 * Weight Loss module — History destination.
 *
 * Approved, goal-specific implementation reached only from the shared
 * Bottom Navigation "History" tab when the active goal is WEIGHT_LOSS (see
 * the branch in AppNavGraph). Reuses [AppBottomBar] and the shared
 * [com.example.ui.theme] Weight Loss color tokens; does not touch the
 * Cancer-Aware HistoryScreen/HistoryViewModel.
 */
@Composable
fun WeightLossHistoryScreen(
    viewModel: WeightLossHistoryViewModel,
    onNavigate: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        bottomBar = {
            AppBottomBar(
                currentRoute = Screen.History.route,
                onNavigate = onNavigate,
                activeColor = WeightLossPrimary
            )
        },
        containerColor = WeightLossBackground,
        modifier = Modifier.testTag("weight_loss_history_screen")
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                WLHistoryTopBar()
            }

            item {
                WLHistoryStatsGrid(stats = uiState.stats)
            }

            item {
                WLHistorySearchBar(
                    query = uiState.searchQuery,
                    onQueryChange = viewModel::onSearchQueryChange
                )
            }

            item {
                WLHistoryFilterRow(
                    selectedRange = uiState.selectedRange,
                    onRangeSelected = viewModel::onRangeFilterSelected,
                    monthLabel = uiState.selectedMonthLabel,
                    yearLabel = uiState.selectedYearLabel
                )
            }

            if (uiState.visibleRecords.isEmpty()) {
                item {
                    WLHistoryEmptyState()
                }
            } else {
                items(uiState.visibleRecords, key = { it.id }) { record ->
                    WLDailyHistoryCard(
                        record = record,
                        onToggleExpand = { viewModel.onToggleRecordExpanded(record.id) }
                    )
                }

                item {
                    WLMonthlyRecapCard(recap = uiState.monthlyRecap)
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun WLHistoryTopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("wl_history_top_bar"),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "History",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = WeightLossTextPrimary,
                    fontSize = 26.sp
                )
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "Your progress at a glance",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = WeightLossTextSecondary,
                    fontSize = 13.sp
                )
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = WeightLossSurface,
                border = BorderStroke(1.dp, WeightLossBorder),
                modifier = Modifier
                    .size(40.dp)
                    .clickable { /* Search focus handled by search bar below */ }
                    .testTag("btn_wl_history_search")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search history",
                        tint = WeightLossPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(12.dp),
                color = WeightLossSurface,
                border = BorderStroke(1.dp, WeightLossBorder),
                modifier = Modifier
                    .size(40.dp)
                    .clickable { /* Calendar / date-range picker */ }
                    .testTag("btn_wl_history_calendar")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = "Pick a date",
                        tint = WeightLossPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun WLHistoryStatsGrid(stats: WLHistoryStats) {
    Column(
        modifier = Modifier.testTag("wl_history_stats_grid"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "Progress at a glance",
            style = MaterialTheme.typography.labelLarge.copy(
                fontWeight = FontWeight.Bold,
                color = WeightLossTextSecondary,
                fontSize = 12.sp
            )
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            WLStatCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.CalendarMonth,
                iconTint = WeightLossPrimary,
                value = "${stats.daysTracked}",
                label = "Days tracked",
                caption = "of ${stats.daysGoal}-day goal"
            )
            WLStatCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.Bolt,
                iconTint = WeightLossWarning,
                value = "${stats.currentStreakDays} days",
                label = "Current streak",
                caption = "Keep your rhythm"
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            WLStatCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.Restaurant,
                iconTint = WeightLossInfo,
                value = "${stats.mealsLoggedTotal}",
                label = "Meals logged",
                caption = "${stats.mealsLoggedDailyAverage} daily average"
            )
            WLStatCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Default.MonitorWeight,
                iconTint = WeightLossError,
                value = "${stats.weightLostLb} lb",
                label = "Weight lost",
                caption = stats.weightLostSinceLabel
            )
        }
    }
}

@Composable
private fun WLStatCard(
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconTint: Color,
    value: String,
    label: String,
    caption: String
) {
    Card(
        modifier = modifier.testTag("wl_stat_card_${label.replace(' ', '_').lowercase()}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = WeightLossSurface),
        border = BorderStroke(1.dp, WeightLossBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = WeightLossTextPrimary,
                    fontSize = 19.sp
                )
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = WeightLossTextSecondary,
                    fontSize = 12.sp
                )
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = caption,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = WeightLossTextMuted,
                    fontSize = 10.sp
                )
            )
        }
    }
}

@Composable
private fun WLHistorySearchBar(
    query: String,
    onQueryChange: (String) -> Unit
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("field_wl_history_search"),
        placeholder = {
            Text(
                text = "Search by date, e.g. 18 Aug",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = WeightLossTextMuted,
                    fontSize = 13.sp
                )
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = null,
                tint = WeightLossTextMuted
            )
        },
        singleLine = true,
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = WeightLossPrimary,
            unfocusedBorderColor = WeightLossBorder,
            focusedContainerColor = WeightLossSurface,
            unfocusedContainerColor = WeightLossSurface
        )
    )
}

@Composable
private fun WLHistoryFilterRow(
    selectedRange: WLHistoryRangeFilter,
    onRangeSelected: (WLHistoryRangeFilter) -> Unit,
    monthLabel: String,
    yearLabel: String
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.testTag("wl_history_range_chips")
        ) {
            WLHistoryRangeFilter.entries.forEach { range ->
                val selected = range == selectedRange
                FilterChip(
                    selected = selected,
                    onClick = { onRangeSelected(range) },
                    label = {
                        Text(
                            text = range.label,
                            fontSize = 12.sp,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                        )
                    },
                    shape = RoundedCornerShape(20.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = WeightLossPrimary,
                        selectedLabelColor = Color.White,
                        containerColor = WeightLossSurface,
                        labelColor = WeightLossTextSecondary
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selected,
                        borderColor = WeightLossBorder,
                        selectedBorderColor = WeightLossPrimary
                    ),
                    modifier = Modifier.testTag("chip_wl_history_${range.name.lowercase()}")
                )
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.testTag("wl_history_month_year_chips")
        ) {
            WLPillDateChip(text = monthLabel)
            WLPillDateChip(text = yearLabel)
        }
    }
}

@Composable
private fun WLPillDateChip(text: String) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = WeightLossSurface,
        border = BorderStroke(1.dp, WeightLossBorder),
        modifier = Modifier.clickable { /* Opens date picker */ }
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = Icons.Default.CalendarMonth,
                contentDescription = null,
                tint = WeightLossPrimary,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.labelMedium.copy(
                    color = WeightLossTextPrimary,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 12.sp
                )
            )
        }
    }
}

@Composable
private fun WLDailyHistoryCard(
    record: WLDailyHistoryRecord,
    onToggleExpand: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggleExpand)
            .testTag("card_wl_history_${record.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = WeightLossSurface),
        border = BorderStroke(1.dp, WeightLossBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Header row: date + status badge + expand chevron
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(
                        text = record.dateLabel,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = WeightLossTextPrimary,
                            fontSize = 15.sp
                        )
                    )
                    Text(
                        text = "${record.dayOfWeekLabel} • ${record.mealsLogged} meals logged",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = WeightLossTextSecondary,
                            fontSize = 11.sp
                        )
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    WLStatusBadge(statusLabel = record.statusLabel, isComplete = record.isComplete)
                    Icon(
                        imageVector = if (record.isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = if (record.isExpanded) "Collapse" else "Expand",
                        tint = WeightLossTextMuted,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Summary metrics row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                WLMetricChip(icon = Icons.Outlined.LocalFireDepartment, value = "${record.caloriesTotal}", unit = "kcal")
                WLMetricChip(icon = Icons.Outlined.Checklist, value = "${record.proteinGrams}g", unit = "protein")
                WLMetricChip(icon = Icons.Outlined.WaterDrop, value = "${record.waterLiters}L", unit = "water")
                WLMetricChip(icon = Icons.Outlined.DirectionsWalk, value = "${record.exerciseMinutes}m", unit = "exercise")
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${record.weightLb} lb",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = WeightLossTextPrimary,
                        fontSize = 13.sp
                    )
                )
                val changeColor = if (record.weightChangeLb <= 0) WeightLossSuccess else WeightLossWarning
                val changeText = if (record.weightChangeLb <= 0) {
                    "${record.weightChangeLb} lb"
                } else {
                    "+${record.weightChangeLb} lb"
                }
                Text(
                    text = changeText,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = changeColor,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 11.sp
                    )
                )
            }

            AnimatedVisibility(
                visible = record.isExpanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                WLExpandedDailyDetails(record = record, onHide = onToggleExpand)
            }
        }
    }
}

@Composable
private fun WLStatusBadge(statusLabel: String, isComplete: Boolean) {
    val (bg, fg) = when {
        isComplete -> WeightLossSuccess.copy(alpha = 0.14f) to WeightLossSuccess
        statusLabel == "On target" -> WeightLossPrimary.copy(alpha = 0.12f) to WeightLossPrimary
        else -> WeightLossWarning.copy(alpha = 0.14f) to WeightLossWarning
    }
    Surface(shape = RoundedCornerShape(8.dp), color = bg) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            if (isComplete) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = fg,
                    modifier = Modifier.size(12.dp)
                )
            }
            Text(
                text = statusLabel,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = fg,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp
                )
            )
        }
    }
}

@Composable
private fun WLMetricChip(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    value: String,
    unit: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = WeightLossPrimary,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.Bold,
                color = WeightLossTextPrimary,
                fontSize = 12.sp
            )
        )
        Text(
            text = unit,
            style = MaterialTheme.typography.bodySmall.copy(
                color = WeightLossTextMuted,
                fontSize = 9.sp
            )
        )
    }
}

@Composable
private fun WLExpandedDailyDetails(
    record: WLDailyHistoryRecord,
    onHide: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("wl_history_expanded_${record.id}"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        androidx.compose.material3.HorizontalDivider(color = WeightLossBorder)

        Text(
            text = "Daily details",
            style = MaterialTheme.typography.labelLarge.copy(
                fontWeight = FontWeight.Bold,
                color = WeightLossTextSecondary,
                fontSize = 12.sp
            )
        )

        record.meals.forEach { meal ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${meal.category} — ${meal.name}",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = WeightLossTextPrimary,
                            fontSize = 12.sp
                        )
                    )
                    Text(
                        text = "Protein ${meal.proteinGrams}g • Fat ${meal.fatGrams}g • Carbs ${meal.carbsGrams}g",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = WeightLossTextMuted,
                            fontSize = 10.sp
                        )
                    )
                }
                Text(
                    text = "${meal.calories} kcal",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = WeightLossTextPrimary,
                        fontSize = 12.sp
                    )
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Water intake: ${record.waterLiters}L",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = WeightLossTextSecondary,
                    fontSize = 11.sp
                )
            )
            Text(
                text = "Weekly trend: ${record.weeklyTrendText}",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = WeightLossTextSecondary,
                    fontSize = 11.sp
                )
            )
        }

        if (record.aiRecommendation.isNotBlank()) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = WeightLossPrimary.copy(alpha = 0.08f),
                border = BorderStroke(1.dp, WeightLossPrimary.copy(alpha = 0.18f))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = "AI recommendation",
                        tint = WeightLossPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                    Column {
                        Text(
                            text = "AI recommendation",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = WeightLossPrimary,
                                fontSize = 11.sp
                            )
                        )
                        Text(
                            text = record.aiRecommendation,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = WeightLossTextSecondary,
                                fontSize = 11.sp,
                                lineHeight = 15.sp
                            )
                        )
                    }
                }
            }
        }

        Surface(
            shape = RoundedCornerShape(12.dp),
            color = WeightLossSurface,
            border = BorderStroke(1.dp, WeightLossBorder),
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onHide)
                .testTag("btn_wl_history_hide_details_${record.id}")
        ) {
            Text(
                text = "Hide details",
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = WeightLossTextSecondary,
                    fontSize = 12.sp
                ),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp)
            )
        }
    }
}

@Composable
private fun WLMonthlyRecapCard(recap: WLMonthlyRecap) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("card_wl_monthly_recap"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(WeightLossPrimary, WeightLossPrimary.copy(alpha = 0.85f))
                    ),
                    shape = RoundedCornerShape(20.dp)
                )
                .padding(18.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = recap.monthLabel,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 15.sp
                    )
                )
                Text(
                    text = "A month of steady choices",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 11.sp
                    )
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    WLRecapMetric(value = "${recap.daysComplete}/${recap.daysInPeriod}", label = "days complete")
                    WLRecapMetric(value = "${recap.avgCaloriesKcal}", label = "avg calories")
                    WLRecapMetric(value = "${recap.avgProteinGrams}g", label = "avg protein")
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    WLRecapMetric(value = "${recap.avgWaterLiters}L", label = "avg water")
                    WLRecapMetric(value = "${recap.workoutsCount}", label = "workouts")
                    WLRecapMetric(value = "-${recap.lbLost} lb", label = "lost")
                }

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Monthly completion",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color.White.copy(alpha = 0.85f),
                                fontSize = 10.sp
                            )
                        )
                        Text(
                            text = "${recap.completionPercent}%",
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp
                            )
                        )
                    }
                    LinearProgressIndicator(
                        progress = { recap.completionPercent / 100f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp),
                        color = Color.White,
                        trackColor = Color.White.copy(alpha = 0.25f)
                    )
                }
            }
        }
    }
}

@Composable
private fun WLRecapMetric(value: String, label: String) {
    Column {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                color = Color.White,
                fontSize = 16.sp
            )
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall.copy(
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 10.sp
            )
        )
    }
}

@Composable
private fun WLHistoryEmptyState() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("wl_history_empty_state"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = WeightLossSurface),
        border = BorderStroke(1.dp, WeightLossBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(WeightLossPrimary.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.FavoriteBorder,
                    contentDescription = null,
                    tint = WeightLossPrimary,
                    modifier = Modifier.size(22.dp)
                )
            }
            Text(
                text = "No history yet?",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = WeightLossTextPrimary,
                    fontSize = 15.sp
                )
            )
            Text(
                text = "Your daily records will collect here, ready to celebrate every healthy choice.",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = WeightLossTextSecondary,
                    fontSize = 12.sp
                ),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = WeightLossPrimary,
                modifier = Modifier
                    .clickable { /* Navigate to today's tracking entry point */ }
                    .testTag("btn_wl_history_start_tracking")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 22.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Start Tracking",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 13.sp
                        )
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}
