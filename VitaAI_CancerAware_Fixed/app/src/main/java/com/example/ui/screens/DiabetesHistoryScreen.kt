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
import androidx.compose.material.icons.filled.Bloodtype
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.MonitorHeart
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navigation.Screen
import com.example.ui.components.AppBottomBar

// ---------------------------------------------------------------------------
// Diabetes History — dedicated visual identity ("Stable Blue Clinical").
// Goal-specific, reached only from the shared bottom-nav "History" tab when
// the active goal is DIABETES_FRIENDLY (see the branch in AppNavGraph).
// Does not touch the Cancer-Aware HistoryScreen or the Weight Loss History
// screen/colors.
// ---------------------------------------------------------------------------
private val DBHPrimary = Color(0xFF1E5F8C)
private val DBHSecondary = Color(0xFF3F8E86)
private val DBHAccent = Color(0xFFC99A44)
private val DBHBackground = Color(0xFFF4F7F9)
private val DBHSurface = Color(0xFFFFFFFF)
private val DBHPrimaryText = Color(0xFF1F2A33)
private val DBHSecondaryText = Color(0xFF5C6B75)
private val DBHSuccess = Color(0xFF4C8B5A)
private val DBHWarning = Color(0xFFD9A441)
private val DBHHigh = Color(0xFFC1483D)
private val DBHDivider = Color(0xFFE1E8ED)

@Composable
fun DiabetesHistoryScreen(
    viewModel: DiabetesHistoryViewModel,
    onNavigate: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        bottomBar = {
            AppBottomBar(
                currentRoute = Screen.History.route,
                onNavigate = onNavigate,
                activeColor = DBHPrimary
            )
        },
        containerColor = DBHBackground,
        modifier = Modifier.testTag("diabetes_history_screen")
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
                DBHTopBar()
            }

            if (uiState.records.isEmpty()) {
                item {
                    DBHEmptyState()
                }
            } else {
                items(uiState.records, key = { it.id }) { record ->
                    DBHDailyCard(
                        record = record,
                        onToggleExpand = { viewModel.onToggleRecordExpanded(record.id) }
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun DBHTopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("db_history_top_bar"),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "History",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = DBHPrimaryText,
                    fontSize = 26.sp
                )
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "Your diabetes-friendly journey",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = DBHSecondaryText,
                    fontSize = 13.sp
                )
            )
        }

        Surface(
            shape = RoundedCornerShape(12.dp),
            color = DBHSurface,
            border = BorderStroke(1.dp, DBHDivider),
            modifier = Modifier
                .size(40.dp)
                .clickable { /* Calendar picker */ }
                .testTag("btn_db_history_calendar")
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Default.CalendarMonth,
                    contentDescription = "Open calendar",
                    tint = DBHPrimary,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun DBHDailyCard(
    record: DBHDailyRecord,
    onToggleExpand: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggleExpand)
            .testTag("card_db_history_${record.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = DBHSurface),
        border = BorderStroke(1.dp, DBHDivider),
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
                            color = DBHPrimaryText,
                            fontSize = 15.sp
                        )
                    )
                    Text(
                        text = "${record.dayOfWeekLabel} · ${record.mealsLoggedCount} meals logged",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = DBHSecondaryText,
                            fontSize = 11.sp
                        )
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    DBHStatusBadge(status = record.status)
                    Icon(
                        imageVector = if (record.isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = if (record.isExpanded) "Collapse" else "Expand",
                        tint = DBHSecondaryText,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Four compact daily metrics
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                DBHMetricChip(icon = Icons.Filled.Bloodtype, value = "${record.glucoseValue}", unit = "mg/dL · Glucose")
                DBHMetricChip(icon = Icons.Filled.Restaurant, value = "${record.mealsLoggedCount}", unit = "logged · Meals")
                DBHMetricChip(icon = Icons.Filled.WaterDrop, value = "${record.waterLiters}L", unit = "Water")
                DBHMetricChip(icon = Icons.Filled.DirectionsWalk, value = "${record.activityMinutes}m", unit = "Activity")
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = record.summaryLabel,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = DBHSecondaryText,
                        fontSize = 11.sp
                    )
                )
                Text(
                    text = record.summaryValue,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = DBHPrimary,
                        fontSize = 13.sp
                    )
                )
            }

            AnimatedVisibility(
                visible = record.isExpanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                DBHExpandedDailyDetails(record = record)
            }
        }
    }
}

@Composable
private fun DBHStatusBadge(status: DBHDayStatus) {
    val (bg, fg) = when (status) {
        DBHDayStatus.COMPLETE -> DBHSuccess.copy(alpha = 0.14f) to DBHSuccess
        DBHDayStatus.ON_TARGET -> DBHSecondary.copy(alpha = 0.14f) to DBHSecondary
        DBHDayStatus.NEEDS_ATTENTION -> DBHWarning.copy(alpha = 0.16f) to DBHWarning
    }
    Surface(shape = RoundedCornerShape(8.dp), color = bg) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            if (status == DBHDayStatus.COMPLETE) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = fg,
                    modifier = Modifier.size(12.dp)
                )
            }
            Text(
                text = status.label,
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
private fun DBHMetricChip(
    icon: ImageVector,
    value: String,
    unit: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = DBHPrimary,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.Bold,
                color = DBHPrimaryText,
                fontSize = 12.sp
            )
        )
        Text(
            text = unit,
            style = MaterialTheme.typography.bodySmall.copy(
                color = DBHSecondaryText,
                fontSize = 9.sp
            ),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun DBHExpandedDailyDetails(record: DBHDailyRecord) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("db_history_expanded_${record.id}"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        HorizontalDivider(color = DBHDivider)

        Text(
            text = "Daily details",
            style = MaterialTheme.typography.labelLarge.copy(
                fontWeight = FontWeight.Bold,
                color = DBHSecondaryText,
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
                        text = "${meal.mealLabel} — ${meal.name}",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = DBHPrimaryText,
                            fontSize = 12.sp
                        )
                    )
                    Text(
                        text = "${meal.calories} kcal · GI ${meal.glycemicIndex}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = DBHSecondaryText,
                            fontSize = 10.sp
                        )
                    )
                }
            }
        }

        if (record.glucoseReadings.isNotEmpty()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Glucose readings",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = DBHSecondaryText,
                        fontSize = 12.sp
                    )
                )
                Text(
                    text = "${record.glucoseReadings.size} logged",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = DBHSecondaryText,
                        fontSize = 10.sp
                    )
                )
            }

            record.glucoseReadings.forEach { reading ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${reading.timeLabel} — ${reading.valueMgDl} mg/dL",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = DBHPrimaryText,
                            fontSize = 12.sp
                        )
                    )
                    DBHReadingLevelPill(level = reading.level)
                }
            }
        }

        if (record.timeInRangePercent != null || record.dailyGoalPercent != null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                record.timeInRangePercent?.let {
                    DBHStatBox(modifier = Modifier.weight(1f), label = "Time in range", value = "$it%")
                }
                record.dailyGoalPercent?.let {
                    DBHStatBox(modifier = Modifier.weight(1f), label = "Daily goal", value = "$it%")
                }
            }
        }

        if (record.aiRecommendation.isNotBlank()) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = DBHSecondary.copy(alpha = 0.10f),
                border = BorderStroke(1.dp, DBHSecondary.copy(alpha = 0.20f))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = "AI recommendation",
                        tint = DBHSecondary,
                        modifier = Modifier.size(16.dp)
                    )
                    Column {
                        Text(
                            text = "AI recommendation",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = DBHSecondary,
                                fontSize = 11.sp
                            )
                        )
                        Text(
                            text = record.aiRecommendation,
                            style = MaterialTheme.typography.bodySmall.copy(
                                color = DBHSecondaryText,
                                fontSize = 11.sp,
                                lineHeight = 15.sp
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DBHReadingLevelPill(level: DBHGlucoseLevel) {
    val (bg, fg) = when (level) {
        DBHGlucoseLevel.IN_RANGE -> DBHSuccess.copy(alpha = 0.14f) to DBHSuccess
        DBHGlucoseLevel.MODERATE -> DBHWarning.copy(alpha = 0.16f) to DBHWarning
        DBHGlucoseLevel.HIGH -> DBHHigh.copy(alpha = 0.14f) to DBHHigh
    }
    Surface(shape = RoundedCornerShape(8.dp), color = bg) {
        Text(
            text = level.label,
            style = MaterialTheme.typography.labelSmall.copy(
                color = fg,
                fontWeight = FontWeight.Bold,
                fontSize = 10.sp
            ),
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}

@Composable
private fun DBHStatBox(
    modifier: Modifier = Modifier,
    label: String,
    value: String
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = DBHBackground,
        border = BorderStroke(1.dp, DBHDivider)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = DBHPrimary,
                    fontSize = 16.sp
                )
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = DBHSecondaryText,
                    fontSize = 10.sp
                )
            )
        }
    }
}

@Composable
private fun DBHEmptyState() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("db_history_empty_state"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = DBHSurface),
        border = BorderStroke(1.dp, DBHDivider),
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
                    .background(DBHPrimary.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.MonitorHeart,
                    contentDescription = null,
                    tint = DBHPrimary,
                    modifier = Modifier.size(22.dp)
                )
            }
            Text(
                text = "No history yet",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = DBHPrimaryText,
                    fontSize = 15.sp
                )
            )
            Text(
                text = "Start logging glucose readings or meals to build your history.",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = DBHSecondaryText,
                    fontSize = 12.sp
                ),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = DBHPrimary,
                    modifier = Modifier
                        .clickable { /* Navigate to glucose logging entry point */ }
                        .testTag("btn_db_history_log_glucose")
                ) {
                    Text(
                        text = "Log Glucose",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 13.sp
                        ),
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp)
                    )
                }
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = DBHSurface,
                    border = BorderStroke(1.dp, DBHDivider),
                    modifier = Modifier
                        .clickable { /* Navigate to meal logging entry point */ }
                        .testTag("btn_db_history_add_meal")
                ) {
                    Text(
                        text = "Add Meal",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = DBHPrimaryText,
                            fontSize = 13.sp
                        ),
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp)
                    )
                }
            }
        }
    }
}
