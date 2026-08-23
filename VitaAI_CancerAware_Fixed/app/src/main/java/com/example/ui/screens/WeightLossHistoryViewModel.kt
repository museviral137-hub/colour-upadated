package com.example.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// ---------------------------------------------------------------------------
// Weight Loss History screen models.
// This is a distinct, goal-specific experience wired only into the Weight
// Loss branch of the shared "history" bottom-nav destination (see
// WeightLossHistoryScreen / AppNavGraph). These types are only read there and
// never affect the Cancer-Aware History screen (HistoryScreen.kt / fiber,
// fruits & veggies, whole grains, processed meat model), which remains
// untouched.
// ---------------------------------------------------------------------------

/** Which date range filter chip is currently selected. */
enum class WLHistoryRangeFilter(val label: String) {
    THIS_WEEK("This Week"),
    LAST_30_DAYS("Last 30 Days"),
    ALL_RECORDS("All Records")
}

/** One logged meal shown inside an expanded daily card. */
data class WLHistoryMealEntry(
    val id: String,
    val category: String, // Breakfast, Lunch, Dinner + snacks, etc.
    val name: String,
    val calories: Int,
    val proteinGrams: Int,
    val fatGrams: Int,
    val carbsGrams: Int
)

/** Permanent record for a single tracked day. */
data class WLDailyHistoryRecord(
    val id: String,
    val dateLabel: String, // "18 August 2026"
    val dayOfWeekLabel: String, // "Tuesday"
    val isComplete: Boolean,
    val completionPercent: Int,
    val mealsLogged: Int,
    val mealsTarget: Int,
    val caloriesTotal: Int,
    val proteinGrams: Int,
    val waterLiters: Double,
    val exerciseMinutes: Int,
    val weightLb: Double,
    val weightChangeLb: Double, // vs. previous tracked day
    val statusLabel: String, // "On target", "Almost There", "Complete"
    val weeklyTrendText: String, // "-1.3 lb"
    val meals: List<WLHistoryMealEntry> = emptyList(),
    val aiRecommendation: String = "",
    val isExpanded: Boolean = false
) {
    /**
     * Legacy compatibility shim only.
     * Real persisted kg data must be migrated exactly once via WeightUnitUtils.normalizeLegacyWeight(..., isLegacyKg = true).
     */
    @Deprecated("Use weightLb for pound-based storage.")
    val weightKg: Double
        get() = weightLb / 2.20462

    /**
     * Legacy compatibility shim only.
     * Real persisted kg data must be migrated exactly once via WeightUnitUtils.normalizeLegacyWeight(..., isLegacyKg = true).
     */
    @Deprecated("Use weightChangeLb for pound-based storage.")
    val weightChangeKg: Double
        get() = weightChangeLb / 2.20462
}

/** Rolled-up recap for a full tracked month. */
data class WLMonthlyRecap(
    val monthLabel: String, // "August 2026 Recap"
    val daysComplete: Int,
    val daysInPeriod: Int,
    val avgCaloriesKcal: Int,
    val avgProteinGrams: Int,
    val avgWaterLiters: Double,
    val workoutsCount: Int,
    val lbLost: Double,
    val completionPercent: Int
) {
    /**
     * Legacy compatibility shim only.
     * Real persisted kg data must be migrated exactly once via WeightUnitUtils.normalizeLegacyWeight(..., isLegacyKg = true).
     */
    @Deprecated("Use lbLost for pound-based storage.")
    val kgLost: Double
        get() = lbLost / 2.20462
}

/** Top-of-page statistics grid ("Progress at a glance"). */
data class WLHistoryStats(
    val daysTracked: Int,
    val daysGoal: Int,
    val currentStreakDays: Int,
    val mealsLoggedTotal: Int,
    val mealsLoggedDailyAverage: Double,
    val weightLostLb: Double,
    val weightLostSinceLabel: String // "since 27 May"
) {
    /**
     * Legacy compatibility shim only.
     * Real persisted kg data must be migrated exactly once via WeightUnitUtils.normalizeLegacyWeight(..., isLegacyKg = true).
     */
    @Deprecated("Use weightLostLb for pound-based storage.")
    val weightLostKg: Double
        get() = weightLostLb / 2.20462
}

data class WeightLossHistoryUiState(
    val isLoading: Boolean = false,
    val searchQuery: String = "",
    val selectedRange: WLHistoryRangeFilter = WLHistoryRangeFilter.THIS_WEEK,
    val selectedMonthLabel: String = "August",
    val selectedYearLabel: String = "2026",
    val stats: WLHistoryStats = WLHistoryStats(
        daysTracked = 84,
        daysGoal = 90,
        currentStreakDays = 12,
        mealsLoggedTotal = 296,
        mealsLoggedDailyAverage = 3.5,
        weightLostLb = 15.0,
        weightLostSinceLabel = "since 27 May"
    ),
    val monthlyRecap: WLMonthlyRecap = WLMonthlyRecap(
        monthLabel = "August 2026 Recap",
        daysComplete = 16,
        daysInPeriod = 18,
        avgCaloriesKcal = 1822,
        avgProteinGrams = 121,
        avgWaterLiters = 2.2,
        workoutsCount = 11,
        lbLost = 3.1,
        completionPercent = 89
    ),
    val dailyRecords: List<WLDailyHistoryRecord> = emptyList()
) {
    /** Records after applying the active search query, if any. */
    val visibleRecords: List<WLDailyHistoryRecord>
        get() = if (searchQuery.isBlank()) {
            dailyRecords
        } else {
            dailyRecords.filter {
                it.dateLabel.contains(searchQuery, ignoreCase = true) ||
                    it.dayOfWeekLabel.contains(searchQuery, ignoreCase = true)
            }
        }
}

private fun buildDemoDailyRecords(): List<WLDailyHistoryRecord> = listOf(
    WLDailyHistoryRecord(
        id = "wl_history_2026_08_18",
        dateLabel = "18 August 2026",
        dayOfWeekLabel = "Tuesday",
        isComplete = true,
        completionPercent = 92,
        mealsLogged = 4,
        mealsTarget = 4,
        caloriesTotal = 1860,
        proteinGrams = 132,
        waterLiters = 2.4,
        exerciseMinutes = 45,
        weightLb = 164.5,
        weightChangeLb = -0.4,
        statusLabel = "Complete",
        weeklyTrendText = "-1.3 lb",
        meals = listOf(
            WLHistoryMealEntry("m1", "Breakfast", "Greek Yogurt Bowl", 410, 29, 12, 46),
            WLHistoryMealEntry("m2", "Lunch", "Chicken Quinoa Salad", 560, 48, 18, 54),
            WLHistoryMealEntry("m3", "Dinner + snacks", "Dinner + snacks", 890, 57, 31, 76)
        ),
        aiRecommendation = "Great protein balance. Add one more glass of water after your evening walk."
    ),
    WLDailyHistoryRecord(
        id = "wl_history_2026_08_17",
        dateLabel = "17 August 2026",
        dayOfWeekLabel = "Monday",
        isComplete = false,
        completionPercent = 78,
        mealsLogged = 3,
        mealsTarget = 4,
        caloriesTotal = 1740,
        proteinGrams = 118,
        waterLiters = 2.1,
        exerciseMinutes = 30,
        weightLb = 164.9,
        weightChangeLb = -0.2,
        statusLabel = "On target",
        weeklyTrendText = "-1.1 lb",
        meals = listOf(
            WLHistoryMealEntry("m4", "Breakfast", "Oatmeal with Berries", 380, 22, 10, 52),
            WLHistoryMealEntry("m5", "Lunch", "Turkey Wrap", 520, 40, 16, 48),
            WLHistoryMealEntry("m6", "Dinner", "Grilled Salmon Bowl", 840, 56, 28, 62)
        ),
        aiRecommendation = "Solid day overall — log your evening snack tomorrow to keep the streak accurate."
    ),
    WLDailyHistoryRecord(
        id = "wl_history_2026_08_16",
        dateLabel = "16 August 2026",
        dayOfWeekLabel = "Sunday",
        isComplete = false,
        completionPercent = 65,
        mealsLogged = 4,
        mealsTarget = 4,
        caloriesTotal = 2060,
        proteinGrams = 109,
        waterLiters = 1.8,
        exerciseMinutes = 20,
        weightLb = 165.1,
        weightChangeLb = 0.2,
        statusLabel = "Almost There",
        weeklyTrendText = "-0.7 lb",
        meals = listOf(
            WLHistoryMealEntry("m7", "Breakfast", "Avocado Toast", 420, 18, 22, 44),
            WLHistoryMealEntry("m8", "Lunch", "Beef Rice Bowl", 680, 45, 24, 70),
            WLHistoryMealEntry("m9", "Dinner + snacks", "Dinner + snacks", 960, 46, 34, 88)
        ),
        aiRecommendation = "A little over target today — a lighter dinner tomorrow will help balance the week."
    )
)

class WeightLossHistoryViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        WeightLossHistoryUiState(dailyRecords = buildDemoDailyRecords())
    )
    val uiState: StateFlow<WeightLossHistoryUiState> = _uiState.asStateFlow()

    fun onSearchQueryChange(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun onRangeFilterSelected(range: WLHistoryRangeFilter) {
        _uiState.update { it.copy(selectedRange = range) }
    }

    fun onToggleRecordExpanded(recordId: String) {
        viewModelScope.launch {
            _uiState.update { state ->
                state.copy(
                    dailyRecords = state.dailyRecords.map { record ->
                        if (record.id == recordId) {
                            record.copy(isExpanded = !record.isExpanded)
                        } else {
                            record
                        }
                    }
                )
            }
        }
    }
}
