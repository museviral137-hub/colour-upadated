package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Egg
import androidx.compose.material.icons.outlined.Grain
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.LocalFlorist
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.Warning
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.DirectionsWalk
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.automirrored.filled.TrendingDown
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import com.example.navigation.Screen
import com.example.ui.components.AppBottomBar
import com.example.ui.components.GoalSelectionBottomSheet
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R

// Shared Color Palette for Unified Design System
private val PrimaryPurple = Color(0xFF6D28D9)
private val LightPurpleBg = Color(0xFFF5F3FF)
private val PurpleBorder = Color(0xFFDDD6FE)
private val GreenAccent = Color(0xFF16A34A)
private val AmberAccent = Color(0xFFEA580C)
private val RedAccent = Color(0xFFDC2626)
private val WaterBlue = Color(0xFF2563EB)
private val AppBackground = Color(0xFFF8F9FE)
private val PrimaryTextColor = Color(0xFF111827)
private val SecondaryTextColor = Color(0xFF6B7280)
private val CardBorderColor = Color(0xFFE5E7EB)

// Cancer-Aware-only nutrient colors (per official Cancer-Aware design spec).
// Applied only when activeGoal == CANCER_AWARE; every other goal keeps the
// shared GreenAccent/AmberAccent/RedAccent palette above untouched.
private val CancerFiberGreen = Color(0xFF16A34A)
private val CancerFruitsVegBlue = Color(0xFF0284C7)
private val CancerWholeGrainAmber = Color(0xFFD97706)
private val CancerProcessedMeatRed = Color(0xFFDC2626)

// ==================================================================
// Weight Loss Home — dedicated color system (goal-specific, never used
// by Cancer-Aware Home). Values per the approved Weight Loss UX spec.
// ==================================================================
private val WLPrimaryGreen = Color(0xFF1F7A5C)
private val WLPrimaryDark = Color(0xFF14503C)
private val WLPrimaryLight = Color(0xFF5CAE8E)
private val WLTeal = Color(0xFF2E8B8B)
private val WLLightTeal = Color(0xFF8FC7C7)
private val WLCoral = Color(0xFFFF8B5E)
private val WLSuccess = Color(0xFF2FA66B)
private val WLBlue = Color(0xFF3E8FB0)
private val WLAmber = Color(0xFFE8A23D)
private val WLBackground = Color(0xFFF6FAF7)
private val WLCard = Color(0xFFFFFFFF)
private val WLPrimaryText = Color(0xFF1B2B24)
private val WLSecondaryText = Color(0xFF4C5F55)
private val WLMutedText = Color(0xFF8A9A92)
private val WLBorder = Color(0xFFDCE6E0)
private val WLProgressTrack = Color(0xFFDCE9E1)

// ==================================================================
// Diabetes-Friendly Home — dedicated color system (goal-specific, never
// used by any other goal's Home). Matches the approved Diabetes-Friendly
// Home reference design.
// ==================================================================
private val DBOverviewBlue = Color(0xFF1E3A5F)
private val DBOverviewBlueDark = Color(0xFF15293F)
private val DBTeal = Color(0xFF2E8B8B)
private val DBGreen = Color(0xFF2FA66B)
private val DBAmber = Color(0xFFE8A23D)
private val DBCoral = Color(0xFFE07A45)
private val DBBackground = Color(0xFFF7F9FC)
private val DBCard = Color(0xFFFFFFFF)
private val DBPrimaryText = Color(0xFF15202B)
private val DBSecondaryText = Color(0xFF5B6B7A)
private val DBMutedText = Color(0xFF8A97A3)
private val DBBorder = Color(0xFFE3E8EE)
private val DBTipGreen = Color(0xFF2E7D4F)

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onNavigate: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()
    var showGoalSheet by remember { mutableStateOf(false) }
    var showAddWaterSheet by remember { mutableStateOf(false) }
    var showManualWaterInput by remember { mutableStateOf(false) }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    var syncSuccessMsg by remember { mutableStateOf<String?>(null) }

    if (showGoalSheet) {
        GoalSelectionBottomSheet(
            selectedGoal = uiState.activeGoal,
            onGoalSelected = { goal ->
                viewModel.selectGoal(goal)
            },
            onDismissRequest = { showGoalSheet = false }
        )
    }

    if (showAddWaterSheet) {
        AddWaterBottomSheet(
            onPresetSelected = { amountMl ->
                viewModel.addWaterIntake(amountMl / 1000.0)
                showAddWaterSheet = false
            },
            onManualSelected = {
                showAddWaterSheet = false
                showManualWaterInput = true
            },
            onDismissRequest = { showAddWaterSheet = false }
        )
    }

    if (showManualWaterInput) {
        ManualWaterInputDialog(
            onConfirm = { amountMl ->
                viewModel.addWaterIntake(amountMl / 1000.0)
                showManualWaterInput = false
            },
            onDismissRequest = { showManualWaterInput = false }
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = Color.White,
                modifier = Modifier.width(310.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        // User Profile Header in Drawer
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Surface(
                                modifier = Modifier
                                    .size(52.dp)
                                    .clip(CircleShape),
                                color = PrimaryPurple.copy(alpha = 0.12f),
                                border = androidx.compose.foundation.BorderStroke(2.dp, PrimaryPurple)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(
                                        imageVector = Icons.Default.Person,
                                        contentDescription = "Profile",
                                        tint = PrimaryPurple,
                                        modifier = Modifier.size(30.dp)
                                    )
                                }
                            }

                            Column {
                                Text(
                                    text = if (uiState.activeGoal == com.example.model.NutritionGoal.WEIGHT_LOSS) "Gogo Ji" else "Alex Morgan",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 17.sp,
                                        color = PrimaryTextColor
                                    )
                                )
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = Color(0xFFEFF6FF)
                                ) {
                                    Text(
                                        text = "Goal: Weight Loss (181.4 lb)",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = WaterBlue,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 11.sp
                                        ),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }

                        androidx.compose.material3.HorizontalDivider(
                            color = CardBorderColor,
                            thickness = 1.dp
                        )

                        Text(
                            text = "NAVIGATION",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = SecondaryTextColor,
                                fontSize = 11.sp,
                                letterSpacing = 1.sp
                            )
                        )

                        // 1. Food Analysis History — for the Weight Loss goal this
                        // is the approved "Daily Analysis History" screen; every
                        // other goal keeps the existing Food Analysis History
                        // screen and label completely unchanged.
                        NavigationDrawerItem(
                            label = {
                                Text(
                                    text = if (uiState.activeGoal == com.example.model.NutritionGoal.WEIGHT_LOSS) {
                                        "Daily Analysis History"
                                    } else {
                                        "Food Analysis History"
                                    },
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp
                                )
                            },
                            icon = {
                                Icon(
                                    imageVector = Icons.Default.QrCodeScanner,
                                    contentDescription = null,
                                    tint = PrimaryPurple
                                )
                            },
                            selected = false,
                            onClick = {
                                scope.launch { drawerState.close() }
                                if (uiState.activeGoal == com.example.model.NutritionGoal.WEIGHT_LOSS) {
                                    onNavigate(Screen.DailyAnalysisHistory.route)
                                } else {
                                    onNavigate(Screen.FoodAnalysisHistory.route)
                                }
                            },
                            colors = NavigationDrawerItemDefaults.colors(
                                unselectedContainerColor = LightPurpleBg
                            ),
                            shape = RoundedCornerShape(12.dp)
                        )

                        // 2. Permanent History
                        NavigationDrawerItem(
                            label = {
                                Text(
                                    text = "Permanent History Reports",
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 14.sp
                                )
                            },
                            icon = {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    tint = SecondaryTextColor
                                )
                            },
                            selected = false,
                            onClick = {
                                scope.launch { drawerState.close() }
                                onNavigate(Screen.History.route)
                            },
                            shape = RoundedCornerShape(12.dp)
                        )

                        // 3. Progress & Analytics
                        NavigationDrawerItem(
                            label = {
                                Text(
                                    text = "Progress & Analytics",
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 14.sp
                                )
                            },
                            icon = {
                                Icon(
                                    imageVector = Icons.Default.Refresh,
                                    contentDescription = null,
                                    tint = SecondaryTextColor
                                )
                            },
                            selected = false,
                            onClick = {
                                scope.launch { drawerState.close() }
                                onNavigate(Screen.Progress.route)
                            },
                            shape = RoundedCornerShape(12.dp)
                        )

                        // 4. AI Nutrition Coach
                        NavigationDrawerItem(
                            label = {
                                Text(
                                    text = "AI Nutrition Coach",
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 14.sp
                                )
                            },
                            icon = {
                                Icon(
                                    imageVector = Icons.Outlined.AutoAwesome,
                                    contentDescription = null,
                                    tint = Color(0xFFA855F7)
                                )
                            },
                            selected = false,
                            onClick = {
                                scope.launch { drawerState.close() }
                                onNavigate(Screen.AICoach.route)
                            },
                            shape = RoundedCornerShape(12.dp)
                        )

                        // 5. Profile & Settings
                        NavigationDrawerItem(
                            label = {
                                Text(
                                    text = "Profile & Settings",
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 14.sp
                                )
                            },
                            icon = {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = null,
                                    tint = SecondaryTextColor
                                )
                            },
                            selected = false,
                            onClick = {
                                scope.launch { drawerState.close() }
                                onNavigate(Screen.Profile.route)
                            },
                            shape = RoundedCornerShape(12.dp)
                        )
                    }

                    // End-of-Day AI Sync Box
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = LightPurpleBg),
                        border = androidx.compose.foundation.BorderStroke(1.dp, PurpleBorder),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Outlined.AutoAwesome,
                                    contentDescription = null,
                                    tint = PrimaryPurple,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "End-of-Day AI Sync",
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = PrimaryPurple
                                    )
                                )
                            }
                            Text(
                                text = "Processes today's food analysis history into permanent record.",
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontSize = 11.sp,
                                    color = SecondaryTextColor,
                                    lineHeight = 15.sp
                                )
                            )
                            Button(
                                onClick = {
                                    syncSuccessMsg = "Daily report saved to Permanent History!"
                                    scope.launch { drawerState.close() }
                                },
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = PrimaryPurple),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(36.dp)
                            ) {
                                Text(
                                    text = "Run End-of-Day Sync",
                                    style = MaterialTheme.typography.labelMedium.copy(
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White,
                                        fontSize = 12.sp
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    ) {
        val isWeightLossGoal = uiState.activeGoal == com.example.model.NutritionGoal.WEIGHT_LOSS
        val isDiabetesGoal = uiState.activeGoal == com.example.model.NutritionGoal.DIABETES_FRIENDLY

        Scaffold(
            bottomBar = {
                AppBottomBar(
                    currentRoute = Screen.Home.route,
                    onNavigate = onNavigate,
                    activeColor = if (isWeightLossGoal) WLPrimaryGreen else if (isDiabetesGoal) DBOverviewBlue else Color(0xFF6D5EF6)
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { onNavigate(Screen.FoodAnalysis.route) },
                    shape = CircleShape,
                    containerColor = Color.Black,
                    contentColor = Color.White,
                    modifier = Modifier.testTag("fab_scan_food_home")
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Scan Food",
                        tint = Color.White
                    )
                }
            },
            containerColor = if (isWeightLossGoal) WLBackground else if (isDiabetesGoal) DBBackground else AppBackground,
            modifier = Modifier.testTag("home_screen")
        ) { innerPadding ->
            if (isWeightLossGoal) {
                // ============================================================
                // WEIGHT LOSS HOME — goal-specific experience. Entirely separate
                // from the Cancer-Aware layout below; do not share composables
                // in a way that could affect the Cancer-Aware design.
                // ============================================================
                WeightLossHomeContent(
                    data = uiState.weightLossHome,
                    notificationCount = uiState.notificationCount,
                    innerPadding = innerPadding,
                    onMenuClick = { scope.launch { drawerState.open() } },
                    onProfileClick = { onNavigate(Screen.Profile.route) },
                    onSeePlan = { onNavigate(Screen.Progress.route) },
                    onLogMeal = { onNavigate(Screen.AiProcessing.route) },
                    onScanFood = { onNavigate(Screen.FoodAnalysis.route) },
                    onViewAllMeals = { onNavigate(Screen.History.route) },
                    onViewCoach = { onNavigate(Screen.AICoach.route) },
                    onSwitchGoal = { showGoalSheet = true }
                )
                return@Scaffold
            }
            if (isDiabetesGoal) {
                // ============================================================
                // DIABETES-FRIENDLY HOME — goal-specific experience, mirroring
                // how Weight Loss Home is isolated above. Entirely separate
                // from the Cancer-Aware layout below; does not affect any
                // other goal's Home design.
                // ============================================================
                DiabetesHomeContent(
                    data = uiState.diabetesHome,
                    notificationCount = uiState.notificationCount,
                    innerPadding = innerPadding,
                    onMenuClick = { scope.launch { drawerState.open() } },
                    onProfileClick = { onNavigate(Screen.Profile.route) },
                    onScanFood = { onNavigate(Screen.FoodAnalysis.route) },
                    onAddMeal = { onNavigate(Screen.AiProcessing.route) },
                    onLogGlucose = { onNavigate(Screen.AiProcessing.route) },
                    onAiInsight = { onNavigate(Screen.AICoach.route) },
                    onAskAiCoach = { onNavigate(Screen.AICoach.route) },
                    onViewHistory = { onNavigate(Screen.History.route) }
                )
                return@Scaffold
            }
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Header: Menu, Greeting, Notification, Avatar
                HomeHeaderSection(
                    greeting = uiState.greetingMessage,
                    subtitle = uiState.subtitleMessage,
                    notificationCount = uiState.notificationCount,
                    onMenuClick = { scope.launch { drawerState.open() } },
                    onNotificationClick = { },
                    onProfileClick = { onNavigate(Screen.Profile.route) }
                )

                if (syncSuccessMsg != null) {
                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFDCFCE7)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = syncSuccessMsg!!,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = GreenAccent,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            )
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = GreenAccent,
                                modifier = Modifier
                                    .size(20.dp)
                                    .clickable { syncSuccessMsg = null }
                            )
                        }
                    }
                }

            // Goal Banner Card ("Cancer-Aware Nutrition")
            GoalBannerSection(
                title = uiState.currentGoalTitle,
                description = uiState.currentGoalDescription,
                isCancerAware = uiState.activeGoal == com.example.model.NutritionGoal.CANCER_AWARE,
                onSwitchGoal = { showGoalSheet = true },
                onLearnMore = { }
            )

            // Quick Actions Section
            QuickActionsSection(
                onScanFood = { onNavigate(Screen.FoodAnalysis.route) },
                onSearchFood = { onNavigate(Screen.AiProcessing.route) },
                onVoiceInput = { onNavigate(Screen.AiProcessing.route) },
                onAddMeal = { onNavigate(Screen.AiProcessing.route) },
                isCancerAware = uiState.activeGoal == com.example.model.NutritionGoal.CANCER_AWARE
            )

            // Water Intake Card
            WaterIntakeSection(
                currentLiters = uiState.waterIntakeLiters,
                targetLiters = uiState.waterTargetLiters,
                isCancerAware = uiState.activeGoal == com.example.model.NutritionGoal.CANCER_AWARE,
                onAddWater = { viewModel.addWaterIntake() },
                onOpenAddWaterSheet = { showAddWaterSheet = true }
            )

            // Today's Progress Section
            TodayProgressSection(
                progressPercentage = uiState.progressPercentage,
                fiberProgress = uiState.fiberProgress,
                fruitsVeggiesProgress = uiState.fruitsVeggiesProgress,
                wholeGrainsProgress = uiState.wholeGrainsProgress,
                processedMeatProgress = uiState.processedMeatProgress,
                activeGoal = uiState.activeGoal
            )

            // Recent Food Analysis (full-width card)
            RecentFoodAnalysisSection(
                recentAnalysis = uiState.recentAnalysis,
                isCancerAware = uiState.activeGoal == com.example.model.NutritionGoal.CANCER_AWARE,
                onViewFullAnalysis = { onNavigate(Screen.FoodAnalysisResult.route) }
            )

            // Nutrition Score + Healthy Streak (compact pair)
            ScoreStreakSection(
                nutritionScore = uiState.nutritionScore,
                scoreStatus = uiState.nutritionScoreStatus,
                streakDays = uiState.healthyStreakDays,
                isCancerAware = uiState.activeGoal == com.example.model.NutritionGoal.CANCER_AWARE
            )

            // Today's Meals Section (hidden on Cancer-Aware Home only;
            // unchanged for all other goal variants)
            if (uiState.activeGoal != com.example.model.NutritionGoal.CANCER_AWARE) {
                TodayMealsSection(
                    meals = uiState.meals,
                    onViewAll = { onNavigate(Screen.History.route) },
                    isCancerAware = false
                )
            }

            // AI Insight Card
            AiInsightSection(
                insightText = uiState.aiInsightText,
                isCancerAware = uiState.activeGoal == com.example.model.NutritionGoal.CANCER_AWARE
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
}

@Composable
private fun HomeHeaderSection(
    greeting: String,
    subtitle: String,
    notificationCount: Int,
    onMenuClick: () -> Unit,
    onNotificationClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("home_header"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            IconButton(
                onClick = onMenuClick,
                modifier = Modifier
                    .size(44.dp)
                    .testTag("btn_menu")
            ) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menu",
                    tint = PrimaryTextColor,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = greeting,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        lineHeight = 26.sp,
                        color = PrimaryTextColor
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 13.sp,
                        color = SecondaryTextColor
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Notification Bell with Badge
            IconButton(
                onClick = onNotificationClick,
                modifier = Modifier
                    .size(44.dp)
                    .testTag("btn_notifications")
            ) {
                BadgedBox(
                    badge = {
                        if (notificationCount > 0) {
                            Badge(
                                containerColor = RedAccent,
                                contentColor = Color.White
                            ) {
                                Text(text = notificationCount.toString(), fontSize = 11.sp)
                            }
                        }
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Notifications",
                        tint = PrimaryTextColor,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }

            // User Profile Avatar
            Surface(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onProfileClick)
                    .testTag("btn_profile_avatar"),
                color = PrimaryPurple.copy(alpha = 0.12f),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, PrimaryPurple)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile",
                        tint = PrimaryPurple,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun GoalBannerSection(
    title: String,
    description: String,
    isCancerAware: Boolean = false,
    onSwitchGoal: () -> Unit,
    onLearnMore: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("card_goal_banner"),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFFF3F0FF),
                            Color(0xFFEBE5FF)
                        )
                    )
                )
                .border(1.dp, PurpleBorder, RoundedCornerShape(22.dp))
                .padding(20.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Top Tag + Switch Goal Button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = PrimaryPurple,
                            modifier = Modifier.size(30.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Security,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Text(
                            text = "YOUR GOAL",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = PrimaryPurple,
                                fontSize = 12.sp,
                                letterSpacing = 0.5.sp
                            )
                        )
                    }

                    // Switch Goal Pill Button
                    Surface(
                        onClick = onSwitchGoal,
                        shape = RoundedCornerShape(50),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        modifier = Modifier.testTag("btn_switch_goal")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = null,
                                tint = PrimaryPurple,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "Switch Goal",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryPurple,
                                    fontSize = 12.sp
                                )
                            )
                        }
                    }
                }

                // Main Goal Title & Description
                Column(modifier = Modifier.fillMaxWidth(0.65f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = PrimaryTextColor,
                            fontSize = 22.sp
                        )
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = SecondaryTextColor,
                            fontSize = 13.sp,
                            lineHeight = 18.sp
                        )
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))

                // Learn More Button
                Button(
                    onClick = onLearnMore,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryPurple,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .height(44.dp)
                        .testTag("btn_learn_more")
                ) {
                    Text(
                        text = "Learn More",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            // Purple Ribbon Vector Illustration Canvas Overlay
            Box(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .size(125.dp)
                    .padding(end = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height

                    if (!isCancerAware) {
                        // Soft background glow
                        drawCircle(
                            color = Color(0xFFDDD6FE).copy(alpha = 0.5f),
                            radius = w * 0.45f,
                            center = Offset(w * 0.5f, h * 0.5f)
                        )

                        // Purple Ribbon representation
                        drawCircle(
                            color = Color(0xFF8B5CF6).copy(alpha = 0.2f),
                            radius = w * 0.35f,
                            center = Offset(w * 0.5f, h * 0.4f)
                        )

                        // Ribbon Loop
                        drawRoundRect(
                            color = Color(0xFF7C3AED),
                            topLeft = Offset(w * 0.35f, h * 0.2f),
                            size = Size(w * 0.3f, h * 0.45f),
                            cornerRadius = CornerRadius(20f, 20f)
                        )
                        drawRoundRect(
                            color = Color(0xFFF3F0FF),
                            topLeft = Offset(w * 0.42f, h * 0.28f),
                            size = Size(w * 0.16f, h * 0.25f),
                            cornerRadius = CornerRadius(12f, 12f)
                        )
                    }
                }
                if (isCancerAware) {
                    // Cancer Awareness home page logo (replaces the previous
                    // hand-drawn ribbon Canvas illustration for this goal only;
                    // the else-branch Canvas above still renders for every
                    // other goal, unchanged).
                    Image(
                        painter = painterResource(id = R.drawable.cancer_awareness_logo),
                        contentDescription = "Cancer Awareness",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

@Composable
private fun TodayProgressSection(
    progressPercentage: Int,
    fiberProgress: NutrientProgress,
    fruitsVeggiesProgress: NutrientProgress,
    wholeGrainsProgress: NutrientProgress,
    processedMeatProgress: NutrientProgress,
    activeGoal: com.example.model.NutritionGoal = com.example.model.NutritionGoal.WEIGHT_LOSS
) {
    val useSpacedUnits = activeGoal == com.example.model.NutritionGoal.CANCER_AWARE
    val isCancerAwareGoal = activeGoal == com.example.model.NutritionGoal.CANCER_AWARE
    val fiberColor = if (isCancerAwareGoal) CancerFiberGreen else GreenAccent
    val fruitsVeggiesColor = if (isCancerAwareGoal) CancerFruitsVegBlue else GreenAccent
    val wholeGrainsColor = if (isCancerAwareGoal) CancerWholeGrainAmber else AmberAccent
    val processedMeatColor = if (isCancerAwareGoal) CancerProcessedMeatRed else RedAccent
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("section_todays_progress"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Section Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Today's Progress",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = PrimaryTextColor,
                    fontSize = 18.sp
                )
            )
            Text(
                text = "$progressPercentage% Complete",
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = PrimaryPurple,
                    fontSize = 14.sp
                )
            )
        }

        // 2x2 Grid of Nutrient Progress Cards (icon + name + status + bar + value)
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(androidx.compose.foundation.layout.IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                NutrientBarCard(
                    progress = fiberProgress,
                    color = fiberColor,
                    icon = Icons.Outlined.LocalFlorist,
                    useSpacedUnits = useSpacedUnits,
                    modifier = Modifier.weight(1f)
                )
                NutrientBarCard(
                    progress = fruitsVeggiesProgress,
                    color = fruitsVeggiesColor,
                    icon = Icons.Outlined.Egg,
                    useSpacedUnits = useSpacedUnits,
                    modifier = Modifier.weight(1f)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(androidx.compose.foundation.layout.IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                NutrientBarCard(
                    progress = wholeGrainsProgress,
                    color = wholeGrainsColor,
                    icon = Icons.Outlined.Grain,
                    useSpacedUnits = useSpacedUnits,
                    modifier = Modifier.weight(1f)
                )
                NutrientBarCard(
                    progress = processedMeatProgress,
                    color = processedMeatColor,
                    icon = Icons.Outlined.Restaurant,
                    useSpacedUnits = useSpacedUnits,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

// Status word shown above the progress bar (e.g. "On track", "Building", "Limit").
private fun nutrientStatusLabel(progress: NutrientProgress): String = when {
    progress.isWarning -> "Limit"
    progress.isAchieved -> "On track"
    else -> "Building"
}

// Short badge shown at the end of the row (e.g. "Good", "Limit").
private fun nutrientBadgeLabel(progress: NutrientProgress): String = when {
    progress.isWarning -> "Limit"
    progress.isAchieved -> "Good"
    else -> "Building"
}

@Composable
private fun NutrientBarCard(
    progress: NutrientProgress,
    color: Color,
    icon: ImageVector,
    useSpacedUnits: Boolean = false,
    modifier: Modifier = Modifier
) {
    val statusColor = if (progress.isWarning) RedAccent else color
    Card(
        modifier = modifier
            .fillMaxHeight()
            .testTag("card_nutrient_${progress.name.lowercase().replace(" ", "_")}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, CardBorderColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Icon + name/status on the left, badge on the right
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = statusColor.copy(alpha = 0.12f),
                        modifier = Modifier.size(30.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = icon,
                                contentDescription = progress.name,
                                tint = statusColor,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                    Column {
                        Text(
                            text = progress.name,
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = PrimaryTextColor
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = nutrientStatusLabel(progress),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = SecondaryTextColor
                            )
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = statusColor.copy(alpha = 0.12f)
                ) {
                    Text(
                        text = nutrientBadgeLabel(progress),
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = statusColor
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            LinearProgressIndicator(
                progress = { (progress.current / progress.target).toFloat().coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = statusColor,
                trackColor = statusColor.copy(alpha = 0.14f),
                strokeCap = StrokeCap.Round
            )

            val currentText = if (progress.current % 1.0 == 0.0) progress.current.toInt().toString() else progress.current.toString()
            val targetText = progress.target.toInt().toString()
            val valueText = if (useSpacedUnits) {
                "$currentText ${progress.unit} of $targetText ${progress.unit}"
            } else {
                "$currentText${progress.unit} of $targetText${progress.unit}"
            }
            Text(
                text = valueText,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontSize = 11.sp,
                    color = SecondaryTextColor,
                    fontWeight = FontWeight.Medium
                )
            )
        }
    }
}

@Composable
private fun RecentFoodAnalysisSection(
    recentAnalysis: RecentFoodAnalysisData,
    isCancerAware: Boolean = false,
    onViewFullAnalysis: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("section_recent_analysis"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Recent Food Analysis",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = PrimaryTextColor,
                    fontSize = 18.sp
                )
            )
            Text(
                text = "View all",
                style = MaterialTheme.typography.labelLarge.copy(
                    color = PrimaryPurple,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                ),
                modifier = Modifier.clickable { onViewFullAnalysis() }
            )
        }

        Card(
            onClick = onViewFullAnalysis,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("card_recent_analysis"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, CardBorderColor)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Large food image with consistent aspect ratio and rounded corners
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFFEF3C7))
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        drawRoundRect(
                            color = Color(0xFFB91C1C).copy(alpha = 0.85f),
                            topLeft = Offset(size.width * 0.06f, size.height * 0.30f),
                            size = Size(size.width * 0.88f, size.height * 0.18f),
                            cornerRadius = CornerRadius(10f, 10f)
                        )
                        drawRoundRect(
                            color = Color(0xFF991B1B).copy(alpha = 0.85f),
                            topLeft = Offset(size.width * 0.06f, size.height * 0.55f),
                            size = Size(size.width * 0.88f, size.height * 0.18f),
                            cornerRadius = CornerRadius(10f, 10f)
                        )
                    }
                }

                // Name + status pill, score on the right
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = recentAnalysis.title,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = PrimaryTextColor
                                ),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = RedAccent.copy(alpha = 0.12f)
                            ) {
                                Text(
                                    text = "LIMIT",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        color = RedAccent,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 10.sp
                                    ),
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Text(
                            text = recentAnalysis.alertMessage,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontSize = 12.sp,
                                color = GreenAccent,
                                fontWeight = FontWeight.Medium
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Text(
                        text = "${recentAnalysis.score}",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp,
                            color = PrimaryTextColor
                        )
                    )
                }

                // Recommendation box
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(LightPurpleBg, RoundedCornerShape(12.dp))
                        .padding(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.AutoAwesome,
                        contentDescription = null,
                        tint = PrimaryPurple,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = recentAnalysis.description,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 12.sp,
                            color = PrimaryTextColor,
                            lineHeight = 17.sp
                        )
                    )
                }

                // Primary action button
                Button(
                    onClick = onViewFullAnalysis,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = PrimaryPurple,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp)
                        .testTag("btn_view_full_analysis")
                ) {
                    Text(
                        text = "View full analysis",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ScoreStreakSection(
    nutritionScore: Int,
    scoreStatus: String,
    streakDays: Int,
    isCancerAware: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(androidx.compose.foundation.layout.IntrinsicSize.Min)
            .testTag("section_score_streak"),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Nutrition Score
        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .testTag("card_nutrition_score"),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, CardBorderColor)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Nutrition Score",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = PrimaryTextColor,
                            fontSize = 12.sp
                        ),
                        textAlign = TextAlign.Center
                    )
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = "Info",
                        tint = SecondaryTextColor,
                        modifier = Modifier.size(13.dp)
                    )
                }

                Box(
                    modifier = Modifier.size(64.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        progress = { (nutritionScore / 100f).coerceIn(0f, 1f) },
                        modifier = Modifier.fillMaxSize(),
                        color = PrimaryPurple,
                        trackColor = PrimaryPurple.copy(alpha = 0.15f),
                        strokeWidth = 6.dp,
                        strokeCap = StrokeCap.Round
                    )
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = nutritionScore.toString(),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = PrimaryTextColor,
                                fontSize = 20.sp
                            )
                        )
                        Text(
                            text = "/100",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontSize = 9.sp,
                                color = SecondaryTextColor
                            )
                        )
                    }
                }

                Text(
                    text = scoreStatus,
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = PrimaryPurple,
                        fontSize = 13.sp
                    )
                )
            }
        }

        // Healthy Streak
        Card(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
                .testTag("card_healthy_streak"),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, CardBorderColor)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Healthy Streak",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = PrimaryTextColor,
                        fontSize = 12.sp
                    ),
                    textAlign = TextAlign.Center
                )

                Surface(
                    shape = CircleShape,
                    color = Color(0xFFFFF7ED),
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.LocalFireDepartment,
                            contentDescription = "Streak",
                            tint = Color(0xFFEA580C),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Text(
                    text = "$streakDays",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = PrimaryTextColor,
                        fontSize = 22.sp
                    )
                )

                Text(
                    text = "Days · Keep it up!",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = SecondaryTextColor,
                        fontSize = 11.sp
                    ),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun WaterIntakeSection(
    currentLiters: Double,
    targetLiters: Double,
    isCancerAware: Boolean = false,
    onAddWater: () -> Unit,
    onOpenAddWaterSheet: (() -> Unit)? = null
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("card_water_intake"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, CardBorderColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = CircleShape,
                    color = WaterBlue.copy(alpha = 0.12f),
                    modifier = Modifier.size(42.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Default.WaterDrop,
                            contentDescription = "Water",
                            tint = WaterBlue,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    if (isCancerAware) {
                        Text(
                            text = "Water Intake",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = PrimaryTextColor,
                                fontSize = 15.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "$currentLiters L / $targetLiters L",
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = WaterBlue,
                                fontSize = 14.sp
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "Water Intake",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryTextColor,
                                    fontSize = 15.sp
                                )
                            )
                            Text(
                                text = "${currentLiters}L / ${targetLiters}L",
                                style = MaterialTheme.typography.titleSmall.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = WaterBlue,
                                    fontSize = 14.sp
                                )
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    LinearProgressIndicator(
                        progress = { (currentLiters / targetLiters).toFloat().coerceIn(0f, 1f) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp)),
                        color = WaterBlue,
                        trackColor = WaterBlue.copy(alpha = 0.15f),
                        strokeCap = StrokeCap.Round
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            // Add Water Button
            Surface(
                onClick = if (isCancerAware) {
                    {
                        if (onOpenAddWaterSheet != null) {
                            onOpenAddWaterSheet.invoke()
                        }
                    }
                } else {
                    onAddWater
                },
                shape = RoundedCornerShape(50),
                color = WaterBlue.copy(alpha = 0.12f),
                modifier = Modifier.testTag("btn_add_water")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(text = "🥤", fontSize = 16.sp)
                    Text(
                        text = "+ Add",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = WaterBlue,
                            fontSize = 13.sp
                        )
                    )
                }
            }
        }
    }
}

// Cancer-Aware-only Water Intake feature: preset amount picker.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddWaterBottomSheet(
    onPresetSelected: (Double) -> Unit,
    onManualSelected: () -> Unit,
    onDismissRequest: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val presets = listOf(100.0, 200.0, 250.0, 300.0)

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        sheetState = sheetState,
        containerColor = Color.White,
        modifier = Modifier.testTag("add_water_sheet")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "Add Water",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = PrimaryTextColor,
                    fontSize = 18.sp
                )
            )

            Spacer(modifier = Modifier.height(4.dp))

            presets.forEach { amountMl ->
                Surface(
                    onClick = { onPresetSelected(amountMl) },
                    shape = RoundedCornerShape(14.dp),
                    color = LightPurpleBg,
                    border = androidx.compose.foundation.BorderStroke(1.dp, PurpleBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("water_preset_${amountMl.toInt()}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.WaterDrop,
                            contentDescription = null,
                            tint = WaterBlue,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "${amountMl.toInt()} ml",
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = PrimaryTextColor,
                                fontSize = 15.sp
                            )
                        )
                    }
                }
            }

            Surface(
                onClick = onManualSelected,
                shape = RoundedCornerShape(14.dp),
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, PurpleBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("water_preset_manual")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = null,
                        tint = PrimaryPurple,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Manual",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontWeight = FontWeight.SemiBold,
                            color = PrimaryPurple,
                            fontSize = 15.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

// Cancer-Aware-only Water Intake feature: manual ml entry.
@Composable
private fun ManualWaterInputDialog(
    onConfirm: (Double) -> Unit,
    onDismissRequest: () -> Unit
) {
    var amountText by remember { mutableStateOf("") }
    val amountMl = amountText.toDoubleOrNull()
    val isValid = amountMl != null && amountMl > 0.0

    AlertDialog(
        onDismissRequest = onDismissRequest,
        modifier = Modifier.testTag("manual_water_dialog"),
        title = {
            Text(
                text = "Enter water amount",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = PrimaryTextColor
                )
            )
        },
        text = {
            OutlinedTextField(
                value = amountText,
                onValueChange = { input ->
                    if (input.all { it.isDigit() }) amountText = input
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                suffix = { Text("ml") },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("manual_water_input")
            )
        },
        confirmButton = {
            Button(
                onClick = { amountMl?.let(onConfirm) },
                enabled = isValid,
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryPurple),
                modifier = Modifier.testTag("btn_manual_water_add")
            ) {
                Text("Add")
            }
        },
        dismissButton = {
            Button(
                onClick = onDismissRequest,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = SecondaryTextColor
                ),
                elevation = null
            ) {
                Text("Cancel")
            }
        }
    )
}

@Composable
private fun QuickActionsSection(
    onScanFood: () -> Unit,
    onSearchFood: () -> Unit,
    onVoiceInput: () -> Unit,
    onAddMeal: () -> Unit,
    isCancerAware: Boolean = false
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("section_quick_actions"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Quick Actions",
            style = MaterialTheme.typography.titleLarge.copy(
                fontWeight = FontWeight.Bold,
                color = PrimaryTextColor,
                fontSize = 18.sp
            )
        )

        // 2-column x 2-row grid, equal card heights, left-aligned content
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(androidx.compose.foundation.layout.IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                QuickActionTile(
                    title = "Scan Food",
                    subtitle = "Analyze instantly",
                    icon = Icons.Default.QrCodeScanner,
                    iconContainerColor = WaterBlue,
                    onClick = onScanFood,
                    modifier = Modifier.weight(1f)
                )
                QuickActionTile(
                    title = "Search Food",
                    subtitle = "Find healthy foods",
                    icon = Icons.Default.Search,
                    iconContainerColor = SecondaryTextColor,
                    onClick = onSearchFood,
                    modifier = Modifier.weight(1f)
                )
            }
            // Cancer-Aware Home: Quick Actions shows only Scan Food + Search Food.
            // Voice Input / Add Meal remain available on all other goal variants.
            if (!isCancerAware) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(androidx.compose.foundation.layout.IntrinsicSize.Min),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    QuickActionTile(
                        title = "Voice Input",
                        subtitle = "Speak to add",
                        icon = Icons.Default.Mic,
                        iconContainerColor = WaterBlue,
                        onClick = onVoiceInput,
                        modifier = Modifier.weight(1f)
                    )
                    QuickActionTile(
                        title = "Add Meal",
                        subtitle = "Log your meal",
                        icon = Icons.Default.Add,
                        iconContainerColor = PrimaryPurple,
                        onClick = onAddMeal,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickActionTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    iconContainerColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier
            .fillMaxHeight()
            .heightIn(min = 96.dp)
            .testTag("action_${title.lowercase().replace(" ", "_")}"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, CardBorderColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = iconContainerColor.copy(alpha = 0.12f),
                modifier = Modifier.size(38.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = title,
                        tint = iconContainerColor,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        color = PrimaryTextColor
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontSize = 11.sp,
                        color = SecondaryTextColor
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun TodayMealsSection(
    meals: List<HomeMealItem>,
    onViewAll: () -> Unit,
    isCancerAware: Boolean = false
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("section_todays_meals"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Today's Meals",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = PrimaryTextColor,
                    fontSize = 18.sp
                )
            )
            if (!isCancerAware) {
                Text(
                    text = "View All",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = PrimaryPurple,
                        fontSize = 14.sp
                    ),
                    modifier = Modifier.clickable { onViewAll() }
                )
            }
        }

        if (isCancerAware) {
            // Cancer-Aware: fixed-size Breakfast / Lunch / Dinner cards in a swipeable pager,
            // so exactly one card is emphasized at a time with a clear "more available" affordance.
            val cancerAwareMeals = meals.filter {
                it.category.equals("Breakfast", ignoreCase = true) ||
                    it.category.equals("Lunch", ignoreCase = true) ||
                    it.category.equals("Dinner", ignoreCase = true)
            }
            val pagerState = rememberPagerState(pageCount = { cancerAwareMeals.size })
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                HorizontalPager(
                    state = pagerState,
                    contentPadding = PaddingValues(horizontal = 32.dp),
                    pageSpacing = 14.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("pager_todays_meals")
                ) { page ->
                    MealCardItem(meal = cancerAwareMeals[page], isCancerAware = true)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(cancerAwareMeals.size) { index ->
                        val isSelected = pagerState.currentPage == index
                        Box(
                            modifier = Modifier
                                .padding(horizontal = 3.dp)
                                .size(if (isSelected) 8.dp else 6.dp)
                                .background(
                                    color = if (isSelected) PrimaryPurple else PurpleBorder,
                                    shape = CircleShape
                                )
                        )
                    }
                }
            }
        } else {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(horizontal = 2.dp)
            ) {
                items(meals) { meal ->
                    MealCardItem(meal = meal)
                }
            }
        }
    }
}

@Composable
private fun MealCardItem(meal: HomeMealItem, isCancerAware: Boolean = false) {
    Card(
        modifier = Modifier
            .width(if (isCancerAware) 210.dp else 155.dp)
            .then(if (isCancerAware) Modifier.height(240.dp) else Modifier)
            .testTag("card_meal_${meal.id}"),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, CardBorderColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Food Image Box
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(if (isCancerAware) 110.dp else 90.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color(0xFFFEF3C7)),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawCircle(
                        color = Color(0xFFF59E0B).copy(alpha = 0.3f),
                        radius = size.width * 0.35f
                    )
                }
                Text(
                    text = when (meal.category.lowercase()) {
                        "breakfast" -> "🥣"
                        "lunch" -> "🥗"
                        "dinner" -> "🍣"
                        else -> "🥜"
                    },
                    fontSize = 42.sp
                )
                IconButton(
                    onClick = { },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .size(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "More",
                        tint = SecondaryTextColor,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Text(
                text = meal.category,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = SecondaryTextColor
                )
            )

            Text(
                text = meal.name,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    color = PrimaryTextColor
                ),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.height(34.dp)
            )

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = Color(0xFFDCFCE7)
            ) {
                Text(
                    text = "${meal.calories} kcal",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = Color(0xFF15803D),
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp
                    ),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
        }
    }
}

@Composable
private fun AiInsightSection(
    insightText: String,
    isCancerAware: Boolean = false
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("card_ai_insight"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            LightPurpleBg,
                            Color(0xFFEDE9FE)
                        )
                    )
                )
                .border(1.dp, PurpleBorder, RoundedCornerShape(20.dp))
                .padding(if (isCancerAware) 20.dp else 18.dp)
        ) {
            if (isCancerAware) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = PrimaryPurple,
                            modifier = Modifier.size(38.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Outlined.AutoAwesome,
                                    contentDescription = "AI Insight",
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Text(
                            text = "AI Insight",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = PrimaryPurple,
                                fontSize = 17.sp
                            )
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = insightText,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = PrimaryTextColor,
                                fontSize = 13.5.sp,
                                lineHeight = 19.sp
                            ),
                            modifier = Modifier.weight(1f)
                        )
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = Color.White.copy(alpha = 0.6f),
                            modifier = Modifier.size(56.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(text = "🥗", fontSize = 30.sp)
                            }
                        }
                    }
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Surface(
                        shape = CircleShape,
                        color = PrimaryPurple,
                        modifier = Modifier.size(42.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Outlined.AutoAwesome,
                                contentDescription = "AI Insight",
                                tint = Color.White,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "AI Insight",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = PrimaryPurple,
                                fontSize = 16.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = insightText,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = PrimaryTextColor,
                                fontSize = 13.sp,
                                lineHeight = 18.sp
                            )
                        )
                    }

                    Text(text = "🥗", fontSize = 40.sp)
                }
            }
        }
    }
}

// ======================================================================
// WEIGHT LOSS HOME
// Entirely separate composable tree, only ever invoked when the selected
// goal is Weight Loss & Management. Does not share layout code with the
// Cancer-Aware Home so the Cancer-Aware experience can never be affected
// by changes made here.
// ======================================================================

@Composable
private fun WeightLossHomeContent(
    data: WeightLossHomeData,
    notificationCount: Int,
    innerPadding: androidx.compose.foundation.layout.PaddingValues,
    onMenuClick: () -> Unit,
    onProfileClick: () -> Unit,
    onSeePlan: () -> Unit,
    onLogMeal: () -> Unit,
    onScanFood: () -> Unit,
    onViewAllMeals: () -> Unit,
    onViewCoach: () -> Unit,
    onSwitchGoal: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .testTag("weight_loss_home"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        WLHeaderSection(
            userName = data.userName,
            notificationCount = notificationCount,
            onMenuClick = onMenuClick,
            onProfileClick = onProfileClick
        )

        WLWeightJourneyHero(data = data, onSwitchGoal = onSwitchGoal)

        WLTodaysFocusSection(data = data, onSeePlan = onSeePlan)

        WLMealActionsRow(onLogMeal = onLogMeal, onScanFood = onScanFood)

        WLTodaysNutritionSection(data = data)

        WLWeightTrendSection(data = data)

        WLTodaysMealsSection(meals = data.meals, onLogMeal = onLogMeal, onViewAll = onViewAllMeals)

        WLAiCoachSection(message = data.aiCoachMessage, onViewCoach = onViewCoach)

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun WLHeaderSection(
    userName: String,
    notificationCount: Int,
    onMenuClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("wl_home_header"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            IconButton(
                onClick = onMenuClick,
                modifier = Modifier
                    .size(40.dp)
                    .testTag("wl_btn_menu")
            ) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "Menu",
                    tint = WLPrimaryText,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "Good morning, $userName \uD83D\uDC4B",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 17.sp,
                    color = WLPrimaryText
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f, fill = false)
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = WLCard,
                border = androidx.compose.foundation.BorderStroke(1.dp, WLBorder),
                modifier = Modifier
                    .size(38.dp)
                    .testTag("wl_btn_notifications")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    BadgedBox(
                        badge = {
                            if (notificationCount > 0) {
                                Badge(containerColor = WLCoral, contentColor = Color.White) {
                                    Text(text = notificationCount.toString(), fontSize = 9.sp)
                                }
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = WLPrimaryText,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                }
            }

            Surface(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onProfileClick)
                    .testTag("wl_btn_profile_avatar"),
                color = WLPrimaryLight.copy(alpha = 0.18f),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, WLPrimaryGreen)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile",
                        tint = WLPrimaryGreen,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun WLWeightJourneyHero(data: WeightLossHomeData, onSwitchGoal: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = WLPrimaryGreen,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("wl_weight_journey_hero")
    ) {
        Box {
            // Decorative trend icon, vertically centered on the trailing edge
            // (moved from top-end so it clears the Switch Goal pill above it).
            Icon(
                imageVector = Icons.Default.TrendingUp,
                contentDescription = null,
                tint = Color.White.copy(alpha = 0.16f),
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 16.dp)
                    .size(46.dp)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                // Title row + Switch Goal pill button (same component pattern
                // used on the Cancer-Aware/Diabetes Home goal banner, restyled
                // to sit on the Weight Loss hero's green background).
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Weight journey",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 17.sp
                        )
                    )

                    Surface(
                        onClick = onSwitchGoal,
                        shape = RoundedCornerShape(50),
                        color = Color.White,
                        shadowElevation = 2.dp,
                        modifier = Modifier.testTag("btn_switch_goal")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = null,
                                tint = WLPrimaryGreen,
                                modifier = Modifier.size(15.dp)
                            )
                            Text(
                                text = "Switch Goal",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = WLPrimaryGreen,
                                    fontSize = 12.sp
                                )
                            )
                        }
                    }
                }

                Text(
                    text = "A steady path, one healthy choice at a time.",
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color.White.copy(alpha = 0.85f),
                        fontSize = 12.5.sp
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column {
                        Text(
                            text = "Current weight",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color.White.copy(alpha = 0.75f),
                                fontSize = 11.sp
                            )
                        )
                        Text(
                            text = "${data.currentWeightLb} lb",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 30.sp
                            )
                        )
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "Goal weight",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = Color.White.copy(alpha = 0.75f),
                                fontSize = 11.sp
                            )
                        )
                        Text(
                            text = "${data.goalWeightLb.toInt()} lb",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 18.sp
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${data.lbsLost} lb lost",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 12.5.sp
                        )
                    )
                    Text(
                        text = "${data.journeyPercent}% of your journey",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            fontSize = 12.5.sp
                        )
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                LinearProgressIndicator(
                    progress = { (data.journeyPercent / 100f).coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp)),
                    color = Color.White,
                    trackColor = Color.White.copy(alpha = 0.25f),
                    strokeCap = StrokeCap.Round
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Started at ${data.startWeightLb} lb",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color.White.copy(alpha = 0.75f),
                            fontSize = 11.sp
                        )
                    )
                    Text(
                        text = "${data.lbsToGo} lb to go",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color.White.copy(alpha = 0.75f),
                            fontSize = 11.sp
                        )
                    )
                }
            }
        }
    }
}

private data class WLFocusMetric(
    val icon: ImageVector,
    val label: String,
    val current: String,
    val target: String,
    val percent: Int,
    val accent: Color,
    val accentBg: Color
)

@Composable
private fun WLTodaysFocusSection(data: WeightLossHomeData, onSeePlan: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("wl_section_todays_focus"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Today's Focus",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = WLPrimaryText,
                    fontSize = 17.sp
                )
            )
            Text(
                text = "See plan",
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = WLPrimaryGreen,
                    fontSize = 13.sp
                ),
                modifier = Modifier.clickable { onSeePlan() }
            )
        }

        val caloriesPct = percentOf(data.focusCaloriesCurrent, data.focusCaloriesTarget)
        val proteinPct = percentOf(data.focusProteinCurrent, data.focusProteinTarget)
        val waterPct = percentOf(data.focusWaterGlassesCurrent, data.focusWaterGlassesTarget)
        val stepsPct = percentOf(data.focusStepsCurrent, data.focusStepsTarget)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            WLFocusCard(
                metric = WLFocusMetric(
                    icon = Icons.Default.LocalFireDepartment,
                    label = "Calories",
                    current = "${data.focusCaloriesCurrent}",
                    target = "${data.focusCaloriesTarget} kcal",
                    percent = caloriesPct,
                    accent = WLPrimaryGreen,
                    accentBg = WLPrimaryLight.copy(alpha = 0.16f)
                ),
                modifier = Modifier.weight(1f)
            )
            WLFocusCard(
                metric = WLFocusMetric(
                    icon = Icons.Default.FitnessCenter,
                    label = "Protein",
                    current = "${data.focusProteinCurrent}",
                    target = "${data.focusProteinTarget} g",
                    percent = proteinPct,
                    accent = WLTeal,
                    accentBg = WLLightTeal.copy(alpha = 0.22f)
                ),
                modifier = Modifier.weight(1f)
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            WLFocusCard(
                metric = WLFocusMetric(
                    icon = Icons.Default.WaterDrop,
                    label = "Water",
                    current = "${data.focusWaterGlassesCurrent}",
                    target = "${data.focusWaterGlassesTarget} glasses",
                    percent = waterPct,
                    accent = WLTeal,
                    accentBg = WLLightTeal.copy(alpha = 0.22f)
                ),
                modifier = Modifier.weight(1f)
            )
            WLFocusCard(
                metric = WLFocusMetric(
                    icon = Icons.Default.DirectionsWalk,
                    label = "Steps",
                    current = "${data.focusStepsCurrent}",
                    target = "${data.focusStepsTarget}",
                    percent = stepsPct,
                    accent = WLBlue,
                    accentBg = WLBlue.copy(alpha = 0.12f)
                ),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

private fun percentOf(current: Int, target: Int): Int {
    if (target <= 0) return 0
    return ((current.toFloat() / target.toFloat()) * 100f).toInt().coerceIn(0, 100)
}

@Composable
private fun WLFocusCard(metric: WLFocusMetric, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = WLCard,
        border = androidx.compose.foundation.BorderStroke(1.dp, WLBorder),
        modifier = modifier.testTag("wl_focus_card_${metric.label}")
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = metric.accentBg,
                    modifier = Modifier.size(30.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = metric.icon,
                            contentDescription = null,
                            tint = metric.accent,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
                Text(
                    text = "${metric.percent}%",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = metric.accent,
                        fontSize = 12.sp
                    )
                )
            }
            Text(
                text = metric.label,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = WLPrimaryText,
                    fontSize = 13.5.sp
                )
            )
            Text(
                text = "${metric.current} / ${metric.target}",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = WLMutedText,
                    fontSize = 11.5.sp
                )
            )
            LinearProgressIndicator(
                progress = { (metric.percent / 100f).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = metric.accent,
                trackColor = WLProgressTrack,
                strokeCap = StrokeCap.Round
            )
        }
    }
}

@Composable
private fun WLMealActionsRow(onLogMeal: () -> Unit, onScanFood: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("wl_meal_actions"),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Button(
            onClick = onLogMeal,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = WLPrimaryGreen),
            modifier = Modifier
                .weight(1f)
                .height(48.dp)
                .testTag("wl_btn_log_meal")
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Log a Meal",
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    fontSize = 14.sp
                )
            )
        }
        Button(
            onClick = onScanFood,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = WLCard),
            border = androidx.compose.foundation.BorderStroke(1.dp, WLBorder),
            modifier = Modifier
                .weight(1f)
                .height(48.dp)
                .testTag("wl_btn_scan_food")
        ) {
            Icon(
                imageVector = Icons.Default.CameraAlt,
                contentDescription = null,
                tint = WLCoral,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Scan Food",
                style = MaterialTheme.typography.labelLarge.copy(
                    fontWeight = FontWeight.Bold,
                    color = WLPrimaryText,
                    fontSize = 14.sp
                )
            )
        }
    }
}

@Composable
private fun WLTodaysNutritionSection(data: WeightLossHomeData) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = WLCard,
        border = androidx.compose.foundation.BorderStroke(1.dp, WLBorder),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("wl_section_todays_nutrition")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Today's Nutrition",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = WLPrimaryText,
                        fontSize = 15.sp
                    )
                )
                Text(
                    text = "${data.caloriesRemainingToday} kcal remaining",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = WLPrimaryGreen,
                        fontSize = 12.sp
                    )
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Circular calorie indicator
                Box(
                    modifier = Modifier.size(74.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val strokeWidth = 7.dp.toPx()
                        drawArc(
                            color = WLProgressTrack,
                            startAngle = -90f,
                            sweepAngle = 360f,
                            useCenter = false,
                            style = androidx.compose.ui.graphics.drawscope.Stroke(
                                width = strokeWidth,
                                cap = StrokeCap.Round
                            )
                        )
                        val pct = percentOf(data.todayCaloriesConsumed, data.focusCaloriesTarget) / 100f
                        drawArc(
                            color = WLPrimaryGreen,
                            startAngle = -90f,
                            sweepAngle = 360f * pct,
                            useCenter = false,
                            style = androidx.compose.ui.graphics.drawscope.Stroke(
                                width = strokeWidth,
                                cap = StrokeCap.Round
                            )
                        )
                    }
                    Text(
                        text = "${data.todayCaloriesConsumed}\nkcal",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = WLPrimaryText,
                            fontSize = 11.sp,
                            textAlign = TextAlign.Center,
                            lineHeight = 12.sp
                        )
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    WLMacroBar(label = "Protein", valueText = "${data.todayProteinGrams}g", percent = percentOf(data.todayProteinGrams, 120), color = WLTeal)
                    WLMacroBar(label = "Carbs", valueText = "${data.todayCarbsGrams}g", percent = percentOf(data.todayCarbsGrams, 200), color = WLPrimaryGreen)
                    WLMacroBar(label = "Fat", valueText = "${data.todayFatGrams}g", percent = percentOf(data.todayFatGrams, 65), color = WLCoral)
                }
            }
        }
    }
}

@Composable
private fun WLMacroBar(label: String, valueText: String, percent: Int, color: Color) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = WLSecondaryText,
                    fontSize = 12.sp
                )
            )
            Text(
                text = valueText,
                style = MaterialTheme.typography.bodySmall.copy(
                    fontWeight = FontWeight.Bold,
                    color = WLPrimaryText,
                    fontSize = 12.sp
                )
            )
        }
        LinearProgressIndicator(
            progress = { (percent / 100f).coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp)),
            color = color,
            trackColor = WLProgressTrack,
            strokeCap = StrokeCap.Round
        )
    }
}

@Composable
private fun WLWeightTrendSection(data: WeightLossHomeData) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = WLCard,
        border = androidx.compose.foundation.BorderStroke(1.dp, WLBorder),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("wl_section_weight_trend")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(
                        text = "Weight Trend",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = WLPrimaryText,
                            fontSize = 15.sp
                        )
                    )
                    Text(
                        text = "Last 7 days",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = WLMutedText,
                            fontSize = 11.5.sp
                        )
                    )
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "${data.weightTrendCurrentLb} lb",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = WLPrimaryText,
                            fontSize = 15.sp
                        )
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.TrendingDown,
                            contentDescription = null,
                            tint = WLSuccess,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = data.weightTrendChangeText,
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = WLSuccess,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        )
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                data.weightTrend.forEach { point ->
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Bottom
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height((66.dp) * point.heightFraction.coerceIn(0.06f, 1f))
                                .clip(RoundedCornerShape(6.dp))
                                .background(if (point.isToday) WLPrimaryGreen else WLPrimaryLight.copy(alpha = 0.45f))
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = point.label,
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = if (point.isToday) WLPrimaryText else WLMutedText,
                                fontWeight = if (point.isToday) FontWeight.Bold else FontWeight.Normal,
                                fontSize = 10.sp
                            )
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun WLTodaysMealsSection(
    meals: List<HomeMealItem>,
    onLogMeal: () -> Unit,
    onViewAll: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("wl_section_todays_meals"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Today's Meals",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = WLPrimaryText,
                    fontSize = 17.sp
                )
            )
            Text(
                text = "+ Log Meal",
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = WLPrimaryGreen,
                    fontSize = 13.sp
                ),
                modifier = Modifier.clickable { onLogMeal() }
            )
        }

        Surface(
            shape = RoundedCornerShape(18.dp),
            color = WLCard,
            border = androidx.compose.foundation.BorderStroke(1.dp, WLBorder),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(vertical = 4.dp)) {
                meals.forEachIndexed { index, meal ->
                    WLMealRow(meal = meal, onAdd = onLogMeal)
                    if (index != meals.lastIndex) {
                        androidx.compose.material3.HorizontalDivider(color = WLBorder, thickness = 1.dp)
                    }
                }
            }
        }
    }
}

@Composable
private fun WLMealRow(meal: HomeMealItem, onAdd: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 12.dp)
            .testTag("wl_meal_row_${meal.id}"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = WLPrimaryLight.copy(alpha = 0.16f),
            modifier = Modifier.size(36.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(
                    text = when (meal.category.lowercase()) {
                        "breakfast" -> "🥣"
                        "lunch" -> "🥗"
                        "dinner" -> "🍽"
                        else -> "🍎"
                    },
                    fontSize = 16.sp
                )
            }
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = meal.category,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = WLPrimaryText,
                    fontSize = 13.5.sp
                )
            )
            Text(
                text = if (meal.isLogged) "${meal.name} \u00B7 ${meal.calories} kcal" else meal.name,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = WLMutedText,
                    fontSize = 12.sp
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        if (meal.isLogged) {
            Surface(
                shape = CircleShape,
                color = WLSuccess.copy(alpha = 0.14f),
                modifier = Modifier.size(26.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Logged",
                        tint = WLSuccess,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }
        } else {
            Surface(
                shape = CircleShape,
                color = WLProgressTrack,
                modifier = Modifier
                    .size(26.dp)
                    .clickable(onClick = onAdd)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add",
                        tint = WLSecondaryText,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun WLAiCoachSection(message: String, onViewCoach: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = WLLightTeal.copy(alpha = 0.16f),
        border = androidx.compose.foundation.BorderStroke(1.dp, WLBorder),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("wl_section_ai_coach")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(9.dp),
                        color = WLCard,
                        modifier = Modifier.size(28.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Outlined.AutoAwesome,
                                contentDescription = null,
                                tint = WLTeal,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "AI Coach",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = WLPrimaryText,
                            fontSize = 14.5.sp
                        )
                    )
                }
                Text(
                    text = "View Coach",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = WLPrimaryGreen,
                        fontSize = 12.sp
                    ),
                    modifier = Modifier.clickable { onViewCoach() }
                )
            }
            Text(
                text = message,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = WLSecondaryText,
                    fontSize = 12.5.sp,
                    lineHeight = 17.sp
                )
            )
        }
    }
}

// ======================================================================
// DIABETES-FRIENDLY HOME — goal-specific experience (see DIABETES_FRIENDLY
// branch in HomeScreen). Entirely self-contained: reads only DiabetesHomeData
// and never affects the Cancer-Aware, Weight Loss, Muscle Gain, or Heart
// Health Home layouts above.
// ======================================================================
@Composable
private fun DiabetesHomeContent(
    data: DiabetesHomeData,
    notificationCount: Int,
    innerPadding: androidx.compose.foundation.layout.PaddingValues,
    onMenuClick: () -> Unit,
    onProfileClick: () -> Unit,
    onScanFood: () -> Unit,
    onAddMeal: () -> Unit,
    onLogGlucose: () -> Unit,
    onAiInsight: () -> Unit,
    onAskAiCoach: () -> Unit,
    onViewHistory: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .testTag("diabetes_home"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        DBHeaderSection(
            userName = data.userName,
            notificationCount = notificationCount,
            onMenuClick = onMenuClick,
            onProfileClick = onProfileClick
        )

        DBTitleSection(onQuickGlucose = onLogGlucose)

        DBGlucoseOverviewCard(data = data)

        DBDailyPictureSection(data = data, onViewHistory = onViewHistory)

        DBQuickActionsSection(
            onScanFood = onScanFood,
            onAddMeal = onAddMeal,
            onLogGlucose = onLogGlucose,
            onAiInsight = onAiInsight
        )

        DBAiCoachCard(
            title = data.aiCoachTitle,
            message = data.aiCoachMessage,
            onAskAiCoach = onAskAiCoach
        )

        DBDailyTipCard(tipText = data.dailyTipText)

        Spacer(modifier = Modifier.height(8.dp))
    }
}

@Composable
private fun DBHeaderSection(
    userName: String,
    notificationCount: Int,
    onMenuClick: () -> Unit,
    onProfileClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("db_home_header"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.weight(1f)
        ) {
            // Top-left menu button intentionally removed for the Diabetes
            // experience (Home/History/Progress/AI Coach/Profile). No
            // replacement control is added; the drawer this used to open
            // remains available elsewhere (Weight Loss, Cancer-Aware) and
            // is untouched.
            Text(
                text = "Good morning, $userName \uD83D\uDC4B",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    color = DBPrimaryText
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f, fill = false)
            )
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = CircleShape,
                color = DBCard,
                border = androidx.compose.foundation.BorderStroke(1.dp, DBBorder),
                modifier = Modifier
                    .size(38.dp)
                    .testTag("db_btn_notifications")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    BadgedBox(
                        badge = {
                            if (notificationCount > 0) {
                                Badge(containerColor = DBCoral, contentColor = Color.White) {
                                    Text(text = notificationCount.toString(), fontSize = 9.sp)
                                }
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications",
                            tint = DBPrimaryText,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                }
            }

            Surface(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onProfileClick)
                    .testTag("db_btn_profile_avatar"),
                color = DBOverviewBlue.copy(alpha = 0.14f),
                border = androidx.compose.foundation.BorderStroke(1.5.dp, DBOverviewBlue)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile",
                        tint = DBOverviewBlue,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun DBTitleSection(onQuickGlucose: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("db_title_section"),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Top
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Diabetes-Friendly Eating",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 21.sp,
                    color = DBPrimaryText
                )
            )
            Text(
                text = "Smart choices for steadier glucose.",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = DBSecondaryText,
                    fontSize = 13.sp
                )
            )
        }
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = DBOverviewBlue,
            modifier = Modifier
                .size(40.dp)
                .clickable(onClick = onQuickGlucose)
                .testTag("db_btn_quick_glucose")
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Filled.TrendingUp,
                    contentDescription = "Glucose insight",
                    tint = Color.White,
                    modifier = Modifier.size(19.dp)
                )
            }
        }
    }
}

@Composable
private fun DBGlucoseOverviewCard(data: DiabetesHomeData) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = DBOverviewBlue,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("db_section_glucose_overview")
    ) {
        Column(
            modifier = Modifier
                .background(Brush.verticalGradient(listOf(DBOverviewBlue, DBOverviewBlueDark)))
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Today's Glucose Overview",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White.copy(alpha = 0.92f),
                        fontSize = 14.sp
                    )
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = Color.White
                ) {
                    Text(
                        text = data.glucoseStatusLabel,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = DBOverviewBlue,
                            fontSize = 11.sp
                        ),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text(
                            text = "${data.glucoseValue}",
                            style = MaterialTheme.typography.headlineLarge.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                fontSize = 34.sp
                            )
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = data.glucoseUnit,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = Color.White.copy(alpha = 0.8f),
                                fontSize = 13.sp
                            ),
                            modifier = Modifier.padding(bottom = 5.dp)
                        )
                    }
                    Text(
                        text = data.lastCheckedText,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color.White.copy(alpha = 0.75f),
                            fontSize = 11.5.sp
                        )
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "7-day trend",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = Color.White.copy(alpha = 0.75f),
                            fontSize = 10.5.sp
                        )
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    DBGlucoseSparkline(
                        points = data.glucoseTrend,
                        modifier = Modifier
                            .width(96.dp)
                            .height(40.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun DBGlucoseSparkline(points: List<WeightTrendPoint>, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        if (points.size < 2) return@Canvas
        val stepX = size.width / (points.size - 1)
        val path = androidx.compose.ui.graphics.Path()
        points.forEachIndexed { index, point ->
            val x = stepX * index
            val y = size.height * (1f - point.heightFraction.coerceIn(0f, 1f))
            if (index == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        drawPath(
            path = path,
            color = Color.White,
            style = androidx.compose.ui.graphics.drawscope.Stroke(
                width = 2.5.dp.toPx(),
                cap = StrokeCap.Round,
                join = androidx.compose.ui.graphics.StrokeJoin.Round
            )
        )
        val lastX = stepX * (points.size - 1)
        val lastY = size.height * (1f - points.last().heightFraction.coerceIn(0f, 1f))
        drawCircle(color = Color.White, radius = 3.dp.toPx(), center = Offset(lastX, lastY))
    }
}

@Composable
private fun DBDailyPictureSection(data: DiabetesHomeData, onViewHistory: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("db_section_daily_picture"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Your daily picture",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = DBPrimaryText,
                    fontSize = 16.sp
                )
            )
            Text(
                text = "View history",
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = DBOverviewBlue,
                    fontSize = 12.5.sp
                ),
                modifier = Modifier.clickable { onViewHistory() }
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            DBStatCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.TrendingUp,
                iconColor = DBTeal,
                tag = data.avgGlucoseTag,
                label = "Avg Glucose",
                value = "${data.avgGlucoseValue} mg/dL"
            )
            DBStatCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Outlined.Info,
                iconColor = DBGreen,
                tag = data.timeInRangeTag,
                label = "Time in Range",
                value = "${data.timeInRangePercent}%"
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            DBStatCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Outlined.Warning,
                iconColor = DBAmber,
                tag = data.glycemicLoadTag,
                label = "Glycemic Load",
                value = "${data.glycemicLoadValue}"
            )
            DBStatCard(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.Check,
                iconColor = DBGreen,
                tag = data.dailyGoalTag,
                label = "Daily Goal",
                value = "${data.dailyGoalPercent}%"
            )
        }
    }
}

@Composable
private fun DBStatCard(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    iconColor: Color,
    tag: String,
    label: String,
    value: String
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = DBCard,
        border = androidx.compose.foundation.BorderStroke(1.dp, DBBorder),
        modifier = modifier.testTag("db_stat_card_$label")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(9.dp),
                    color = iconColor.copy(alpha = 0.14f),
                    modifier = Modifier.size(28.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = iconColor,
                            modifier = Modifier.size(15.dp)
                        )
                    }
                }
                Surface(
                    shape = RoundedCornerShape(50),
                    color = iconColor.copy(alpha = 0.12f)
                ) {
                    Text(
                        text = tag,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = iconColor,
                            fontSize = 10.sp
                        ),
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = DBMutedText,
                    fontSize = 12.sp
                )
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    color = DBPrimaryText,
                    fontSize = 17.sp
                )
            )
        }
    }
}

@Composable
private fun DBQuickActionsSection(
    onScanFood: () -> Unit,
    onAddMeal: () -> Unit,
    onLogGlucose: () -> Unit,
    onAiInsight: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("db_section_quick_actions"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "Quick actions",
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                color = DBPrimaryText,
                fontSize = 16.sp
            )
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            DBQuickActionButton(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.CameraAlt,
                iconColor = DBCoral,
                label = "Scan Food",
                onClick = onScanFood,
                testTag = "db_btn_scan_food"
            )
            DBQuickActionButton(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.Add,
                iconColor = DBGreen,
                label = "Add Meal",
                onClick = onAddMeal,
                testTag = "db_btn_add_meal"
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            DBQuickActionButton(
                modifier = Modifier.weight(1f),
                icon = Icons.Filled.TrendingUp,
                iconColor = DBTeal,
                label = "Log Glucose",
                onClick = onLogGlucose,
                testTag = "db_btn_log_glucose"
            )
            DBQuickActionButton(
                modifier = Modifier.weight(1f),
                icon = Icons.Outlined.AutoAwesome,
                iconColor = DBAmber,
                label = "AI Insight",
                onClick = onAiInsight,
                testTag = "db_btn_ai_insight"
            )
        }
    }
}

@Composable
private fun DBQuickActionButton(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    iconColor: Color,
    label: String,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = DBCard,
        border = androidx.compose.foundation.BorderStroke(1.dp, DBBorder),
        modifier = modifier
            .clickable(onClick = onClick)
            .testTag(testTag)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = iconColor.copy(alpha = 0.14f),
                modifier = Modifier.size(34.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        tint = iconColor,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    color = DBPrimaryText,
                    fontSize = 12.5.sp
                )
            )
        }
    }
}

@Composable
private fun DBAiCoachCard(title: String, message: String, onAskAiCoach: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = DBCard,
        border = androidx.compose.foundation.BorderStroke(1.dp, DBBorder),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("db_section_ai_coach")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = DBTeal.copy(alpha = 0.14f),
                    modifier = Modifier.size(34.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Outlined.AutoAwesome,
                            contentDescription = null,
                            tint = DBTeal,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            color = DBPrimaryText,
                            fontSize = 15.sp
                        )
                    )
                    Text(
                        text = message,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = DBSecondaryText,
                            fontSize = 12.5.sp
                        )
                    )
                }
            }
            Button(
                onClick = onAskAiCoach,
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = DBOverviewBlue),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(46.dp)
                    .testTag("db_btn_ask_ai_coach")
            ) {
                Text(
                    text = "Ask AI Coach",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 14.sp
                    )
                )
                Spacer(modifier = Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
private fun DBDailyTipCard(tipText: String) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = DBTipGreen,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("db_section_daily_tip")
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = Color.White.copy(alpha = 0.16f),
                modifier = Modifier.size(32.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Outlined.LocalFlorist,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(17.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = "Daily tip",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White,
                        fontSize = 14.sp
                    )
                )
                Text(
                    text = tipText,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color.White.copy(alpha = 0.92f),
                        fontSize = 12.5.sp,
                        lineHeight = 17.sp
                    )
                )
            }
        }
    }
}
