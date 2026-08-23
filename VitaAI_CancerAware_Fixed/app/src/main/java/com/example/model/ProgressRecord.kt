package com.example.model

import com.example.util.WeightUnitUtils

data class ProgressRecord(
    val id: String = "",
    val date: String = "",
    val weightLb: Double = 0.0,
    val notes: String = ""
) {
    /**
     * Legacy compatibility shim only.
     * Any real persisted kg value must be converted via WeightUnitUtils.normalizeLegacyWeight(..., isLegacyKg = true)
     * exactly once before being stored as lb.
     */
    @Deprecated("Use weightLb for pound-based storage.")
    val weightKg: Double
        get() = WeightUnitUtils.lbToKg(weightLb)
}
