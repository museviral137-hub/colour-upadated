package com.example.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.NutritionGoal
import com.example.repository.GoalManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class KpiSummary(
    val averageScore: Int = 82,
    val scoreStatus: String = "Good",
    val totalImprovement: String = "+12",
    val improvementSubtitle: String = "vs last week",
    val consistencyDays: Int = 7,
    val consistencyStatus: String = "Great",
    val goalProgressPercent: Int = 75
)

data class ChartDataPoint(
    val dateLabel: String,
    val score: Int,
    val isHighlighted: Boolean = false
)

data class NutrientTrendItem(
    val id: String,
    val name: String,
    val avgValue: String,
    val changePercent: String,
    val isIncrease: Boolean,
    val sparklineScores: List<Float>
)

data class GoalProgressItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val current: Double,
    val target: Double,
    val unit: String,
    val percent: Int
)

data class AchievementItem(
    val id: String,
    val title: String,
    val streakText: String,
    val type: String
)

// ---------------------------------------------------------------------------
// Weight Loss Progress screen models.
// This is a distinct, goal-specific experience (see WEIGHT_LOSS branch in
// ProgressScreen). These fields are only read there and never affect the
// Cancer-Aware / default Progress experience.
// ---------------------------------------------------------------------------

enum class WLMilestoneStatus { COMPLETED, CURRENT, UPCOMING }

data class WLBodyMetric(
    val id: String,
    val label: String,
    val value: String,
    val trendText: String,
    val isPositiveTrend: Boolean
)

data class WLMilestone(
    val id: String,
    val title: String,
    val subtitle: String,
    val status: WLMilestoneStatus
)

data class WLAchievement(
    val id: String,
    val title: String,
    val description: String,
    val icon: String
)

data class WLHabitStat(
    val id: String,
    val label: String,
    val current: String,
    val goal: String,
    val progress: Float
)

data class WLTransformationRow(
    val measure: String,
    val before: String,
    val current: String,
    val goal: String
)

data class WLWeeklyTrendPoint(
    val label: String,
    val heightFraction: Float,
    val isCurrent: Boolean = false
)

data class WeightLossProgressData(
    val statusBadge: String = "On track for May",
    val currentWeightLb: Double = 159.6,
    val completionPercent: Int = 62,
    val motivationMessage: String = "You're 12.3 lb closer to your goal.",
    val targetWeightLb: Double = 147.3,
    val weightLostLb: Double = 20.1,
    val weightRemainingLb: Double = 12.3,
    val weeklyTrendBadge: String = "This week",
    val weeklyTrendTitle: String = "Steady progress",
    val avgWeeklyChangeLb: Double = -1.8,
    val weeklyTrend: List<WLWeeklyTrendPoint> = listOf(
        WLWeeklyTrendPoint("M", 0.12f),
        WLWeeklyTrendPoint("T", 0.30f),
        WLWeeklyTrendPoint("W", 0.48f),
        WLWeeklyTrendPoint("T", 0.62f),
        WLWeeklyTrendPoint("F", 0.76f),
        WLWeeklyTrendPoint("S", 0.9f),
        WLWeeklyTrendPoint("S", 1f, isCurrent = true)
    ),
    val bodyMetrics: List<WLBodyMetric> = listOf(
        WLBodyMetric("bmi", "BMI · Healthy range", "24.1", "1.2", false),
        WLBodyMetric("body_fat", "Body fat", "28.4%", "0.6%", false),
        WLBodyMetric("muscle", "Muscle mass", "94.0 lb", "0.7 lb", true),
        WLBodyMetric("calories", "Calories burned", "2,140", "8%", true)
    ),
    val milestones: List<WLMilestone> = listOf(
        WLMilestone("m1", "Start journey", "12 Jan 2025 · 179.7 lb", WLMilestoneStatus.COMPLETED),
        WLMilestone("m2", "First 11 lb down", "20 Feb 2025 · Completed", WLMilestoneStatus.COMPLETED),
        WLMilestone("m3", "Current position", "159.6 lb · Keep your rhythm", WLMilestoneStatus.CURRENT),
        WLMilestone("m4", "Goal achieved", "147.3 lb · Est. 16 May", WLMilestoneStatus.UPCOMING)
    ),
    val achievements: List<WLAchievement> = listOf(
        WLAchievement("a1", "7 day streak", "Unlocked today", "streak"),
        WLAchievement("a2", "11 lb lost", "A milestone worth celebrating", "milestone")
    ),
    val habits: List<WLHabitStat> = listOf(
        WLHabitStat("calories", "Calories", "1,620", "1,850", 1620f / 1850f),
        WLHabitStat("protein", "Protein", "86", "105 g", 86f / 105f),
        WLHabitStat("water", "Water", "1.8", "2.4 L", 1.8f / 2.4f),
        WLHabitStat("steps", "Steps", "7,432", "9k", 7432f / 9000f)
    ),
    val transformation: List<WLTransformationRow> = listOf(
        WLTransformationRow("Weight", "179.7", "159.6", "147.3 lb"),
        WLTransformationRow("BMI", "27.2", "24.1", "22.2"),
        WLTransformationRow("Waist", "91", "82", "76 cm"),
        WLTransformationRow("Body fat", "34.1%", "28.4%", "24.0%")
    ),
    val motivationQuote: String = "Consistency is your superpower.",
    val motivationRecommendation: String = "Plan one nourishing meal and a 20-minute walk today."
)

// ---------------------------------------------------------------------------
// Diabetes-Friendly Progress screen models.
// This is a distinct, goal-specific experience (see DIABETES_FRIENDLY branch
// in ProgressScreen). These fields are only read there and never affect the
// Cancer-Aware / default or Weight Loss Progress experiences.
// ---------------------------------------------------------------------------

data class DBPDayStatus(
    val label: String,
    val completed: Boolean
)

data class DBPGoalRow(
    val id: String,
    val title: String,
    val current: Int,
    val target: Int
)

data class DBPComparisonRow(
    val id: String,
    val title: String,
    val currentValue: String,
    val changeText: String,
    val isImprovement: Boolean,
    val previousValue: String
)

data class DiabetesProgressData(
    val periods: List<String> = listOf("7 Days", "30 Days", "3 Months", "6 Months"),
    val selectedPeriod: String = "7 Days",
    val averageGlucose: Int = 128,
    val averageGlucoseDeltaText: String = "6 mg/dL lower",
    val averageGlucoseComparisonText: String = "vs previous 7 days",
    val timeInRangePercent: Int = 82,
    val onTrackText: String = "On track this week",
    val targetRangeText: String = "Target range: 70–180 mg/dL",
    val timeInRangeBelowPercent: Int = 5,
    val timeInRangeAbovePercent: Int = 13,
    val statAverage: Int = 128,
    val statLowest: Int = 96,
    val statHighest: Int = 164,
    val statConsistencyPercent: Int = 78,
    val mealsLogged: Int = 18,
    val averageGi: Int = 41,
    val lowGiMealsPercent: Int = 72,
    val comparisonRows: List<DBPComparisonRow> = listOf(
        DBPComparisonRow("cmp_glucose", "Average Glucose", "128 mg/dL", "Improved by 6 mg/dL", true, "was 134"),
        DBPComparisonRow("cmp_tir", "Time in Range", "82%", "Improved by 6 points", true, "was 76%"),
        DBPComparisonRow("cmp_meals", "Meals Logged", "18", "3 more meals recorded", true, "was 15"),
        DBPComparisonRow("cmp_gi", "Average GI", "41", "Lower is better", true, "was 46")
    ),
    val dailyConsistencyPercent: Int = 78,
    val dailyConsistencyText: String = "You stayed consistent with your diabetes-friendly routine.",
    val dailyConsistencyDays: List<DBPDayStatus> = listOf(
        DBPDayStatus("M", true),
        DBPDayStatus("T", true),
        DBPDayStatus("W", true),
        DBPDayStatus("T", true),
        DBPDayStatus("F", true),
        DBPDayStatus("S", false),
        DBPDayStatus("S", true)
    ),
    val goals: List<DBPGoalRow> = listOf(
        DBPGoalRow("glucose_logging", "Glucose logging", 6, 7),
        DBPGoalRow("meal_logging", "Meal logging", 7, 7),
        DBPGoalRow("hydration", "Hydration", 6, 7),
        DBPGoalRow("activity", "Activity", 5, 7)
    ),
    val aiInsightText: String = "Your average glucose is trending lower than last week, and your meal consistency has improved.",
    val trackingStreakDays: Int = 6
)

data class ProgressUiState(
    val activeGoal: NutritionGoal = GoalManager.getGoal(),
    val userName: String = if (GoalManager.getGoal() == NutritionGoal.WEIGHT_LOSS) "Gogo Ji" else "Alex",
    val weightLossProgress: WeightLossProgressData = WeightLossProgressData(),
    val diabetesProgress: DiabetesProgressData = DiabetesProgressData(),
    val timeFilter: String = "This Week",
    val chartFilter: String = "7 Days",
    val kpiSummary: KpiSummary = KpiSummary(),
    val chartPoints: List<ChartDataPoint> = listOf(
        ChartDataPoint("Aug 9", 72),
        ChartDataPoint("Aug 10", 76),
        ChartDataPoint("Aug 11", 79),
        ChartDataPoint("Aug 12", 75),
        ChartDataPoint("Aug 13", 92),
        ChartDataPoint("Aug 14", 78),
        ChartDataPoint("Aug 15", 87, isHighlighted = true)
    ),
    val nutrientTrends: List<NutrientTrendItem> = listOf(
        NutrientTrendItem("fiber", "Fiber", "28g avg", "15%", true, listOf(22f, 24f, 25f, 27f, 26f, 28f, 28f)),
        NutrientTrendItem("fruits", "Fruits &\nVegetables", "5.2 cups", "10%", true, listOf(4.2f, 4.5f, 4.8f, 5.0f, 4.9f, 5.1f, 5.2f)),
        NutrientTrendItem("grains", "Whole\nGrains", "3 servings", "8%", true, listOf(2.2f, 2.4f, 2.5f, 2.8f, 2.7f, 3.0f, 3.0f)),
        NutrientTrendItem("meat", "Processed\nMeat", "0.5 oz", "20%", false, listOf(1.2f, 1.0f, 0.9f, 0.7f, 0.8f, 0.6f, 0.5f)),
        NutrientTrendItem("water", "Water Intake", "1.6 L avg", "12%", true, listOf(1.2f, 1.3f, 1.4f, 1.5f, 1.4f, 1.6f, 1.6f))
    ),
    val goalProgressList: List<GoalProgressItem> = listOf(
        GoalProgressItem("g1", "Increase Fiber Intake", "30g daily goal", 28.0, 30.0, "g", 93),
        GoalProgressItem("g2", "Eat More Fruits & Vegetables", "5 cups daily goal", 5.2, 5.0, "cups", 104),
        GoalProgressItem("g3", "Whole Grains", "3 servings daily goal", 3.0, 3.0, "servings", 100),
        GoalProgressItem("g4", "Limit Processed Meat", "Less than 1 oz daily", 0.5, 1.0, "oz", 50)
    ),
    val achievements: List<AchievementItem> = listOf(
        AchievementItem("a1", "Fiber Master", "7 days in a row", "FIBER"),
        AchievementItem("a2", "Veggie Lover", "5 days in a row", "VEGGIE"),
        AchievementItem("a3", "Whole Grain\nChampion", "3 days in a row", "GRAIN"),
        AchievementItem("a4", "Hydration Hero", "7 days in a row", "HYDRATION"),
        AchievementItem("a5", "Consistency Star", "10 days in a row", "STAR")
    )
)

class ProgressViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ProgressUiState())
    val uiState: StateFlow<ProgressUiState> = _uiState.asStateFlow()

    init {
        observeGoal()
    }

    private fun observeGoal() {
        viewModelScope.launch {
            GoalManager.selectedGoal.collect { goal ->
                val isWeightLoss = (goal == NutritionGoal.WEIGHT_LOSS)
                val name = if (isWeightLoss) "Gogo Ji" else "Alex"
                _uiState.update { current ->
                    current.copy(activeGoal = goal, userName = name)
                }
            }
        }
    }

    /**
     * Updates the Weight Loss Progress screen's current weight (from the
     * "Update Current Weight" action) and recalculates the dependent hero
     * stats (lost/remaining/completion) so the card stays consistent. Only
     * touches [ProgressUiState.weightLossProgress] — no other goal's data.
     */
    fun updateCurrentWeight(newWeightLb: Double) {
        _uiState.update { current ->
            val progress = current.weightLossProgress
            val startingWeightLb = progress.weightLostLb + progress.currentWeightLb
            val newWeightLost = (startingWeightLb - newWeightLb).coerceAtLeast(0.0)
            val newWeightRemaining = (newWeightLb - progress.targetWeightLb).coerceAtLeast(0.0)
            val totalToLose = startingWeightLb - progress.targetWeightLb
            val newCompletionPercent = if (totalToLose > 0) {
                ((newWeightLost / totalToLose) * 100).toInt().coerceIn(0, 100)
            } else {
                progress.completionPercent
            }
            current.copy(
                weightLossProgress = progress.copy(
                    currentWeightLb = newWeightLb,
                    weightLostLb = newWeightLost,
                    weightRemainingLb = newWeightRemaining,
                    completionPercent = newCompletionPercent
                )
            )
        }
    }
}
