package com.rk.detachment.ui.components

import android.content.res.Configuration
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.rk.detachment.ui.theme.AmberAccent
import com.rk.detachment.ui.theme.CyanAccent
import com.rk.detachment.ui.theme.EmeraldAccent
import com.rk.detachment.ui.theme.GlassPillBackground
import com.rk.detachment.ui.theme.GlassPillBadgeBg
import com.rk.detachment.ui.theme.RoseAccent
import com.rk.detachment.util.HeadsUpPillData

@Composable
fun HeadsUpNotchPillOverlay(
    pillData: HeadsUpPillData?,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    val topPadding = if (isLandscape) 8.dp else 24.dp

    Box(
        modifier = modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(top = topPadding)
            .zIndex(9999f),
        contentAlignment = Alignment.TopCenter
    ) {
        AnimatedVisibility(
            visible = pillData != null,
            enter = slideInVertically(
                initialOffsetY = { -it },
                animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium)
            ) + fadeIn() + scaleIn(initialScale = 0.85f),
            exit = slideOutVertically(
                targetOffsetY = { -it * 2 },
                animationSpec = tween(durationMillis = 240, easing = FastOutLinearInEasing)
            ) + fadeOut(animationSpec = tween(180)) + scaleOut(targetScale = 0.85f, animationSpec = tween(240))
        ) {
            if (pillData != null) {
                HeadsUpNotchPillContent(
                    data = pillData,
                    onDismiss = onDismiss
                )
            }
        }
    }
}

@Composable
fun HeadsUpNotchPillContent(
    data: HeadsUpPillData,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }

    val formattedTime = if (data.minutesUsed >= 60) {
        val hrs = data.minutesUsed / 60
        val mins = data.minutesUsed % 60
        if (mins == 0) "${hrs}h" else "${hrs}h ${mins}m"
    } else {
        "${data.minutesUsed} min"
    }

    val severityColor = when {
        data.minutesUsed >= 60 -> RoseAccent
        data.minutesUsed >= 30 -> AmberAccent
        else -> EmeraldAccent
    }

    val pillBorderBrush = Brush.linearGradient(
        colors = listOf(
            Color.White.copy(alpha = 0.88f),
            severityColor.copy(alpha = 0.92f),
            CyanAccent.copy(alpha = 0.35f),
            severityColor.copy(alpha = 0.86f)
        ),
        start = Offset.Zero,
        end = Offset.Infinite
    )

    val pillBodyBrush = Brush.verticalGradient(
        listOf(
            Color.White.copy(alpha = 0.16f),
            GlassPillBackground,
            severityColor.copy(alpha = 0.10f)
        )
    )

    val pillRadius = 20.dp
    val pillShape = RoundedCornerShape(pillRadius)
    val innerBevelShape = RoundedCornerShape(pillRadius - 1.dp)

    Box(
        modifier = modifier
            .shadow(
                elevation = 16.dp,
                shape = pillShape,
                spotColor = severityColor.copy(alpha = 0.65f),
                ambientColor = severityColor.copy(alpha = 0.32f)
            )
            .clip(pillShape)
            .background(pillBodyBrush)
            .border(BorderStroke(1.6.dp, pillBorderBrush), pillShape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onDismiss
            )
            .testTag("heads_up_notch_pill")
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(1.dp)
                .border(
                    BorderStroke(
                        0.75.dp,
                        Brush.verticalGradient(
                            listOf(
                                Color.White.copy(alpha = 0.32f),
                                Color.Transparent,
                                severityColor.copy(alpha = 0.28f)
                            )
                        )
                    ),
                    shape = innerBevelShape
                )
        )

        Row(
            modifier = Modifier
                .padding(horizontal = 4.dp, vertical = 3.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppIconView(
                packageName = data.packageName,
                appName = data.appName,
                size = 32.dp,
                isShieldActive = true
            )

            Spacer(modifier = Modifier.width(6.dp))

            Surface(
                shape = RoundedCornerShape(13.dp),
                color = GlassPillBadgeBg,
                border = BorderStroke(
                    0.9.dp,
                    Brush.linearGradient(
                        listOf(
                            Color.White.copy(alpha = 0.55f),
                            severityColor.copy(alpha = 0.65f)
                        )
                    )
                )
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.5.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = formattedTime,
                        color = severityColor,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.3.sp
                    )
                }
            }
        }
    }
}
