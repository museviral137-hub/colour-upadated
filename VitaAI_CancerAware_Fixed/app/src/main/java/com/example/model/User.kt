package com.example.model

import com.example.util.WeightUnitUtils

data class User(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val age: Int = 0,
    val weightLb: Double = 0.0,
    val heightCm: Double = 0.0,
    val gender: String = "",
    val primaryGoal: String = "",
    val isGuest: Boolean = false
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

