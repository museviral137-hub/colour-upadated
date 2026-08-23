package com.example.util

import java.util.Locale

object WeightUnitUtils {
    const val KG_TO_LB_FACTOR = 2.20462

    /** Converts a legacy stored kg value to the app's current lb storage representation. */
    fun legacyKgToLb(valueInKg: Double): Double = valueInKg * KG_TO_LB_FACTOR

    /** Converts a current lb value to the legacy kg representation for older callers. */
    fun lbToKg(lb: Double): Double = lb / KG_TO_LB_FACTOR

    fun kgToLb(kg: Double): Double = legacyKgToLb(kg)

    fun formatWeightLb(value: Double, digits: Int = 1): String =
        String.format(Locale.US, "%.${digits}f", value)

    /**
     * Explicit migration helper for legacy persisted data.
     * A kg value must be converted exactly once before being used as a lb value.
     */
    fun normalizeLegacyWeight(value: Double, isLegacyKg: Boolean = false): Double =
        if (isLegacyKg) legacyKgToLb(value) else value
}
