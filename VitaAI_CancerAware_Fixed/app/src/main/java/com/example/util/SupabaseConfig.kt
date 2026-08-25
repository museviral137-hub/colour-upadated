package com.example.util

/**
 * Supabase configuration constants.
 * Uses publishable key only (safe for client-side use).
 */
object SupabaseConfig {
    const val SUPABASE_URL = "https://kfgnwtgdgrcbpnmvcucd.supabase.co"
    const val SUPABASE_ANON_KEY = "sb_publishable_YF6ezMxHfmb4ye-a-2ng0w_zfdGiAY2"

    /**
     * Supabase table and column names
     */
    object Tables {
        const val PROFILES = "profiles"
    }

    object Columns {
        const val USER_ID = "user_id"
        const val NAME = "name"
        const val EMAIL = "email"
        const val AGE = "age"
        const val GENDER = "gender"
        const val HEIGHT_CM = "height_cm"
        const val WEIGHT_LB = "weight_lb"
        const val PRIMARY_GOAL = "primary_goal"
        const val CREATED_AT = "created_at"
        const val UPDATED_AT = "updated_at"
    }
}
