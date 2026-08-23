package com.example.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * Official Weight Loss module color system.
 *
 * Single source of truth for every color used across the Weight Loss
 * experience (Home, Progress, AI Coach, Goal Selection, Profile, etc).
 * Screens should reference these tokens instead of declaring their own
 * hard-coded Color(0x...) values so the module stays visually consistent
 * and themeable from one place.
 */

// Primary
val WeightLossPrimary = Color(0xFF1F7A5C)
val WeightLossPrimaryDark = Color(0xFF14503C)
val WeightLossPrimaryLight = Color(0xFF5CAE8E)

// Secondary
val WeightLossSecondary = Color(0xFF2E8B8B)
val WeightLossSecondaryLight = Color(0xFF8FC7C7)

// Accent
val WeightLossAccent = Color(0xFFFF8B5E)

// Backgrounds & Surfaces
val WeightLossBackground = Color(0xFFF6FAF7)
val WeightLossSurface = Color(0xFFFFFFFF)
val WeightLossSurfaceElevated = Color(0xFFEFF6F1)
val WeightLossInputBackground = Color(0xFFEDF3EE)

// Text
val WeightLossTextPrimary = Color(0xFF1B2B24)
val WeightLossTextSecondary = Color(0xFF4C5F55)
val WeightLossTextMuted = Color(0xFF8A9A92)
val WeightLossTextDisabled = Color(0xFFB8C4BE)
val WeightLossTextOnPrimary = Color(0xFFFFFFFF)

// Borders
val WeightLossBorder = Color(0xFFDCE6E0)
val WeightLossDivider = Color(0xFFE7EEE9)

// Progress & Status
val WeightLossProgressActive = Color(0xFF1F7A5C)
val WeightLossProgressTrack = Color(0xFFDCE9E1)
val WeightLossGoalComplete = Color(0xFF2FA66B)

// Semantic
val WeightLossSuccess = Color(0xFF2FA66B)
val WeightLossWarning = Color(0xFFE8A23D)
val WeightLossError = Color(0xFFD65A5A)
val WeightLossInfo = Color(0xFF3E8FB0)
