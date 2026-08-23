package com.example.model

import com.example.util.WeightUnitUtils

data class Goal(
    val id: String = "1",
    val title: String = "Weight Loss",
    val targetCalories: Int = 2000,
    val targetProteinGrams: Double = 150.0,
    val targetCarbsGrams: Double = 200.0,
    val targetFatGrams: Double = 60.0,
    val targetWeightLb: Double = 154.32
) {
    /**
     * Legacy compatibility shim only.
     * Any real persisted kg value must be converted via WeightUnitUtils.normalizeLegacyWeight(..., isLegacyKg = true)
     * exactly once before being stored as lb.
     */
    @Deprecated("Use targetWeightLb for pound-based storage.")
    val targetWeightKg: Double
        get() = WeightUnitUtils.lbToKg(targetWeightLb)
}
