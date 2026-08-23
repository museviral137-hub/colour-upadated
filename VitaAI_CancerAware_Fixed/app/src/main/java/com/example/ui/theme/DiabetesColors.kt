package com.example.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Official Diabetes-Friendly module color system — "Stable Blue Clinical".
 *
 * Single source of truth for every color used across the Diabetes-Friendly
 * experience (History, Progress, etc). Screens should reference these
 * tokens instead of declaring their own hard-coded Color(0x...) values so
 * the module stays visually consistent and themeable from one place.
 */

// Primary
val DiabetesPrimary = Color(0xFF1E5F8C)
val DiabetesSecondary = Color(0xFF3F8E86)
val DiabetesAccent = Color(0xFFC99A44)

// Backgrounds & Surfaces
val DiabetesBackground = Color(0xFFF4F7F9)
val DiabetesSurface = Color(0xFFFFFFFF)

// Text
val DiabetesTextPrimary = Color(0xFF1F2A33)
val DiabetesTextSecondary = Color(0xFF5C6B75)

// Semantic
val DiabetesSuccess = Color(0xFF4C8B5A)
val DiabetesWarning = Color(0xFFD9A441)
val DiabetesHigh = Color(0xFFC1483D)

// Borders
val DiabetesDivider = Color(0xFFE1E8ED)
