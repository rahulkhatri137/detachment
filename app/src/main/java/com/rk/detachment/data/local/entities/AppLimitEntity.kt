package com.rk.detachment.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "app_limits")
data class AppLimitEntity(
    @PrimaryKey val packageName: String,
    val appName: String,
    val iconName: String,
    val category: String,
    val dailyLimitMinutes: Int = 30,
    val usedTodayMinutes: Int = 0,
    val isDistracting: Boolean = false,
    val isEssential: Boolean = false,
    val isShieldActive: Boolean = false,
    val isLockedManually: Boolean = false,
    val unlockExpiresAtMillis: Long = 0L,
    val todayOpens: Int = 0,
    val isHardMode: Boolean = false
) {
    val isSystemCategory: Boolean
        get() = category.equals("System", ignoreCase = true)

    val isLimitExceeded: Boolean
        get() = !isEssential && dailyLimitMinutes > 0 && usedTodayMinutes >= dailyLimitMinutes

    fun isTemporaryUnlocked(currentTime: Long = System.currentTimeMillis()): Boolean {
        if (isHardMode) return false
        return unlockExpiresAtMillis > currentTime
    }

    fun isCurrentlyLocked(currentTime: Long = System.currentTimeMillis()): Boolean {
        if (isEssential) return false
        if (isTemporaryUnlocked(currentTime)) return false
        return isLockedManually || isLimitExceeded
    }

    fun remainingUnlockSeconds(currentTime: Long = System.currentTimeMillis()): Long {
        if (isHardMode || unlockExpiresAtMillis <= currentTime) return 0L
        return (unlockExpiresAtMillis - currentTime) / 1000L
    }

    fun isEffectiveShieldActive(isDelayForDistractingApps: Boolean = true): Boolean {
        if (isEssential) return false
        return isShieldActive || (isDelayForDistractingApps && isDistracting)
    }
}

