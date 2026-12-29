package com.rk.detachment.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Brightness2
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerDefaults
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rk.detachment.data.local.entities.ScheduleRuleEntity
import com.rk.detachment.ui.components.FrostedBadge
import com.rk.detachment.ui.components.FrostedGlassCard
import com.rk.detachment.ui.components.LiquidGlassAlertDialog
import com.rk.detachment.ui.components.LiquidGlassDialogButton
import com.rk.detachment.ui.components.LiquidGlassRadioIndicator
import com.rk.detachment.ui.components.LiquidGlassSwitch
import com.rk.detachment.ui.components.LiquidGlassToggle
import com.rk.detachment.ui.components.RadialGlassBackground
import com.rk.detachment.ui.theme.EmeraldAccent
import com.rk.detachment.ui.theme.AmberAccent
import com.rk.detachment.ui.theme.GlassBorderMedium
import com.rk.detachment.ui.theme.GlassSurfaceHigh
import com.rk.detachment.ui.theme.GlassSurfaceLow
import com.rk.detachment.ui.theme.GlassSurfaceMedium
import com.rk.detachment.ui.theme.PurpleLight
import com.rk.detachment.ui.theme.PurplePrimary
import com.rk.detachment.ui.theme.PurpleSoft
import com.rk.detachment.ui.theme.RoseAccent
import com.rk.detachment.ui.theme.TextPrimary
import com.rk.detachment.ui.theme.TextSecondary
import com.rk.detachment.viewmodel.DetachmentUiState

@Composable
fun SchedulesScreen(
    uiState: DetachmentUiState,
    onNavigateToBlackout: () -> Unit,
    onToggleRule: (Int, Boolean) -> Unit,
    onSaveRule: (ScheduleRuleEntity) -> Unit,
    onDeleteRule: (ScheduleRuleEntity) -> Unit,
    onResetDefaults: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var showAddDialog by remember { mutableStateOf(false) }
    var editingRule by remember { mutableStateOf<ScheduleRuleEntity?>(null) }

    RadialGlassBackground(modifier = modifier) {
        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(top = 14.dp, bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Focus Schedules",
                                color = TextPrimary,
                                fontSize = 26.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Automatic app locking during study, work and sleep hours",
                                color = TextSecondary,
                                fontSize = 12.sp,
                                lineHeight = 16.sp
                            )
                        }
                        if (onResetDefaults != null) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = GlassSurfaceLow,
                                border = androidx.compose.foundation.BorderStroke(1.dp, GlassBorderMedium),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { onResetDefaults() }
                                    .testTag("reset_schedules_defaults_btn")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Refresh,
                                        contentDescription = "Sync DB Rules",
                                        tint = PurpleLight,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "Reset",
                                        color = PurpleLight,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                    }
                }

                val activeCount = uiState.activeSchedules.size
                item {
                    FrostedGlassCard(
                        modifier = Modifier.fillMaxWidth(),
                        backgroundColor = if (activeCount > 0) PurplePrimary.copy(alpha = 0.2f) else GlassSurfaceMedium,
                        borderColor = if (activeCount > 0) PurpleLight else GlassBorderMedium
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                LiquidGlassToggle(
                                    selected = activeCount > 0,
                                    onClick = null,
                                    accentColor = PurplePrimary,
                                    shape = CircleShape,
                                    modifier = Modifier.size(42.dp)
                                ) {
                                    Icon(
                                        imageVector = if (activeCount > 0) Icons.Default.Lock else Icons.Default.Schedule,
                                        contentDescription = null,
                                        tint = if (activeCount > 0) Color.White else TextSecondary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(14.dp))
                                Column {
                                    Text(
                                        text = if (activeCount > 0) "$activeCount Schedule Rule Currently Active" else "No Schedule Active Right Now",
                                        color = TextPrimary,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = if (activeCount > 0) "Automatically enforcing app block rules" else "Schedules will trigger based on time",
                                        color = TextSecondary,
                                        fontSize = 12.sp,
                                        lineHeight = 16.sp
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = PurpleLight.copy(alpha = 0.12f),
                                border = androidx.compose.foundation.BorderStroke(1.dp, PurpleLight.copy(alpha = 0.3f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Info,
                                        contentDescription = null,
                                        tint = PurpleLight,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "Note: Essential apps (Whitelisted) & Distracting apps (Blocked) can be customized anytime in the Blackout screen.",
                                        color = TextPrimary,
                                        fontSize = 11.5.sp,
                                        lineHeight = 16.sp,
                                        modifier = Modifier.clickable(onClick = onNavigateToBlackout)
                                    )
                                }
                            }
                        }
                    }
                }

                items(uiState.scheduleRules) { rule ->
                    val isRuleActiveNow = rule.isCurrentlyActive()

                    FrostedGlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("schedule_card_${rule.id}"),
                        borderColor = if (isRuleActiveNow) EmeraldAccent else GlassBorderMedium,
                        backgroundColor = if (isRuleActiveNow) EmeraldAccent.copy(alpha = 0.25f) else GlassSurfaceHigh
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        modifier = Modifier
                                            .size(38.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(
                                                when (rule.type) {
                                                    "STUDY" -> PurplePrimary.copy(alpha = 0.2f)
                                                    "SLEEP" -> PurpleSoft.copy(alpha = 0.2f)
                                                    else -> AmberAccent.copy(alpha = 0.2f)
                                                }
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = when (rule.type) {
                                                "STUDY" -> Icons.Default.School
                                                "SLEEP" -> Icons.Default.Brightness2
                                                else -> Icons.Default.Work
                                            },
                                            contentDescription = null,
                                            tint = when (rule.type) {
                                                "STUDY" -> PurpleLight
                                                "SLEEP" -> PurpleSoft
                                                else -> AmberAccent
                                            },
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(12.dp))

                                    Column {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(
                                                text = rule.title,
                                                color = TextPrimary,
                                                fontSize = 16.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            if (isRuleActiveNow) {
                                                FrostedBadge(text = "ACTIVE", color = PurpleLight)
                                            }
                                        }
                                        Text(
                                            text = rule.formattedTimeRange(),
                                            color = PurpleLight,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }

                                LiquidGlassSwitch(
                                    checked = rule.isEnabled,
                                    onCheckedChange = { checked ->
                                        onToggleRule(rule.id, checked)
                                    },
                                    activeColor = if (rule.type == "SLEEP") PurplePrimary else AmberAccent,
                                    testTag = "toggle_rule_${rule.id}"
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    val days = listOf("MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN")
                                    days.forEach { d ->
                                        val isDayActive = rule.activeDays.contains("ALL") || rule.activeDays.contains(d)
                                        LiquidGlassToggle(
                                            selected = isDayActive,
                                            onClick = null,
                                            accentColor = PurplePrimary,
                                            shape = CircleShape,
                                            modifier = Modifier.size(26.dp)
                                        ) {
                                            Text(
                                                text = d.take(1),
                                                color = if (isDayActive) TextPrimary else TextSecondary.copy(alpha = 0.55f),
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }
                                }
                                if (rule.blockedTarget == "DISTRACTING") {
                                    FrostedBadge(text = "Blocks Distracting", color = AmberAccent)
                                } else {
                                    FrostedBadge(text = "Blocks Non-Essential", color = RoseAccent)
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Start,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconButton(
                                    onClick = { editingRule = rule }
                                ) {
                                    Icon(Icons.Default.Edit, contentDescription = "Edit", tint = TextSecondary, modifier = Modifier.size(18.dp))
                                }
                                IconButton(
                                    onClick = { onDeleteRule(rule) }
                                ) {
                                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = RoseAccent.copy(alpha = 0.8f), modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }
                }
            }

            LiquidGlassToggle(
                selected = true,
                onClick = { showAddDialog = true },
                accentColor = PurplePrimary,
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 24.dp, bottom = 80.dp)
                    .size(56.dp)
                    .testTag("add_schedule_fab")
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add Schedule",
                    tint = Color.White,
                    modifier = Modifier.size(26.dp)
                )
            }
        }

        if (showAddDialog || editingRule != null) {
            val isEdit = editingRule != null
            val allWeekDays = listOf("MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN")
            val dayLetters = listOf("M", "T", "W", "T", "F", "S", "S")

            var title by remember { mutableStateOf(editingRule?.title ?: "New Focus Block") }
            var type by remember { mutableStateOf(editingRule?.type ?: "STUDY") }
            var startH by remember { mutableIntStateOf(editingRule?.startHour ?: 9) }
            var startM by remember { mutableIntStateOf(editingRule?.startMinute ?: 0) }
            var endH by remember { mutableIntStateOf(editingRule?.endHour ?: 17) }
            var endM by remember { mutableIntStateOf(editingRule?.endMinute ?: 0) }
            var blockedTarget by remember { mutableStateOf(editingRule?.blockedTarget ?: "DISTRACTING") }
            var selectedDays by remember(editingRule) {
                val initialDays = editingRule?.activeDays ?: "MON,TUE,WED,THU,FRI,SAT,SUN"
                val set = if (initialDays.contains("ALL")) {
                    allWeekDays.toSet()
                } else {
                    allWeekDays.filter { initialDays.contains(it) }.toSet()
                }
                mutableStateOf(if (set.isEmpty()) allWeekDays.toSet() else set)
            }

            var showStartTimePicker by remember { mutableStateOf(false) }
            var showEndTimePicker by remember { mutableStateOf(false) }

            LiquidGlassAlertDialog(
                onDismissRequest = {
                    showAddDialog = false
                    editingRule = null
                },
                accentColor = PurpleLight,
                title = {
                    Text(
                        text = if (isEdit) "Edit Focus Schedule" else "Create Focus Schedule",
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                },
                text = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .verticalScroll(rememberScrollState())
                    ) {
                        OutlinedTextField(
                            value = title,
                            onValueChange = { title = it },
                            label = { Text("Schedule Name", color = TextSecondary) },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = GlassSurfaceMedium,
                                unfocusedContainerColor = GlassSurfaceLow,
                                focusedBorderColor = PurpleLight,
                                unfocusedBorderColor = GlassBorderMedium,
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            listOf("STUDY", "SLEEP", "WORK").forEach { t ->
                                val isSelected = type == t
                                LiquidGlassToggle(
                                    selected = isSelected,
                                    onClick = { type = t },
                                    accentColor = PurplePrimary,
                                    shape = RoundedCornerShape(12.dp),
                                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = t,
                                        color = if (isSelected) Color.White else TextSecondary,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Active Days:",
                                color = TextSecondary,
                                fontSize = 12.sp,
                                lineHeight = 16.sp,
                                fontWeight = FontWeight.Medium
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                allWeekDays.forEachIndexed { index, day ->
                                    val isSelected = day in selectedDays
                                    Box(
                                        modifier = Modifier.weight(1f),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        LiquidGlassToggle(
                                            selected = isSelected,
                                            onClick = {
                                                selectedDays = if (isSelected) {
                                                    if (selectedDays.size > 1) selectedDays - day else selectedDays
                                                } else {
                                                    selectedDays + day
                                                }
                                            },
                                            accentColor = PurplePrimary,
                                            shape = CircleShape,
                                            modifier = Modifier
                                                .size(36.dp)
                                                .testTag("schedule_day_selector_$day")
                                        ) {
                                            Text(
                                                text = dayLetters[index],
                                                color = if (isSelected) Color.White else TextSecondary,
                                                fontSize = 12.sp,
                                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Time Range (Tap to select with clock):",
                                color = TextSecondary,
                                fontSize = 12.sp,
                                lineHeight = 16.sp,
                                fontWeight = FontWeight.Medium
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                LiquidGlassToggle(
                                    selected = true,
                                    onClick = { showStartTimePicker = true },
                                    accentColor = PurplePrimary,
                                    shape = RoundedCornerShape(14.dp),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 9.dp),
                                    contentAlignment = Alignment.CenterStart,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("schedule_start_time_card")
                                ) {
                                    Column(modifier = Modifier.fillMaxWidth()) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(
                                                text = "START",
                                                color = PurpleSoft,
                                                fontSize = 10.5.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Icon(
                                                imageVector = Icons.Default.AccessTime,
                                                contentDescription = "Change Start Time",
                                                tint = PurpleSoft,
                                                modifier = Modifier.size(14.dp)
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = formatScheduleTime(startH, startM),
                                            color = TextPrimary,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = String.format("%02d:%02d 24h", startH, startM),
                                            color = TextSecondary,
                                            fontSize = 10.5.sp
                                        )
                                    }
                                }

                                Text("→", color = TextSecondary, fontSize = 16.sp, fontWeight = FontWeight.Bold)

                                LiquidGlassToggle(
                                    selected = true,
                                    onClick = { showEndTimePicker = true },
                                    accentColor = PurpleLight,
                                    shape = RoundedCornerShape(14.dp),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 9.dp),
                                    contentAlignment = Alignment.CenterStart,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("schedule_end_time_card")
                                ) {
                                    Column(modifier = Modifier.fillMaxWidth()) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Text(
                                                text = "END",
                                                color = PurpleSoft,
                                                fontSize = 10.5.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Icon(
                                                imageVector = Icons.Default.AccessTime,
                                                contentDescription = "Change End Time",
                                                tint = PurpleSoft,
                                                modifier = Modifier.size(14.dp)
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = formatScheduleTime(endH, endM),
                                            color = TextPrimary,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = String.format("%02d:%02d 24h", endH, endM),
                                            color = TextSecondary,
                                            fontSize = 10.5.sp
                                        )
                                    }
                                }
                            }
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Apps to Lock:",
                                color = TextSecondary,
                                fontSize = 12.sp,
                                lineHeight = 16.sp,
                                fontWeight = FontWeight.Medium
                            )

                            Column(
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                val isDistractingSelected = blockedTarget == "DISTRACTING"
                                LiquidGlassToggle(
                                    selected = isDistractingSelected,
                                    onClick = { blockedTarget = "DISTRACTING" },
                                    accentColor = PurplePrimary,
                                    shape = RoundedCornerShape(14.dp),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                                    contentAlignment = Alignment.CenterStart,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("target_distracting_row")
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        LiquidGlassRadioIndicator(
                                            selected = isDistractingSelected,
                                            accentColor = PurpleLight
                                        )
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column {
                                            Text(
                                                text = "Distracting apps only",
                                                color = if (isDistractingSelected) Color.White else TextPrimary,
                                                fontSize = 13.sp,
                                                fontWeight = if (isDistractingSelected) FontWeight.SemiBold else FontWeight.Normal
                                            )
                                            Text(
                                                text = "Locks apps marked as Distracting",
                                                color = TextSecondary,
                                                fontSize = 10.5.sp,
                                                lineHeight = 16.sp
                                            )
                                        }
                                    }
                                }

                                val isNonEssentialSelected = blockedTarget == "ALL_NON_ESSENTIAL"
                                LiquidGlassToggle(
                                    selected = isNonEssentialSelected,
                                    onClick = { blockedTarget = "ALL_NON_ESSENTIAL" },
                                    accentColor = PurplePrimary,
                                    shape = RoundedCornerShape(14.dp),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                                    contentAlignment = Alignment.CenterStart,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("target_non_essential_row")
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        LiquidGlassRadioIndicator(
                                            selected = isNonEssentialSelected,
                                            accentColor = PurpleLight
                                        )
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column {
                                            Text(
                                                text = "All non-essential apps",
                                                color = if (isNonEssentialSelected) Color.White else TextPrimary,
                                                fontSize = 13.sp,
                                                fontWeight = if (isNonEssentialSelected) FontWeight.SemiBold else FontWeight.Normal
                                            )
                                            Text(
                                                text = "Locks all apps except Essential whitelist",
                                                color = TextSecondary,
                                                fontSize = 10.5.sp,
                                                lineHeight = 16.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    LiquidGlassDialogButton(
                        onClick = {
                            val daysString = allWeekDays.filter { it in selectedDays }.joinToString(",")
                            val newRule = ScheduleRuleEntity(
                                id = editingRule?.id ?: 0,
                                title = title,
                                type = type,
                                startHour = startH,
                                startMinute = startM,
                                endHour = endH,
                                endMinute = endM,
                                activeDays = if (daysString.isEmpty()) "MON,TUE,WED,THU,FRI,SAT,SUN" else daysString,
                                isEnabled = editingRule?.isEnabled ?: true,
                                blockedTarget = blockedTarget
                            )
                            onSaveRule(newRule)
                            showAddDialog = false
                            editingRule = null
                        },
                        accentColor = PurpleLight
                    ) {
                        Text("Save Rule", color = PurpleLight, fontWeight = FontWeight.Bold)
                    }
                },
                dismissButton = {
                    LiquidGlassDialogButton(
                        onClick = {
                            showAddDialog = false
                            editingRule = null
                        },
                        accentColor = TextSecondary
                    ) {
                        Text("Cancel", color = TextSecondary)
                    }
                }
            )

            if (showStartTimePicker) {
                RoundClockTimePickerDialog(
                    title = "Select Start Time",
                    initialHour = startH,
                    initialMinute = startM,
                    onConfirm = { h, m ->
                        startH = h
                        startM = m
                        showStartTimePicker = false
                    },
                    onDismiss = { showStartTimePicker = false }
                )
            }

            if (showEndTimePicker) {
                RoundClockTimePickerDialog(
                    title = "Select End Time",
                    initialHour = endH,
                    initialMinute = endM,
                    onConfirm = { h, m ->
                        endH = h
                        endM = m
                        showEndTimePicker = false
                    },
                    onDismiss = { showEndTimePicker = false }
                )
            }
        }
    }
}

private fun formatScheduleTime(hour: Int, minute: Int): String {
    val period = if (hour < 12) "AM" else "PM"
    val displayHour = when (hour % 12) {
        0 -> 12
        else -> hour % 12
    }
    return String.format("%d:%02d %s", displayHour, minute, period)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RoundClockTimePickerDialog(
    title: String,
    initialHour: Int,
    initialMinute: Int,
    onConfirm: (Int, Int) -> Unit,
    onDismiss: () -> Unit
) {
    val timePickerState = rememberTimePickerState(
        initialHour = initialHour,
        initialMinute = initialMinute,
        is24Hour = false
    )

    LiquidGlassAlertDialog(
        onDismissRequest = onDismiss,
        accentColor = PurpleLight,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.AccessTime,
                    contentDescription = null,
                    tint = PurpleLight,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
            }
        },
        text = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                TimePicker(
                    state = timePickerState,
                    colors = TimePickerDefaults.colors(
                        clockDialColor = GlassSurfaceMedium,
                        clockDialSelectedContentColor = Color.White,
                        clockDialUnselectedContentColor = TextPrimary,
                        selectorColor = PurplePrimary,
                        containerColor = Color.Transparent,
                        periodSelectorBorderColor = PurpleLight.copy(alpha = 0.50f),
                        periodSelectorSelectedContainerColor = PurplePrimary.copy(alpha = 0.55f),
                        periodSelectorUnselectedContainerColor = GlassSurfaceLow,
                        periodSelectorSelectedContentColor = Color.White,
                        periodSelectorUnselectedContentColor = TextSecondary,
                        timeSelectorSelectedContainerColor = PurplePrimary.copy(alpha = 0.42f),
                        timeSelectorUnselectedContainerColor = GlassSurfaceLow,
                        timeSelectorSelectedContentColor = Color.White,
                        timeSelectorUnselectedContentColor = TextPrimary
                    )
                )
            }
        },
        confirmButton = {
            LiquidGlassDialogButton(
                onClick = {
                    onConfirm(timePickerState.hour, timePickerState.minute)
                },
                accentColor = PurpleLight,
                modifier = Modifier.testTag("confirm_time_picker_btn")
            ) {
                Text("Set Time", color = PurpleLight, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            LiquidGlassDialogButton(
                onClick = onDismiss,
                accentColor = TextSecondary,
                modifier = Modifier.testTag("cancel_time_picker_btn")
            ) {
                Text("Cancel", color = TextSecondary)
            }
        }
    )
}