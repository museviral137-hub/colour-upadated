package com.example.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// ---------------------------------------------------------------------------
// Diabetes History screen models.
// This is a distinct, goal-specific experience wired only into the
// Diabetes-Friendly branch of the shared "history" bottom-nav destination
// (see DiabetesHistoryScreen / AppNavGraph). These types are only read there
// and never affect the Cancer-Aware HistoryScreen/HistoryViewModel or the
// Weight Loss History screen, both of which remain untouched.
// ---------------------------------------------------------------------------

/** Daily status badge shown on a Diabetes History card. */
enum class DBHDayStatus(val label: String) {
    COMPLETE("Complete"),
    ON_TARGET("On target"),
    NEEDS_ATTENTION("Needs attention")
}

/** How a single glucose reading compares to the target range. */
enum class DBHGlucoseLevel(val label: String) {
    IN_RANGE("In range"),
    MODERATE("Moderate"),
    HIGH("High")
}

/** One logged meal shown inside an expanded daily card. */
data class DBHMealEntry(
    val id: String,
    val mealLabel: String, // Breakfast, Lunch, Dinner, Snack
    val name: String,
    val calories: Int,
    val glycemicIndex: Int
)

/** One point-in-time glucose reading shown inside an expanded daily card. */
data class DBHGlucoseReading(
    val id: String,
    val timeLabel: String, // "Morning", "Before lunch", "Evening"
    val valueMgDl: Int,
    val level: DBHGlucoseLevel
)

/** Permanent record for a single tracked day in the Diabetes History list. */
data class DBHDailyRecord(
    val id: String,
    val dateLabel: String, // "22 August 2026"
    val dayOfWeekLabel: String, // "Saturday"
    val mealsLoggedCount: Int,
    val status: DBHDayStatus,
    val glucoseValue: Int,
    val waterLiters: Double,
    val activityMinutes: Int,
    // Compact summary row shown under the four metrics, both collapsed and
    // expanded (e.g. "Average glucose" / "128 mg/dL" or "Time in range" / "86%").
    val summaryLabel: String,
    val summaryValue: String,
    val meals: List<DBHMealEntry> = emptyList(),
    val glucoseReadings: List<DBHGlucoseReading> = emptyList(),
    val timeInRangePercent: Int? = null,
    val dailyGoalPercent: Int? = null,
    val aiRecommendation: String = "",
    val isExpanded: Boolean = false
)

data class DiabetesHistoryUiState(
    val isLoading: Boolean = false,
    val records: List<DBHDailyRecord> = emptyList()
)

/**
 * Demo Diabetes History data matching the approved History reference image,
 * adapted with diabetes-relevant metrics (glucose, meals, hydration,
 * activity, glycemic load, time in range) in place of the Weight Loss
 * reference's weight-loss-specific metrics.
 */
private fun buildDemoDailyRecords(): List<DBHDailyRecord> = listOf(
    DBHDailyRecord(
        id = "db_history_2026_08_22",
        dateLabel = "22 August 2026",
        dayOfWeekLabel = "Saturday",
        mealsLoggedCount = 3,
        status = DBHDayStatus.COMPLETE,
        glucoseValue = 128,
        waterLiters = 2.4,
        activityMinutes = 35,
        summaryLabel = "Average glucose",
        summaryValue = "128 mg/dL",
        meals = listOf(
            DBHMealEntry("db_m1", "Breakfast", "Oatmeal with Berries", 350, 42),
            DBHMealEntry("db_m2", "Lunch", "Grilled Chicken Salad", 420, 38),
            DBHMealEntry("db_m3", "Dinner", "Lentil Soup", 380, 35),
            DBHMealEntry("db_m4", "Snack", "Almonds", 160, 15)
        ),
        glucoseReadings = listOf(
            DBHGlucoseReading("db_g1", "Morning", 118, DBHGlucoseLevel.IN_RANGE),
            DBHGlucoseReading("db_g2", "Before lunch", 126, DBHGlucoseLevel.IN_RANGE),
            DBHGlucoseReading("db_g3", "Evening", 134, DBHGlucoseLevel.MODERATE)
        ),
        timeInRangePercent = 82,
        dailyGoalPercent = 85,
        aiRecommendation = "Great consistency today. Keep your meals balanced and continue logging your glucose readings."
    ),
    DBHDailyRecord(
        id = "db_history_2026_08_21",
        dateLabel = "21 August 2026",
        dayOfWeekLabel = "Friday",
        mealsLoggedCount = 4,
        status = DBHDayStatus.ON_TARGET,
        glucoseValue = 124,
        waterLiters = 2.1,
        activityMinutes = 42,
        summaryLabel = "Time in range",
        summaryValue = "86%",
        meals = listOf(
            DBHMealEntry("db_m5", "Breakfast", "Vegetable Omelet", 320, 30),
            DBHMealEntry("db_m6", "Lunch", "Quinoa Buddha Bowl", 440, 36),
            DBHMealEntry("db_m7", "Dinner", "Grilled Salmon with Greens", 460, 32),
            DBHMealEntry("db_m8", "Snack", "Greek Yogurt", 140, 20)
        ),
        glucoseReadings = listOf(
            DBHGlucoseReading("db_g4", "Morning", 112, DBHGlucoseLevel.IN_RANGE),
            DBHGlucoseReading("db_g5", "Before lunch", 121, DBHGlucoseLevel.IN_RANGE),
            DBHGlucoseReading("db_g6", "Evening", 129, DBHGlucoseLevel.IN_RANGE)
        ),
        timeInRangePercent = 86,
        dailyGoalPercent = 88,
        aiRecommendation = "Nicely balanced day. Your evening activity is helping keep readings steady."
    ),
    DBHDailyRecord(
        id = "db_history_2026_08_20",
        dateLabel = "20 August 2026",
        dayOfWeekLabel = "Thursday",
        mealsLoggedCount = 2,
        status = DBHDayStatus.NEEDS_ATTENTION,
        glucoseValue = 141,
        waterLiters = 1.6,
        activityMinutes = 18,
        summaryLabel = "Average glucose",
        summaryValue = "141 mg/dL",
        meals = listOf(
            DBHMealEntry("db_m9", "Breakfast", "White Toast with Jam", 310, 58),
            DBHMealEntry("db_m10", "Dinner", "Rice with Curry", 520, 55)
        ),
        glucoseReadings = listOf(
            DBHGlucoseReading("db_g7", "Morning", 138, DBHGlucoseLevel.MODERATE),
            DBHGlucoseReading("db_g8", "Evening", 144, DBHGlucoseLevel.MODERATE)
        ),
        timeInRangePercent = 58,
        dailyGoalPercent = 60,
        aiRecommendation = "A couple of higher-GI meals today. Try pairing carbs with protein or fiber tomorrow."
    )
)

class DiabetesHistoryViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(
        DiabetesHistoryUiState(records = buildDemoDailyRecords())
    )
    val uiState: StateFlow<DiabetesHistoryUiState> = _uiState.asStateFlow()

    fun onToggleRecordExpanded(recordId: String) {
        viewModelScope.launch {
            _uiState.update { state ->
                state.copy(
                    records = state.records.map { record ->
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
