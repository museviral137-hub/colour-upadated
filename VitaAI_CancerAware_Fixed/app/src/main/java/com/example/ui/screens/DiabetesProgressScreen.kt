package com.example.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.automirrored.filled.ShowChart
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.navigation.Screen
import com.example.ui.components.AppBottomBar
import com.example.ui.theme.DiabetesAccent
import com.example.ui.theme.DiabetesBackground
import com.example.ui.theme.DiabetesDivider
import com.example.ui.theme.DiabetesHigh
import com.example.ui.theme.DiabetesPrimary
import com.example.ui.theme.DiabetesSecondary
import com.example.ui.theme.DiabetesSuccess
import com.example.ui.theme.DiabetesSurface
import com.example.ui.theme.DiabetesTextPrimary
import com.example.ui.theme.DiabetesTextSecondary

// ---------------------------------------------------------------------------
// Diabetes Progress — "Stable Blue Clinical" visual identity.
// Progress = Trends + Analysis for the Diabetes-Friendly goal. Reached only
// from the shared bottom-nav "Progress" tab when the active goal is
// DIABETES_FRIENDLY (see the branch in ProgressScreen). Does not touch the
// Cancer-Aware ProgressScreen content or the Weight Loss Progress screen.
// There is no separate Analysis page/tab — this single scannable page is it.
// ---------------------------------------------------------------------------

@Composable
fun DiabetesProgressScreen(
    data: DiabetesProgressData,
    onNavigate: (String) -> Unit
) {
    var selectedPeriod by remember { mutableStateOf(data.selectedPeriod) }

    Scaffold(
        bottomBar = {
            AppBottomBar(
                currentRoute = Screen.Progress.route,
                onNavigate = onNavigate,
                activeColor = DiabetesPrimary
            )
        },
        containerColor = DiabetesBackground,
        modifier = Modifier.testTag("diabetes_progress_screen")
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
                DBPTopBar()
            }
            item {
                DBPPeriodSelector(
                    periods = data.periods,
                    selected = selectedPeriod,
                    onSelect = { selectedPeriod = it }
                )
            }
            item { DBPAverageGlucoseCard(data) }
            item { DBPTimeInRangeCard(data) }
            item { DBPGlucoseStatisticsSection(data) }
            item { DBPNutritionProgressCard(data) }
            item { DBPComparisonCard(data) }
            item { DBPDailyConsistencyCard(data) }
            item { DBPGoalsCard(data) }
            item { DBPAiInsightCard(data, onNavigate) }
            item { DBPTrackingStreakCard(data) }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun DBPTopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("db_progress_top_bar"),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Progress",
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = DiabetesTextPrimary,
                    fontSize = 26.sp
                )
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "Your health trends over time",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = DiabetesTextSecondary,
                    fontSize = 13.sp
                )
            )
        }

        Surface(
            shape = RoundedCornerShape(12.dp),
            color = DiabetesSurface,
            border = BorderStroke(1.dp, DiabetesDivider),
            modifier = Modifier
                .size(40.dp)
                .clickable { /* Calendar picker */ }
                .testTag("btn_db_progress_calendar")
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Filled.CalendarMonth,
                    contentDescription = "Open calendar",
                    tint = DiabetesPrimary,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun DBPPeriodSelector(
    periods: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = DiabetesSurface,
        border = BorderStroke(1.dp, DiabetesDivider),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("db_progress_period_selector")
    ) {
        Row(
            modifier = Modifier.padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            periods.forEach { period ->
                val isSelected = period == selected
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clickable { onSelect(period) }
                        .testTag("btn_db_progress_period_${period.replace(" ", "_")}"),
                    shape = RoundedCornerShape(10.dp),
                    color = if (isSelected) DiabetesPrimary else Color.Transparent
                ) {
                    Text(
                        text = period,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) Color.White else DiabetesTextSecondary,
                            fontSize = 12.sp
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 9.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun DBPAverageGlucoseCard(data: DiabetesProgressData) {
    DBPCard(testTag = "card_db_progress_average_glucose") {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column {
                Text(
                    text = "Average Glucose",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = DiabetesTextSecondary,
                        fontSize = 13.sp
                    )
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = "${data.averageGlucose}",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = DiabetesTextPrimary,
                            fontSize = 32.sp
                        )
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "mg/dL",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = DiabetesTextSecondary,
                            fontSize = 14.sp
                        ),
                        modifier = Modifier.padding(bottom = 5.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = DiabetesSuccess.copy(alpha = 0.14f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.TrendingDown,
                            contentDescription = null,
                            tint = DiabetesSuccess,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = data.averageGlucoseDeltaText,
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = DiabetesSuccess,
                                fontSize = 11.sp
                            )
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = data.averageGlucoseComparisonText,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = DiabetesTextSecondary,
                        fontSize = 11.sp
                    )
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "Time in range",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = DiabetesTextSecondary,
                        fontSize = 13.sp
                    )
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "${data.timeInRangePercent}%",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = DiabetesSecondary,
                        fontSize = 22.sp
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))
        androidx.compose.material3.HorizontalDivider(color = DiabetesDivider)
        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = data.onTrackText,
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = DiabetesTextPrimary,
                        fontSize = 13.sp
                    )
                )
                Text(
                    text = data.targetRangeText,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = DiabetesTextSecondary,
                        fontSize = 11.sp
                    )
                )
            }
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .background(DiabetesSuccess.copy(alpha = 0.14f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = null,
                    tint = DiabetesSuccess,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
private fun DBPTimeInRangeCard(data: DiabetesProgressData) {
    DBPCard(testTag = "card_db_progress_time_in_range") {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column {
                Text(
                    text = "Time in Range",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = DiabetesTextPrimary,
                        fontSize = 16.sp
                    )
                )
                Text(
                    text = "Your glucose was in the target range",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = DiabetesTextSecondary,
                        fontSize = 12.sp
                    )
                )
            }
            Text(
                text = "${data.timeInRangePercent}%",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = DiabetesSecondary,
                    fontSize = 22.sp
                )
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        val inRange = data.timeInRangePercent
        val below = data.timeInRangeBelowPercent
        val above = data.timeInRangeAbovePercent
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(5.dp))
        ) {
            Box(
                modifier = Modifier
                    .weight(inRange.coerceAtLeast(1).toFloat())
                    .fillMaxSize()
                    .background(DiabetesSecondary)
            )
            Box(
                modifier = Modifier
                    .weight(below.coerceAtLeast(1).toFloat())
                    .fillMaxSize()
                    .background(DiabetesAccent)
            )
            Box(
                modifier = Modifier
                    .weight(above.coerceAtLeast(1).toFloat())
                    .fillMaxSize()
                    .background(DiabetesHigh)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            DBPLegendItem(color = DiabetesSecondary, label = "In range", value = "${inRange}%")
            DBPLegendItem(color = DiabetesAccent, label = "Below", value = "${below}%")
            DBPLegendItem(color = DiabetesHigh, label = "Above", value = "${above}%")
        }
    }
}

@Composable
private fun DBPLegendItem(color: Color, label: String, value: String) {
    Column {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(color, CircleShape)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = DiabetesTextSecondary,
                    fontSize = 11.sp
                )
            )
        }
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.titleSmall.copy(
                fontWeight = FontWeight.Bold,
                color = DiabetesTextPrimary,
                fontSize = 13.sp
            )
        )
    }
}

@Composable
private fun DBPGlucoseStatisticsSection(data: DiabetesProgressData) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("section_db_progress_statistics"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Column {
            Text(
                text = "Glucose Statistics",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = DiabetesTextPrimary,
                    fontSize = 16.sp
                )
            )
            Text(
                text = "A clear view of your week",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = DiabetesTextSecondary,
                    fontSize = 12.sp
                )
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            DBPStatCard(
                modifier = Modifier.weight(1f),
                icon = Icons.AutoMirrored.Filled.ShowChart,
                label = "Average",
                value = "${data.statAverage} mg/dL",
                tint = DiabetesPrimary
            )
            DBPStatCard(
                modifier = Modifier.weight(1f),
                icon = Icons.AutoMirrored.Filled.TrendingDown,
                label = "Lowest",
                value = "${data.statLowest} mg/dL",
                tint = DiabetesSuccess
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            DBPStatCard(
                modifier = Modifier.weight(1f),
                icon = Icons.AutoMirrored.Filled.TrendingUp,
                label = "Highest",
                value = "${data.statHighest} mg/dL",
                tint = DiabetesHigh
            )
            DBPStatCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Outlined.CheckCircle,
                label = "Consistency",
                value = "${data.statConsistencyPercent}%",
                tint = DiabetesSecondary
            )
        }
    }
}

@Composable
private fun DBPStatCard(
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
    tint: Color
) {
    Card(
        modifier = modifier.testTag("stat_db_progress_${label.lowercase()}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = DiabetesSurface),
        border = BorderStroke(1.dp, DiabetesDivider),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = DiabetesTextSecondary,
                        fontSize = 12.sp
                    )
                )
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = tint,
                    modifier = Modifier.size(15.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = DiabetesTextPrimary,
                    fontSize = 18.sp
                )
            )
        }
    }
}

@Composable
private fun DBPNutritionProgressCard(data: DiabetesProgressData) {
    DBPCard(testTag = "card_db_progress_nutrition") {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column {
                Text(
                    text = "Nutrition Progress",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = DiabetesTextPrimary,
                        fontSize = 16.sp
                    )
                )
                Text(
                    text = "How your food choices are trending",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = DiabetesTextSecondary,
                        fontSize = 12.sp
                    )
                )
            }
            Icon(
                imageVector = Icons.Filled.Restaurant,
                contentDescription = null,
                tint = DiabetesAccent,
                modifier = Modifier.size(18.dp)
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            DBPNutritionMetric(value = "${data.mealsLogged}", label = "Meals logged")
            DBPNutritionMetric(value = "${data.averageGi}", label = "Average GI")
            DBPNutritionMetric(value = "${data.lowGiMealsPercent}%", label = "Low-GI meals")
        }
    }
}

@Composable
private fun DBPNutritionMetric(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold,
                color = DiabetesTextPrimary,
                fontSize = 20.sp
            )
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall.copy(
                color = DiabetesTextSecondary,
                fontSize = 11.sp
            )
        )
    }
}

@Composable
private fun DBPComparisonCard(data: DiabetesProgressData) {
    DBPCard(testTag = "card_db_progress_comparison") {
        Text(
            text = "This Week vs Previous Week",
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                color = DiabetesTextPrimary,
                fontSize = 16.sp
            )
        )
        Spacer(modifier = Modifier.height(12.dp))

        data.comparisonRows.forEachIndexed { index, row ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("row_db_progress_comparison_${row.id}"),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(
                        text = row.title,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = DiabetesTextPrimary,
                            fontSize = 13.sp
                        )
                    )
                    Text(
                        text = row.changeText,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = if (row.isImprovement) DiabetesSuccess else DiabetesTextSecondary,
                            fontSize = 11.sp
                        )
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = row.currentValue,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = DiabetesTextPrimary,
                            fontSize = 14.sp
                        )
                    )
                    Text(
                        text = row.previousValue,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = DiabetesTextSecondary,
                            fontSize = 11.sp
                        )
                    )
                }
            }
            if (index != data.comparisonRows.lastIndex) {
                Spacer(modifier = Modifier.height(10.dp))
                androidx.compose.material3.HorizontalDivider(color = DiabetesDivider)
                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
private fun DBPDailyConsistencyCard(data: DiabetesProgressData) {
    DBPCard(testTag = "card_db_progress_daily_consistency") {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Text(
                text = "Daily Consistency",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = DiabetesTextPrimary,
                    fontSize = 16.sp
                )
            )
            Text(
                text = "${data.dailyConsistencyPercent}%",
                style = MaterialTheme.typography.headlineSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = DiabetesSecondary,
                    fontSize = 22.sp
                )
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = data.dailyConsistencyText,
            style = MaterialTheme.typography.bodySmall.copy(
                color = DiabetesTextSecondary,
                fontSize = 12.sp
            )
        )

        Spacer(modifier = Modifier.height(14.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            data.dailyConsistencyDays.forEachIndexed { index, day ->
                DBPDayIndicator(day = day, testTag = "day_db_progress_consistency_$index")
            }
        }
    }
}

@Composable
private fun DBPDayIndicator(day: DBPDayStatus, testTag: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.testTag(testTag)
    ) {
        Text(
            text = day.label,
            style = MaterialTheme.typography.bodySmall.copy(
                color = DiabetesTextSecondary,
                fontSize = 11.sp
            )
        )
        Spacer(modifier = Modifier.height(6.dp))
        if (day.completed) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .background(DiabetesSecondary, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.CheckCircle,
                    contentDescription = "Completed",
                    tint = Color.White,
                    modifier = Modifier.size(15.dp)
                )
            }
        } else {
            Surface(
                shape = CircleShape,
                color = Color.Transparent,
                border = BorderStroke(1.5.dp, DiabetesDivider),
                modifier = Modifier.size(28.dp)
            ) {}
        }
    }
}

@Composable
private fun DBPGoalsCard(data: DiabetesProgressData) {
    DBPCard(testTag = "card_db_progress_goals") {
        Text(
            text = "Your Goals",
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                color = DiabetesTextPrimary,
                fontSize = 16.sp
            )
        )
        Spacer(modifier = Modifier.height(14.dp))

        data.goals.forEachIndexed { index, goal ->
            val progress = if (goal.target > 0) goal.current.toFloat() / goal.target.toFloat() else 0f
            Column(modifier = Modifier.testTag("row_db_progress_goal_${goal.id}")) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = goal.title,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = DiabetesTextPrimary,
                            fontSize = 13.sp
                        )
                    )
                    Text(
                        text = "${goal.current} / ${goal.target} days",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = DiabetesTextSecondary,
                            fontSize = 12.sp
                        )
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp))
                        .background(DiabetesDivider)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(progress.coerceIn(0f, 1f))
                            .fillMaxSize()
                            .background(DiabetesPrimary, RoundedCornerShape(3.dp))
                    )
                }
            }
            if (index != data.goals.lastIndex) {
                Spacer(modifier = Modifier.height(14.dp))
            }
        }
    }
}

@Composable
private fun DBPAiInsightCard(data: DiabetesProgressData, onNavigate: (String) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("card_db_progress_ai_insight"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = DiabetesPrimary),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(Color.White.copy(alpha = 0.16f), RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.AutoAwesome,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Text(
                    text = "AI Progress Insight",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 15.sp
                    )
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = data.aiInsightText,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = Color.White.copy(alpha = 0.92f),
                    fontSize = 13.sp,
                    lineHeight = 18.sp
                )
            )
            Spacer(modifier = Modifier.height(14.dp))
            Button(
                onClick = { onNavigate(Screen.AICoach.route) },
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                modifier = Modifier.testTag("btn_db_progress_view_ai_insight")
            ) {
                Text(
                    text = "View AI Insight",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = DiabetesPrimary,
                        fontSize = 13.sp
                    )
                )
            }
        }
    }
}

@Composable
private fun DBPTrackingStreakCard(data: DiabetesProgressData) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("card_db_progress_tracking_streak"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = DiabetesSurface),
        border = BorderStroke(1.dp, DiabetesDivider),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .background(DiabetesAccent.copy(alpha = 0.14f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.LocalFireDepartment,
                    contentDescription = null,
                    tint = DiabetesAccent,
                    modifier = Modifier.size(18.dp)
                )
            }
            Column {
                Text(
                    text = "Last ${data.trackingStreakDays} Days Tracking Streak",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = DiabetesTextPrimary,
                        fontSize = 13.sp
                    )
                )
                Text(
                    text = "You've logged progress for ${data.trackingStreakDays} consecutive days.",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = DiabetesTextSecondary,
                        fontSize = 11.sp
                    )
                )
            }
        }
    }
}

@Composable
private fun DBPCard(
    testTag: String,
    content: @Composable androidx.compose.foundation.layout.ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag(testTag),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = DiabetesSurface),
        border = BorderStroke(1.dp, DiabetesDivider),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            content = content
        )
    }
}
