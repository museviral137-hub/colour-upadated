package com.example.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.FoodAnalysisItem
import com.example.model.NutritionGoal
import com.example.repository.GoalManager
import com.example.repository.PermanentHistoryManager
import com.example.repository.TemporaryFoodHistoryManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/**
 * Daily Analysis History — read-only view model.
 *
 * This screen introduces NO new data storage. Every figure shown is either:
 *  - derived from the existing [TemporaryFoodHistoryManager] scanned-food
 *    records (the same "today" data already powering Food Analysis History
 *    and the AI Coach), or
 *  - read from the existing daily target values already defined on
 *    [PermanentHistoryManager] (calorie/protein/fiber/water targets used by
 *    the Permanent History / Daily Nutrition Report feature).
 */

// A single scanned food entry, grouped for the chronological journal.
data class DailyMealEntry(
    val item: FoodAnalysisItem,
    val mealCategory: String, // Breakfast / Lunch / Dinner / Snack
    val timeLabel: String,    // "08:12"
    val sortKey: Int,         // minutes-of-day, for chronological ordering
    val calories: Int,
    val proteinG: Int,
    val carbsG: Int,
    val fatG: Int,
    val fiberG: Int,
    val servingLabel: String
)

// One meal-category section of the timeline (e.g. all "Breakfast" entries).
data class DailyMealSection(
    val category: String,
    val entries: List<DailyMealEntry>
)

data class DailyAnalysisHistoryUiState(
    val activeGoal: NutritionGoal = GoalManager.getGoal(),
    val userName: String = "Gogo Ji",
    val analysesCount: Int = 0,
    val totalCalories: Int = 0,
    val calorieTarget: Int = 1800,
    val caloriePercent: Int = 0,
    val totalProteinG: Int = 0,
    val totalCarbsG: Int = 0,
    val totalFatG: Int = 0,
    val totalFiberG: Int = 0,
    val waterLiters: Double = 0.0,
    val waterTargetLiters: Double = 2.5,
    val headline: String = "Just getting started today",
    val goalStatusText: String = "Getting started",
    val reflectionTitle: String = "You're building today's nutrition story",
    val reflectionBody: String = "",
    val qualityLabel: String = "Balanced meals",
    val qualitySubLabel: String = "Keep logging meals",
    val sections: List<DailyMealSection> = emptyList()
)

class DailyAnalysisHistoryViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(DailyAnalysisHistoryUiState())
    val uiState: StateFlow<DailyAnalysisHistoryUiState> = _uiState.asStateFlow()

    // Local, in-memory UI state only (which cards are expanded and the
    // optional search filter). Nothing here is persisted or written back
    // to any repository — the screen remains strictly read-only.
    private val _expandedIds = MutableStateFlow<Set<String>>(emptySet())
    val expandedIds: StateFlow<Set<String>> = _expandedIds.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                GoalManager.selectedGoal,
                TemporaryFoodHistoryManager.items,
                _searchQuery
            ) { goal, items, query ->
                buildState(goal, items, query)
            }.collect { newState ->
                _uiState.value = newState
            }
        }
    }

    fun toggleExpanded(id: String) {
        _expandedIds.update { current ->
            if (current.contains(id)) current - id else current + id
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    private fun buildState(
        goal: NutritionGoal,
        items: List<FoodAnalysisItem>,
        query: String
    ): DailyAnalysisHistoryUiState {
        val isWeightLoss = goal == NutritionGoal.WEIGHT_LOSS
        val userName = if (isWeightLoss) "Gogo Ji" else "Alex"

        // Reuse the existing daily target values already defined for today's
        // report (single source of truth — no new target data introduced).
        val todayTargets = PermanentHistoryManager.defaultTodayReport
        val calorieTarget = todayTargets.caloriesTarget
        val waterTarget = todayTargets.waterTarget

        val filtered = if (query.isBlank()) {
            items
        } else {
            items.filter { it.foodName.contains(query, ignoreCase = true) }
        }

        val entries = filtered.map { it.toDailyMealEntry() }.sortedBy { it.sortKey }

        val totalCalories = entries.sumOf { it.calories }
        val totalProtein = entries.sumOf { it.proteinG }
        val totalCarbs = entries.sumOf { it.carbsG }
        val totalFat = entries.sumOf { it.fatG }
        val totalFiber = entries.sumOf { it.fiberG }

        val caloriePercent = if (calorieTarget > 0) {
            ((totalCalories.toDouble() / calorieTarget) * 100).roundToInt().coerceIn(0, 999)
        } else 0

        val headline = when {
            items.isEmpty() -> "No meals analyzed yet today"
            caloriePercent >= 95 -> "An excellent, well-fuelled day"
            caloriePercent >= 65 -> "A steady, well-fuelled day"
            caloriePercent >= 35 -> "A light day so far"
            else -> "Just getting started today"
        }

        val goalStatusText = when {
            items.isEmpty() -> "Not started"
            caloriePercent >= 100 -> "Goal reached"
            caloriePercent >= 65 -> "On track for your goal"
            else -> "Behind today's pace"
        }

        val qualityLabel = when {
            items.isEmpty() -> "No data yet"
            totalProtein * 4 >= (totalCalories * 0.2) -> "Good balance"
            else -> "Needs more protein"
        }
        val qualitySubLabel = if (items.isEmpty()) {
            "Scan a meal to get started"
        } else if (totalProtein * 4 >= (totalCalories * 0.2)) {
            "Protein-forward meals"
        } else {
            "Balanced meals"
        }

        val reflectionTitle = if (items.isEmpty()) {
            "Your daily journal will build here"
        } else {
            "You built consistent habits today"
        }
        val reflectionBody = if (items.isEmpty()) {
            "Scan or log a meal to start today's nutrition journal and AI reflection."
        } else {
            val waterRemaining = (waterTarget - todayTargets.waterCurrent).coerceAtLeast(0.0)
            val fiberNote = if (totalFiber < 20) "add a colorful vegetable serving to close your fiber gap" else "keep up the great fiber intake"
            "Your meals were spaced across the day and stayed ${qualitySubLabel.lowercase()}. " +
                "Keep water intake moving toward ${formatDecimal(waterTarget)}L" +
                (if (waterRemaining > 0) " (${formatDecimal(waterRemaining)}L to go)" else "") +
                ", and $fiberNote."
        }

        val sections = entries
            .groupBy { it.mealCategory }
            .toSortedMap(compareBy { mealCategoryOrder(it) })
            .map { (category, list) -> DailyMealSection(category, list.sortedBy { it.sortKey }) }

        return DailyAnalysisHistoryUiState(
            activeGoal = goal,
            userName = userName,
            analysesCount = items.size,
            totalCalories = totalCalories,
            calorieTarget = calorieTarget,
            caloriePercent = caloriePercent.coerceIn(0, 100),
            totalProteinG = totalProtein,
            totalCarbsG = totalCarbs,
            totalFatG = totalFat,
            totalFiberG = totalFiber,
            waterLiters = todayTargets.waterCurrent,
            waterTargetLiters = waterTarget,
            headline = headline,
            goalStatusText = goalStatusText,
            reflectionTitle = reflectionTitle,
            reflectionBody = reflectionBody,
            qualityLabel = qualityLabel,
            qualitySubLabel = qualitySubLabel,
            sections = sections
        )
    }
}

private fun formatDecimal(value: Double): String {
    val rounded = (value * 10).roundToInt() / 10.0
    return if (rounded == rounded.toInt().toDouble()) rounded.toInt().toString() else rounded.toString()
}

private fun mealCategoryOrder(category: String): Int = when (category) {
    "Breakfast" -> 0
    "Lunch" -> 1
    "Dinner" -> 2
    "Snack" -> 3
    else -> 4
}

// Pulls a numeric value out of a metric string like "520 kcal" / "42 g" / "9.6 g".
private fun parseMetricNumber(value: String?): Int {
    if (value == null) return 0
    val match = Regex("[0-9]+(\\.[0-9]+)?").find(value) ?: return 0
    return match.value.toDoubleOrNull()?.roundToInt() ?: 0
}

private fun FoodAnalysisItem.metricValue(label: String): Int {
    val metric = nutrientMetrics.find { it.label.equals(label, ignoreCase = true) }
    return parseMetricNumber(metric?.value)
}

// Extracts an hour (0-23) and minute from strings like "Scanned at 9:41 AM"
// or "Scanned Today, 8:12 AM". Falls back to null if unparseable.
private fun parseScanTime(raw: String): Pair<Int, Int>? {
    val match = Regex("(\\d{1,2}):(\\d{2})\\s*(AM|PM|am|pm)?").find(raw) ?: return null
    var hour = match.groupValues[1].toIntOrNull() ?: return null
    val minute = match.groupValues[2].toIntOrNull() ?: return null
    val meridiem = match.groupValues[3].uppercase()
    if (meridiem == "PM" && hour != 12) hour += 12
    if (meridiem == "AM" && hour == 12) hour = 0
    return hour.coerceIn(0, 23) to minute.coerceIn(0, 59)
}

private fun mealCategoryForHour(hour: Int): String = when (hour) {
    in 5..10 -> "Breakfast"
    in 11..15 -> "Lunch"
    in 16..21 -> "Dinner"
    else -> "Snack"
}

private fun FoodAnalysisItem.toDailyMealEntry(): DailyMealEntry {
    val parsedTime = parseScanTime(scanTimestamp)
    val hour = parsedTime?.first ?: 12
    val minute = parsedTime?.second ?: 0
    val timeLabel = if (parsedTime != null) {
        "%02d:%02d".format(hour, minute)
    } else {
        scanTimestamp.removePrefix("Scanned at ").removePrefix("Scanned Today, ")
    }

    return DailyMealEntry(
        item = this,
        mealCategory = mealCategoryForHour(hour),
        timeLabel = timeLabel,
        sortKey = hour * 60 + minute,
        calories = metricValue("Calories"),
        proteinG = metricValue("Protein"),
        carbsG = metricValue("Carbohydrates"),
        fatG = metricValue("Total Fat"),
        fiberG = metricValue("Fiber"),
        servingLabel = servingLabel
    )
}
