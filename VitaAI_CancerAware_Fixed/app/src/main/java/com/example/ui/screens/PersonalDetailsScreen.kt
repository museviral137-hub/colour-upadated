package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Bloodtype
import androidx.compose.material.icons.outlined.Cake
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.DirectionsWalk
import androidx.compose.material.icons.outlined.FamilyRestroom
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Link
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.MonitorHeart
import androidx.compose.material.icons.outlined.MonitorWeight
import androidx.compose.material.icons.outlined.NotificationsActive
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Repeat
import androidx.compose.material.icons.outlined.RestaurantMenu
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Straighten
import androidx.compose.material.icons.outlined.TrackChanges
import androidx.compose.material.icons.outlined.Vaccines
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.NutritionGoal
import com.example.repository.GoalManager
import com.example.ui.theme.WeightLossBackground
import com.example.ui.theme.WeightLossBorder
import com.example.ui.theme.WeightLossDivider
import com.example.ui.theme.WeightLossPrimary
import com.example.ui.theme.WeightLossPrimaryDark
import com.example.ui.theme.WeightLossPrimaryLight
import com.example.ui.theme.WeightLossSecondary
import com.example.ui.theme.WeightLossSecondaryLight
import com.example.ui.theme.WeightLossSurface
import com.example.ui.theme.WeightLossTextMuted
import com.example.ui.theme.WeightLossTextPrimary
import com.example.ui.theme.WeightLossTextSecondary
import java.text.SimpleDateFormat
import java.util.Locale

/**
 * Personal Details page.
 *
 * Single scrollable screen. Every field listed below is edited INLINE, in
 * place, on this same screen — there are no secondary "edit" destinations.
 * The only navigation in/out of this screen is the back arrow, which
 * returns to Profile.
 */

private val PD_ACTIVE_GOAL_BG = Color(0xFFE3F2EA)

private val genderOptions = listOf("Woman", "Man", "Non-binary", "Prefer not to say")
private val activityOptions = listOf(
    "Sedentary",
    "Lightly active",
    "Moderately active",
    "Very active",
    "Extremely active"
)
private val reminderFrequencyOptions = listOf(
    "Weekly",
    "Monthly",
    "Every 3 months",
    "Every 6 months",
    "Yearly"
)
private val healthyLifestyleGoalOptions = listOf(
    "Maintain a healthy weight",
    "Reduce processed foods",
    "Increase fiber intake",
    "Stay physically active"
)
private val loggingFrequencyOptions = listOf(
    "Daily",
    "Twice daily",
    "Weekly",
    "Off"
)
private val glucoseUnitOptions = listOf("mg/dL", "mmol/L")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonalDetailsScreen(
    onBack: () -> Unit = {}
) {
    // Which single row (if any) is currently expanded into its editing state.
    var editingKey by rememberSaveable { mutableStateOf<String?>(null) }

    // The user's currently selected goal drives which goal-specific settings
    // section is shown prominently below. Reuses the same single source of
    // truth (GoalManager) that Goal Selection and Home already observe.
    val activeGoal by GoalManager.selectedGoal.collectAsState()

    // ---- Personal information -------------------------------------------------
    var fullName by rememberSaveable { mutableStateOf("Maya Patel") }
    var dateOfBirth by rememberSaveable { mutableStateOf("14 Sep 1992") }
    var age by rememberSaveable { mutableStateOf("32") }
    var gender by rememberSaveable { mutableStateOf("Woman") }
    var height by rememberSaveable { mutableStateOf("168 cm") }

    // ---- Weight loss settings ---------------------------------------------------
    var currentWeight by rememberSaveable { mutableStateOf("164.2 lb") }
    var goalWeight by rememberSaveable { mutableStateOf("145.5 lb") }
    var activityLevel by rememberSaveable { mutableStateOf("Moderately active") }
    var dailyStepGoal by rememberSaveable { mutableStateOf("8,000 steps") }
    var dailyWaterGoal by rememberSaveable { mutableStateOf("2.2 L") }
    var dailyCalorieGoal by rememberSaveable { mutableStateOf("1,750 kcal") }
    var dailyProteinGoal by rememberSaveable { mutableStateOf("95 g") }

    // ---- Cancer Awareness settings -------------------------------------------
    var screeningReminders by rememberSaveable { mutableStateOf("Every 6 months") }
    var screeningHistory by rememberSaveable { mutableStateOf("Not specified") }
    var familyHistory by rememberSaveable { mutableStateOf("Not specified") }
    var riskFactors by rememberSaveable { mutableStateOf("Not specified") }
    var healthyLifestyleGoal by rememberSaveable { mutableStateOf("Maintain a healthy weight") }
    var cancerReminderFrequency by rememberSaveable { mutableStateOf("Every 6 months") }

    // ---- Diabetes settings ---------------------------------------------------
    var glucoseTargetRange by rememberSaveable { mutableStateOf("70–180 mg/dL") }
    var glucoseLoggingReminder by rememberSaveable { mutableStateOf("Daily") }
    var mealLoggingReminder by rememberSaveable { mutableStateOf("Daily") }
    var diabetesWaterGoal by rememberSaveable { mutableStateOf("2.4 L") }
    var diabetesActivityGoal by rememberSaveable { mutableStateOf("30 min") }
    var glucoseUnits by rememberSaveable { mutableStateOf("mg/dL") }

    // ---- Health information -------------------------------------------------
    var medicalConditions by rememberSaveable { mutableStateOf("None added") }
    var foodAllergies by rememberSaveable { mutableStateOf("Peanuts") }
    var currentMedications by rememberSaveable { mutableStateOf("Add medications") }

    var showDatePicker by remember { mutableStateOf(false) }
    val dateFormatter = remember { SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH) }

    if (showDatePicker) {
        val initialMillis = remember {
            try { dateFormatter.parse(dateOfBirth)?.time } catch (e: Exception) { null }
        }
        val datePickerState = rememberDatePickerState(initialSelectedDateMillis = initialMillis)
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    datePickerState.selectedDateMillis?.let { millis ->
                        dateOfBirth = dateFormatter.format(java.util.Date(millis))
                    }
                    showDatePicker = false
                    editingKey = null
                }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showDatePicker = false }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    Scaffold(
        topBar = {
            PersonalDetailsHeader(onBack = onBack, onSave = { editingKey = null })
        },
        containerColor = WeightLossBackground,
        modifier = Modifier.testTag("personal_details_screen")
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Active Goal card
            item {
                ActiveGoalStaticCard(activeGoal = activeGoal)
            }

            // Personal information
            item {
                PDSectionHeader(
                    title = "Personal information",
                    subtitle = "Details used to tailor your experience."
                )
            }
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = WeightLossSurface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, WeightLossBorder),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        EditableTextRow(
                            rowKey = "full_name",
                            icon = Icons.Outlined.Person,
                            label = "Full name",
                            value = fullName,
                            editingKey = editingKey,
                            onExpand = { editingKey = "full_name" },
                            onConfirm = { fullName = it; editingKey = null },
                            testTag = "pd_row_full_name"
                        )
                        PDDivider()
                        EditableDateRow(
                            icon = Icons.Outlined.Cake,
                            label = "Date of birth",
                            value = dateOfBirth,
                            onClick = { showDatePicker = true; editingKey = "dob" },
                            testTag = "pd_row_dob"
                        )
                        PDDivider()
                        EditableTextRow(
                            rowKey = "age",
                            icon = Icons.Outlined.Schedule,
                            label = "Age",
                            value = age,
                            editingKey = editingKey,
                            onExpand = { editingKey = "age" },
                            onConfirm = { age = it; editingKey = null },
                            keyboardType = KeyboardType.Number,
                            testTag = "pd_row_age"
                        )
                        PDDivider()
                        EditableChoiceRow(
                            rowKey = "gender",
                            icon = Icons.Outlined.Person,
                            label = "Gender",
                            value = gender,
                            options = genderOptions,
                            editingKey = editingKey,
                            onExpand = { editingKey = "gender" },
                            onSelect = { gender = it; editingKey = null },
                            testTag = "pd_row_gender"
                        )
                        PDDivider()
                        EditableTextRow(
                            rowKey = "height",
                            icon = Icons.Outlined.Straighten,
                            label = "Height",
                            value = height,
                            editingKey = editingKey,
                            onExpand = { editingKey = "height" },
                            onConfirm = { height = it; editingKey = null },
                            testTag = "pd_row_height",
                            isLast = true
                        )
                    }
                }
            }

            // Goal-specific settings sections. The section matching the
            // user's currently active goal is placed first so it reads as
            // "prominent"; the other two goals' settings remain available
            // below in a stable order. Nothing about each section's own
            // behavior changes based on ordering.
            val goalSectionOrder = listOf(NutritionGoal.WEIGHT_LOSS, NutritionGoal.CANCER_AWARE, NutritionGoal.DIABETES_FRIENDLY)
                .sortedByDescending { it == activeGoal }

            goalSectionOrder.forEach { goal ->
                when (goal) {
                    NutritionGoal.WEIGHT_LOSS -> weightLossSettingsSection(
                        editingKey = editingKey,
                        onEditingKeyChange = { editingKey = it },
                        currentWeight = currentWeight,
                        onCurrentWeightChange = { currentWeight = it },
                        goalWeight = goalWeight,
                        onGoalWeightChange = { goalWeight = it },
                        activityLevel = activityLevel,
                        onActivityLevelChange = { activityLevel = it },
                        dailyStepGoal = dailyStepGoal,
                        onDailyStepGoalChange = { dailyStepGoal = it },
                        dailyWaterGoal = dailyWaterGoal,
                        onDailyWaterGoalChange = { dailyWaterGoal = it },
                        dailyCalorieGoal = dailyCalorieGoal,
                        onDailyCalorieGoalChange = { dailyCalorieGoal = it },
                        dailyProteinGoal = dailyProteinGoal,
                        onDailyProteinGoalChange = { dailyProteinGoal = it }
                    )
                    NutritionGoal.CANCER_AWARE -> cancerAwarenessSettingsSection(
                        editingKey = editingKey,
                        onEditingKeyChange = { editingKey = it },
                        screeningReminders = screeningReminders,
                        onScreeningRemindersChange = { screeningReminders = it },
                        screeningHistory = screeningHistory,
                        onScreeningHistoryChange = { screeningHistory = it },
                        familyHistory = familyHistory,
                        onFamilyHistoryChange = { familyHistory = it },
                        riskFactors = riskFactors,
                        onRiskFactorsChange = { riskFactors = it },
                        healthyLifestyleGoal = healthyLifestyleGoal,
                        onHealthyLifestyleGoalChange = { healthyLifestyleGoal = it },
                        reminderFrequency = cancerReminderFrequency,
                        onReminderFrequencyChange = { cancerReminderFrequency = it }
                    )
                    else -> diabetesSettingsSection(
                        editingKey = editingKey,
                        onEditingKeyChange = { editingKey = it },
                        glucoseTargetRange = glucoseTargetRange,
                        onGlucoseTargetRangeChange = { glucoseTargetRange = it },
                        glucoseLoggingReminder = glucoseLoggingReminder,
                        onGlucoseLoggingReminderChange = { glucoseLoggingReminder = it },
                        mealLoggingReminder = mealLoggingReminder,
                        onMealLoggingReminderChange = { mealLoggingReminder = it },
                        dailyWaterGoal = diabetesWaterGoal,
                        onDailyWaterGoalChange = { diabetesWaterGoal = it },
                        dailyActivityGoal = diabetesActivityGoal,
                        onDailyActivityGoalChange = { diabetesActivityGoal = it },
                        glucoseUnits = glucoseUnits,
                        onGlucoseUnitsChange = { glucoseUnits = it }
                    )
                }
            }

            // Health information
            item {
                PDSectionHeader(
                    title = "Health information",
                    subtitle = "Optional details shared securely with VitaAI."
                )
            }
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = WeightLossSurface),
                    border = androidx.compose.foundation.BorderStroke(1.dp, WeightLossBorder),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        EditableTextRow(
                            rowKey = "medical_conditions",
                            icon = Icons.Outlined.Favorite,
                            label = "Medical conditions",
                            value = medicalConditions,
                            editingKey = editingKey,
                            onExpand = { editingKey = "medical_conditions" },
                            onConfirm = { medicalConditions = it; editingKey = null },
                            helperText = "Add any conditions that may affect your plan.",
                            testTag = "pd_row_medical_conditions"
                        )
                        PDDivider()
                        EditableTextRow(
                            rowKey = "food_allergies",
                            icon = Icons.Outlined.Info,
                            label = "Food allergies",
                            value = foodAllergies,
                            editingKey = editingKey,
                            onExpand = { editingKey = "food_allergies" },
                            onConfirm = { foodAllergies = it; editingKey = null },
                            testTag = "pd_row_food_allergies"
                        )
                        PDDivider()
                        EditableTextRow(
                            rowKey = "current_medications",
                            icon = Icons.Outlined.Vaccines,
                            label = "Current medications",
                            value = currentMedications,
                            editingKey = editingKey,
                            onExpand = { editingKey = "current_medications" },
                            onConfirm = { currentMedications = it; editingKey = null },
                            testTag = "pd_row_current_medications",
                            isLast = true
                        )
                    }
                }
            }

            // Bottom Save Changes button
            item {
                Button(
                    onClick = { editingKey = null },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("pd_btn_save_changes"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = WeightLossPrimary,
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = "Save Changes",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun PersonalDetailsHeader(
    onBack: () -> Unit,
    onSave: () -> Unit
) {
    Surface(color = WeightLossBackground, modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = CircleShape,
                color = WeightLossSurface,
                border = androidx.compose.foundation.BorderStroke(1.dp, WeightLossBorder),
                modifier = Modifier
                    .size(40.dp)
                    .clickable(onClick = onBack)
                    .testTag("pd_btn_back")
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = WeightLossTextPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Text(
                text = "Personal Details",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = WeightLossTextPrimary,
                    fontSize = 17.sp
                ),
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp)
            )
            Text(
                text = "Save",
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = WeightLossPrimary,
                    fontSize = 15.sp
                ),
                modifier = Modifier
                    .clickable(onClick = onSave)
                    .testTag("pd_btn_save_top")
            )
        }
    }
}

@Composable
private fun ActiveGoalStaticCard(activeGoal: NutritionGoal) {
    val icon = when (activeGoal) {
        NutritionGoal.CANCER_AWARE -> Icons.Outlined.Shield
        NutritionGoal.DIABETES_FRIENDLY -> Icons.Outlined.Bloodtype
        else -> Icons.Outlined.TrackChanges
    }
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = PD_ACTIVE_GOAL_BG,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = WeightLossSurface,
                modifier = Modifier.size(36.dp)
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = WeightLossPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Column {
                Text(
                    text = "ACTIVE GOAL",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = WeightLossPrimary,
                        fontSize = 11.sp
                    )
                )
                Text(
                    text = activeGoal.shortName,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = WeightLossTextPrimary,
                        fontSize = 16.sp
                    )
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Your settings are personalized for your current goal.",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = WeightLossTextSecondary,
                        fontSize = 12.sp
                    )
                )
            }
        }
    }
}

@Composable
private fun PDSectionHeader(title: String, subtitle: String) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                color = WeightLossTextPrimary,
                fontSize = 16.sp
            )
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall.copy(
                color = WeightLossTextSecondary,
                fontSize = 12.sp
            )
        )
    }
}

@Composable
private fun PDDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(start = 52.dp, end = 16.dp),
        color = WeightLossDivider,
        thickness = 0.5.dp
    )
}

/**
 * Weight Loss settings section — unchanged in behavior/values from the
 * original Personal Details page, only relocated so it can be reordered
 * alongside the other two goal-specific sections.
 */
private fun LazyListScope.weightLossSettingsSection(
    editingKey: String?,
    onEditingKeyChange: (String?) -> Unit,
    currentWeight: String,
    onCurrentWeightChange: (String) -> Unit,
    goalWeight: String,
    onGoalWeightChange: (String) -> Unit,
    activityLevel: String,
    onActivityLevelChange: (String) -> Unit,
    dailyStepGoal: String,
    onDailyStepGoalChange: (String) -> Unit,
    dailyWaterGoal: String,
    onDailyWaterGoalChange: (String) -> Unit,
    dailyCalorieGoal: String,
    onDailyCalorieGoalChange: (String) -> Unit,
    dailyProteinGoal: String,
    onDailyProteinGoalChange: (String) -> Unit
) {
    item {
        PDSectionHeader(
            title = "Weight Loss settings",
            subtitle = "Settings for your active goal."
        )
    }
    item {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = WeightLossSurface),
            border = androidx.compose.foundation.BorderStroke(1.dp, WeightLossBorder),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                EditableTextRow(
                    rowKey = "current_weight",
                    icon = Icons.Outlined.MonitorWeight,
                    label = "Current weight",
                    value = currentWeight,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("current_weight") },
                    onConfirm = { onCurrentWeightChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_current_weight"
                )
                PDDivider()
                EditableTextRow(
                    rowKey = "goal_weight",
                    icon = Icons.Outlined.TrackChanges,
                    label = "Goal weight",
                    value = goalWeight,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("goal_weight") },
                    onConfirm = { onGoalWeightChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_goal_weight"
                )
                PDDivider()
                EditableChoiceRow(
                    rowKey = "activity_level",
                    icon = Icons.Outlined.MonitorHeart,
                    label = "Activity level",
                    value = activityLevel,
                    options = activityOptions,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("activity_level") },
                    onSelect = { onActivityLevelChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_activity_level"
                )
                PDDivider()
                EditableTextRow(
                    rowKey = "step_goal",
                    icon = Icons.Outlined.DirectionsWalk,
                    label = "Daily step goal",
                    value = dailyStepGoal,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("step_goal") },
                    onConfirm = { onDailyStepGoalChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_step_goal"
                )
                PDDivider()
                EditableTextRow(
                    rowKey = "water_goal",
                    icon = Icons.Outlined.WaterDrop,
                    label = "Daily water goal",
                    value = dailyWaterGoal,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("water_goal") },
                    onConfirm = { onDailyWaterGoalChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_water_goal"
                )
                PDDivider()
                EditableTextRow(
                    rowKey = "calorie_goal",
                    icon = Icons.Outlined.LocalFireDepartment,
                    label = "Daily calorie goal",
                    value = dailyCalorieGoal,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("calorie_goal") },
                    onConfirm = { onDailyCalorieGoalChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_calorie_goal"
                )
                PDDivider()
                EditableTextRow(
                    rowKey = "protein_goal",
                    icon = Icons.Outlined.Link,
                    label = "Daily protein goal",
                    value = dailyProteinGoal,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("protein_goal") },
                    onConfirm = { onDailyProteinGoalChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_protein_goal",
                    isLast = true
                )
            }
        }
    }
}

/**
 * Cancer Awareness settings section. All values here are simple,
 * user-editable settings/reminders — no diagnosis, screening result
 * interpretation, or computed risk prediction is generated by the app.
 */
private fun LazyListScope.cancerAwarenessSettingsSection(
    editingKey: String?,
    onEditingKeyChange: (String?) -> Unit,
    screeningReminders: String,
    onScreeningRemindersChange: (String) -> Unit,
    screeningHistory: String,
    onScreeningHistoryChange: (String) -> Unit,
    familyHistory: String,
    onFamilyHistoryChange: (String) -> Unit,
    riskFactors: String,
    onRiskFactorsChange: (String) -> Unit,
    healthyLifestyleGoal: String,
    onHealthyLifestyleGoalChange: (String) -> Unit,
    reminderFrequency: String,
    onReminderFrequencyChange: (String) -> Unit
) {
    item {
        PDSectionHeader(
            title = "Cancer Awareness settings",
            subtitle = "Settings for your active goal."
        )
    }
    item {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = WeightLossSurface),
            border = androidx.compose.foundation.BorderStroke(1.dp, WeightLossBorder),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                EditableChoiceRow(
                    rowKey = "screening_reminders",
                    icon = Icons.Outlined.NotificationsActive,
                    label = "Screening reminders",
                    value = screeningReminders,
                    options = reminderFrequencyOptions,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("screening_reminders") },
                    onSelect = { onScreeningRemindersChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_screening_reminders"
                )
                PDDivider()
                EditableTextRow(
                    rowKey = "screening_history",
                    icon = Icons.Outlined.History,
                    label = "Screening history",
                    value = screeningHistory,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("screening_history") },
                    onConfirm = { onScreeningHistoryChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_screening_history"
                )
                PDDivider()
                EditableTextRow(
                    rowKey = "family_history",
                    icon = Icons.Outlined.FamilyRestroom,
                    label = "Family history",
                    value = familyHistory,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("family_history") },
                    onConfirm = { onFamilyHistoryChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_family_history"
                )
                PDDivider()
                EditableTextRow(
                    rowKey = "risk_factors",
                    icon = Icons.Outlined.Shield,
                    label = "Risk factors",
                    value = riskFactors,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("risk_factors") },
                    onConfirm = { onRiskFactorsChange(it); onEditingKeyChange(null) },
                    helperText = "Factors you'd like to keep on record — not a medical assessment.",
                    testTag = "pd_row_risk_factors"
                )
                PDDivider()
                EditableChoiceRow(
                    rowKey = "healthy_lifestyle_goal",
                    icon = Icons.Outlined.TrackChanges,
                    label = "Healthy lifestyle goal",
                    value = healthyLifestyleGoal,
                    options = healthyLifestyleGoalOptions,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("healthy_lifestyle_goal") },
                    onSelect = { onHealthyLifestyleGoalChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_healthy_lifestyle_goal"
                )
                PDDivider()
                EditableChoiceRow(
                    rowKey = "cancer_reminder_frequency",
                    icon = Icons.Outlined.Repeat,
                    label = "Reminder frequency",
                    value = reminderFrequency,
                    options = reminderFrequencyOptions,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("cancer_reminder_frequency") },
                    onSelect = { onReminderFrequencyChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_cancer_reminder_frequency"
                )
            }
        }
    }
}

/**
 * Diabetes settings section.
 */
private fun LazyListScope.diabetesSettingsSection(
    editingKey: String?,
    onEditingKeyChange: (String?) -> Unit,
    glucoseTargetRange: String,
    onGlucoseTargetRangeChange: (String) -> Unit,
    glucoseLoggingReminder: String,
    onGlucoseLoggingReminderChange: (String) -> Unit,
    mealLoggingReminder: String,
    onMealLoggingReminderChange: (String) -> Unit,
    dailyWaterGoal: String,
    onDailyWaterGoalChange: (String) -> Unit,
    dailyActivityGoal: String,
    onDailyActivityGoalChange: (String) -> Unit,
    glucoseUnits: String,
    onGlucoseUnitsChange: (String) -> Unit
) {
    item {
        PDSectionHeader(
            title = "Diabetes settings",
            subtitle = "Settings for your active goal."
        )
    }
    item {
        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = WeightLossSurface),
            border = androidx.compose.foundation.BorderStroke(1.dp, WeightLossBorder),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {
                EditableTextRow(
                    rowKey = "glucose_target_range",
                    icon = Icons.Outlined.Bloodtype,
                    label = "Glucose target range",
                    value = glucoseTargetRange,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("glucose_target_range") },
                    onConfirm = { onGlucoseTargetRangeChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_glucose_target_range"
                )
                PDDivider()
                EditableChoiceRow(
                    rowKey = "glucose_logging_reminder",
                    icon = Icons.Outlined.NotificationsActive,
                    label = "Glucose logging reminder",
                    value = glucoseLoggingReminder,
                    options = loggingFrequencyOptions,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("glucose_logging_reminder") },
                    onSelect = { onGlucoseLoggingReminderChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_glucose_logging_reminder"
                )
                PDDivider()
                EditableChoiceRow(
                    rowKey = "meal_logging_reminder",
                    icon = Icons.Outlined.RestaurantMenu,
                    label = "Meal logging reminder",
                    value = mealLoggingReminder,
                    options = loggingFrequencyOptions,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("meal_logging_reminder") },
                    onSelect = { onMealLoggingReminderChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_meal_logging_reminder"
                )
                PDDivider()
                EditableTextRow(
                    rowKey = "diabetes_water_goal",
                    icon = Icons.Outlined.WaterDrop,
                    label = "Daily water goal",
                    value = dailyWaterGoal,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("diabetes_water_goal") },
                    onConfirm = { onDailyWaterGoalChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_diabetes_water_goal"
                )
                PDDivider()
                EditableTextRow(
                    rowKey = "diabetes_activity_goal",
                    icon = Icons.Outlined.DirectionsWalk,
                    label = "Daily activity goal",
                    value = dailyActivityGoal,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("diabetes_activity_goal") },
                    onConfirm = { onDailyActivityGoalChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_diabetes_activity_goal"
                )
                PDDivider()
                EditableChoiceRow(
                    rowKey = "glucose_units",
                    icon = Icons.Outlined.MonitorHeart,
                    label = "Preferred glucose units",
                    value = glucoseUnits,
                    options = glucoseUnitOptions,
                    editingKey = editingKey,
                    onExpand = { onEditingKeyChange("glucose_units") },
                    onSelect = { onGlucoseUnitsChange(it); onEditingKeyChange(null) },
                    testTag = "pd_row_glucose_units"
                )
            }
        }
    }
}

@Composable
private fun PDRowIcon(icon: ImageVector) {
    Box(
        modifier = Modifier
            .size(36.dp)
            .background(WeightLossSecondaryLight.copy(alpha = 0.3f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = WeightLossSecondary,
            modifier = Modifier.size(18.dp)
        )
    }
}

/**
 * A row that, in its normal state, shows a label/value pair with a chevron.
 * Tapping it expands an inline text field (with a confirm checkmark) in the
 * SAME row/card — no navigation of any kind occurs.
 */
@Composable
private fun EditableTextRow(
    rowKey: String,
    icon: ImageVector,
    label: String,
    value: String,
    editingKey: String?,
    onExpand: () -> Unit,
    onConfirm: (String) -> Unit,
    testTag: String,
    helperText: String? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    isLast: Boolean = false
) {
    val isEditing = editingKey == rowKey
    var draft by remember(isEditing) { mutableStateOf(value) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (!isEditing) Modifier.clickable(onClick = onExpand) else Modifier
            )
            .padding(horizontal = 16.dp, vertical = if (isLast) 16.dp else 14.dp)
            .testTag(testTag),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        PDRowIcon(icon)
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = WeightLossTextMuted,
                    fontSize = 12.sp
                )
            )
            if (isEditing) {
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    value = draft,
                    onValueChange = { draft = it },
                    singleLine = true,
                    textStyle = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = WeightLossPrimary,
                        unfocusedBorderColor = WeightLossBorder
                    ),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("${testTag}_input")
                )
            } else {
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = WeightLossTextPrimary,
                        fontSize = 15.sp
                    )
                )
                if (helperText != null) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = helperText,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = WeightLossTextMuted,
                            fontSize = 11.sp
                        )
                    )
                }
            }
        }
        if (isEditing) {
            IconButton(
                onClick = { onConfirm(draft) },
                modifier = Modifier
                    .size(32.dp)
                    .testTag("${testTag}_confirm")
            ) {
                Icon(
                    imageVector = Icons.Outlined.Check,
                    contentDescription = "Confirm",
                    tint = WeightLossPrimary
                )
            }
        } else {
            Icon(
                imageVector = Icons.Outlined.ChevronRight,
                contentDescription = null,
                tint = WeightLossTextMuted,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

/**
 * A row whose value is chosen from a fixed set of options. Tapping it
 * expands the option list inline, in place, on the same card/page.
 */
@Composable
private fun EditableChoiceRow(
    rowKey: String,
    icon: ImageVector,
    label: String,
    value: String,
    options: List<String>,
    editingKey: String?,
    onExpand: () -> Unit,
    onSelect: (String) -> Unit,
    testTag: String
) {
    val isEditing = editingKey == rowKey

    Column(modifier = Modifier.testTag(testTag)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onExpand)
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PDRowIcon(icon)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = WeightLossTextMuted,
                        fontSize = 12.sp
                    )
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = WeightLossTextPrimary,
                        fontSize = 15.sp
                    )
                )
            }
            Icon(
                imageVector = Icons.Outlined.ChevronRight,
                contentDescription = null,
                tint = WeightLossTextMuted,
                modifier = Modifier.size(20.dp)
            )
        }
        if (isEditing) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 64.dp, end = 16.dp, bottom = 12.dp)
            ) {
                options.forEach { option ->
                    val selected = option == value
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (selected) WeightLossPrimaryLight.copy(alpha = 0.18f) else Color.Transparent)
                            .clickable { onSelect(option) }
                            .padding(horizontal = 10.dp, vertical = 10.dp)
                            .testTag("${testTag}_opt_${option.replace(" ", "_")}"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = option,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                                color = if (selected) WeightLossPrimaryDark else WeightLossTextPrimary,
                                fontSize = 14.sp
                            )
                        )
                        if (selected) {
                            Icon(
                                imageVector = Icons.Outlined.Check,
                                contentDescription = null,
                                tint = WeightLossPrimary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * Date-of-birth row. Android has no true inline calendar widget, so per the
 * spec a compact DatePickerDialog modal is used — it opens directly over
 * this same Personal Details screen and returns to it immediately; it is
 * NOT a separate destination/screen/route.
 */
@Composable
private fun EditableDateRow(
    icon: ImageVector,
    label: String,
    value: String,
    onClick: () -> Unit,
    testTag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp)
            .testTag(testTag),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        PDRowIcon(icon)
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(
                    color = WeightLossTextMuted,
                    fontSize = 12.sp
                )
            )
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = WeightLossTextPrimary,
                    fontSize = 15.sp
                )
            )
        }
        Icon(
            imageVector = Icons.Outlined.ChevronRight,
            contentDescription = null,
            tint = WeightLossTextMuted,
            modifier = Modifier.size(20.dp)
        )
    }
}
