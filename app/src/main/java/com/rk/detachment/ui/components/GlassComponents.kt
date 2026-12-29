package com.rk.detachment.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.gestures.waitForUpOrCancellation
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.input.pointer.pointerInput
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlinx.coroutines.launch
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.DialogProperties
import com.rk.detachment.R
import com.rk.detachment.ui.theme.CyanAccent
import com.rk.detachment.ui.theme.FrostedBackground
import com.rk.detachment.ui.theme.GlassBorderHigh
import com.rk.detachment.ui.theme.GlassBorderLow
import com.rk.detachment.ui.theme.GlassBorderMedium
import com.rk.detachment.ui.theme.GlassSurfaceHigh
import com.rk.detachment.ui.theme.GlassSurfaceLow
import com.rk.detachment.ui.theme.GlassSurfaceMedium
import com.rk.detachment.ui.theme.LiquidGlassBodyGradient
import com.rk.detachment.ui.theme.LiquidGlassBorderGradient
import com.rk.detachment.ui.theme.LiquidGlassDialogBg
import com.rk.detachment.ui.theme.PurpleLight
import com.rk.detachment.ui.theme.PurplePrimary
import com.rk.detachment.ui.theme.PurpleSoft
import com.rk.detachment.ui.theme.RoseAccent
import com.rk.detachment.ui.theme.TextMuted
import com.rk.detachment.ui.theme.TextPrimary
import com.rk.detachment.ui.theme.TextSecondary
import com.rk.detachment.ui.theme.TextTertiary

@Composable
fun RadialGlassBackground(
    modifier: Modifier = Modifier,
    showWatermark: Boolean = true,
    watermarkAlpha: Float = 0.10f,
    content: @Composable BoxScope.() -> Unit
) {
    val topOrbColors = remember {
        listOf(
            PurplePrimary.copy(alpha = 0.28f),
            PurplePrimary.copy(alpha = 0.12f),
            Color.Transparent
        )
    }
    val bottomOrbColors = remember {
        listOf(
            RoseAccent.copy(alpha = 0.20f),
            RoseAccent.copy(alpha = 0.08f),
            Color.Transparent
        )
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .clipToBounds()
            .background(FrostedBackground)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val canvasWidth = size.width
            val canvasHeight = size.height

            drawCircle(
                brush = Brush.radialGradient(
                    colors = topOrbColors,
                    center = Offset(canvasWidth * 0.15f, canvasHeight * 0.08f),
                    radius = canvasWidth * 0.8f
                ),
                center = Offset(canvasWidth * 0.15f, canvasHeight * 0.08f),
                radius = canvasWidth * 0.8f
            )

            drawCircle(
                brush = Brush.radialGradient(
                    colors = bottomOrbColors,
                    center = Offset(canvasWidth * 0.85f, canvasHeight * 0.88f),
                    radius = canvasWidth * 0.75f
                ),
                center = Offset(canvasWidth * 0.85f, canvasHeight * 0.88f),
                radius = canvasWidth * 0.75f
            )
        }

        if (showWatermark) {
            Image(
                painter = painterResource(id = R.drawable.app_icon_asset),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.Center)
                    .alpha(watermarkAlpha),
                contentScale = ContentScale.FillWidth
            )
        }

        content()
    }
}

@Composable
fun FrostedGlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    borderColor: Color = GlassBorderHigh,
    backgroundColor: Color = GlassSurfaceHigh,
    backgroundBrush: Brush? = null,
    borderBrush: Brush? = null,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val cardShape = remember(cornerRadius) { RoundedCornerShape(cornerRadius) }
    val innerBevelShape = remember(cornerRadius) { RoundedCornerShape((cornerRadius - 1.dp).coerceAtLeast(0.dp)) }
    val resolvedBorderBrush = remember(borderColor, borderBrush) {
        borderBrush ?: if (borderColor == GlassBorderHigh || borderColor == GlassBorderMedium) {
            Brush.linearGradient(
                colors = LiquidGlassBorderGradient,
                start = Offset.Zero,
                end = Offset.Infinite
            )
        } else {
            Brush.linearGradient(
                colors = listOf(
                    Color.White.copy(alpha = 0.72f),
                    borderColor.copy(alpha = 0.65f),
                    CyanAccent.copy(alpha = 0.20f),
                    borderColor.copy(alpha = 0.48f)
                ),
                start = Offset.Zero,
                end = Offset.Infinite
            )
        }
    }

    val liquidBackgroundBrush = remember(backgroundColor, backgroundBrush) {
        backgroundBrush ?: if (backgroundColor == GlassSurfaceHigh || backgroundColor == GlassSurfaceMedium || backgroundColor == GlassSurfaceLow) {
            Brush.verticalGradient(LiquidGlassBodyGradient)
        } else {
            Brush.verticalGradient(
                listOf(
                    Color.White.copy(alpha = 0.10f),
                    backgroundColor.copy(alpha = 0.22f),
                    backgroundColor.copy(alpha = 0.08f),
                    backgroundColor.copy(alpha = 0.16f)
                )
            )
        }
    }

    val baseModifier = if (onClick != null) {
        modifier
            .shadow(elevation = 12.dp, shape = cardShape, spotColor = Color.Black.copy(alpha = 0.42f), ambientColor = Color.Black.copy(alpha = 0.25f))
            .clip(cardShape)
            .clickable(onClick = onClick)
    } else {
        modifier
            .shadow(elevation = 12.dp, shape = cardShape, spotColor = Color.Black.copy(alpha = 0.42f), ambientColor = Color.Black.copy(alpha = 0.25f))
            .clip(cardShape)
    }

    Box(
        modifier = baseModifier
            .background(liquidBackgroundBrush)
            .border(BorderStroke(1.1.dp, resolvedBorderBrush), shape = cardShape)
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.13f),
                            Color.White.copy(alpha = 0.02f),
                            Color.Transparent
                        ),
                        endY = 140f
                    )
                )
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .padding(1.dp)
                .border(
                    BorderStroke(
                        0.75.dp,
                        Brush.verticalGradient(
                            listOf(
                                Color.White.copy(alpha = 0.22f),
                                Color.Transparent,
                                Color.White.copy(alpha = 0.08f)
                            )
                        )
                    ),
                    shape = innerBevelShape
                )
        )
        content()
    }
}

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 24.dp,
    borderColor: Color = GlassBorderMedium,
    backgroundColor: Color = GlassSurfaceMedium,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    FrostedGlassCard(
        modifier = modifier,
        cornerRadius = cornerRadius,
        borderColor = borderColor,
        backgroundColor = backgroundColor,
        onClick = onClick,
        content = content
    )
}

@Composable
fun FrostedGlassButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    enabled: Boolean = true,
    isPrimary: Boolean = true,
    accentColor: Color = PurplePrimary,
    testTag: String = "glass_button"
) {
    val buttonShape = RoundedCornerShape(16.dp)
    val innerBevelShape = RoundedCornerShape(15.dp)
    val borderBrush = if (isPrimary) {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.84f),
                accentColor.copy(alpha = 0.78f),
                CyanAccent.copy(alpha = 0.32f),
                accentColor.copy(alpha = 0.48f)
            ),
            start = Offset.Zero,
            end = Offset.Infinite
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.50f),
                PurpleSoft.copy(alpha = 0.25f),
                Color.White.copy(alpha = 0.16f)
            ),
            start = Offset.Zero,
            end = Offset.Infinite
        )
    }
    val bodyBrush = if (!enabled) {
        Brush.verticalGradient(listOf(Color(0x22334155), Color(0x181E293B)))
    } else if (isPrimary) {
        Brush.verticalGradient(
            listOf(
                Color.White.copy(alpha = 0.26f),
                accentColor.copy(alpha = 0.54f),
                CyanAccent.copy(alpha = 0.18f),
                accentColor.copy(alpha = 0.40f)
            )
        )
    } else {
        Brush.verticalGradient(
            listOf(
                Color.White.copy(alpha = 0.12f),
                GlassSurfaceLow,
                Color.White.copy(alpha = 0.05f)
            )
        )
    }
    val textColor = if (isPrimary) Color.White else TextPrimary

    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .testTag(testTag)
            .height(54.dp)
            .shadow(
                elevation = if (isPrimary && enabled) 14.dp else 0.dp,
                shape = buttonShape,
                spotColor = accentColor.copy(alpha = 0.50f),
                ambientColor = accentColor.copy(alpha = 0.32f)
            ),
        shape = buttonShape,
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent
        ),
        border = BorderStroke(
            1.15.dp,
            if (enabled) borderBrush else Brush.linearGradient(listOf(Color(0x1AFFFFFF), Color(0x0DFFFFFF)))
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(bodyBrush),
            contentAlignment = Alignment.Center
        ) {
            if (enabled) {
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .padding(1.dp)
                        .border(
                            BorderStroke(
                                0.75.dp,
                                Brush.verticalGradient(
                                    listOf(
                                        Color.White.copy(alpha = if (isPrimary) 0.34f else 0.20f),
                                        Color.Transparent,
                                        Color.White.copy(alpha = 0.10f)
                                    )
                                )
                            ),
                            shape = innerBevelShape
                        )
                )
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                if (icon != null) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = if (enabled) textColor else TextMuted,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                }
                Text(
                    text = text,
                    color = if (enabled) textColor else TextMuted,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    letterSpacing = 0.3.sp
                )
            }
        }
    }
}

@Composable
fun GlassButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    enabled: Boolean = true,
    isPrimary: Boolean = true,
    testTag: String = "glass_button"
) {
    FrostedGlassButton(
        text = text,
        onClick = onClick,
        modifier = modifier,
        icon = icon,
        enabled = enabled,
        isPrimary = isPrimary,
        testTag = testTag
    )
}

@Composable
fun GlowingProgressRing(
    progress: Float,
    modifier: Modifier = Modifier,
    strokeWidth: Dp = 10.dp,
    primaryColor: Color = PurplePrimary,
    secondaryColor: Color = PurpleLight,
    trackColor: Color = Color.White.copy(alpha = 0.08f),
    centerContent: @Composable () -> Unit
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val diameter = size.minDimension
            val arcSize = size.copy(
                width = diameter - strokeWidth.toPx(),
                height = diameter - strokeWidth.toPx()
            )
            val topLeft = Offset(
                (size.width - arcSize.width) / 2f,
                (size.height - arcSize.height) / 2f
            )

            drawArc(
                color = trackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
            )

            val sweep = (progress.coerceIn(0f, 1f)) * 360f
            if (sweep > 0f) {
                drawArc(
                    brush = Brush.sweepGradient(
                        listOf(primaryColor, secondaryColor, primaryColor),
                        center = center
                    ),
                    startAngle = -90f,
                    sweepAngle = sweep,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
                )
            }
        }

        centerContent()
    }
}

@Composable
fun CategoryBadge(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = PurpleLight
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(4.dp),
        color = color.copy(alpha = 0.14f),
        border = BorderStroke(0.5.dp, color.copy(alpha = 0.35f))
    ) {
        Text(
            text = text.uppercase(),
            color = color,
            fontSize = 8.5.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.4.sp,
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
        )
    }
}

@Composable
fun FrostedBadge(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = PurpleSoft,
    backgroundColor: Color = PurplePrimary.copy(alpha = 0.20f),
    borderColor: Color = PurplePrimary.copy(alpha = 0.35f)
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(6.dp),
        color = backgroundColor,
        border = BorderStroke(0.8.dp, borderColor)
    ) {
        Text(
            text = text,
            color = color,
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.5.dp)
        )
    }
}

@Composable
fun VibrantBadge(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = PurpleLight
) {
    FrostedBadge(
        text = text,
        modifier = modifier,
        color = color,
        backgroundColor = color.copy(alpha = 0.18f),
        borderColor = color.copy(alpha = 0.35f)
    )
}

@Composable
fun FrostedHeader(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    actionIcon: ImageVector? = null,
    onActionClick: (() -> Unit)? = null
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 12.dp, bottom = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = title,
                color = TextPrimary,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = (-0.5).sp
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle.uppercase(),
                color = TextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 1.6.sp
            )
        }

        if (actionIcon != null && onActionClick != null) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color.White.copy(alpha = 0.18f),
                                Color.White.copy(alpha = 0.06f)
                            )
                        )
                    )
                    .border(
                        BorderStroke(
                            1.dp,
                            Brush.linearGradient(
                                colors = listOf(
                                    Color.White.copy(alpha = 0.65f),
                                    PurpleLight.copy(alpha = 0.38f),
                                    CyanAccent.copy(alpha = 0.22f),
                                    Color.White.copy(alpha = 0.20f)
                                ),
                                start = Offset.Zero,
                                end = Offset.Infinite
                            )
                        ),
                        CircleShape
                    )
                    .clickable(onClick = onActionClick),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = actionIcon,
                    contentDescription = null,
                    tint = PurpleLight,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

@Composable
fun LiquidGlassToggle(
    selected: Boolean,
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    accentColor: Color = PurplePrimary,
    shape: Shape = CircleShape,
    contentPadding: PaddingValues = PaddingValues(0.dp),
    contentAlignment: Alignment = Alignment.Center,
    enabled: Boolean = true,
    enforceMinTouchTarget: Boolean = true,
    content: @Composable BoxScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val animatedScale by animateFloatAsState(
        targetValue = if (isPressed && enabled && onClick != null) 0.96f else 1.0f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "liquid_toggle_scale"
    )
    val activeAlpha by animateFloatAsState(
        targetValue = if (selected) 1f else 0f,
        animationSpec = tween(durationMillis = 200),
        label = "liquid_toggle_alpha"
    )

    val clearBodyBrush = Brush.verticalGradient(
        listOf(
            Color.White.copy(alpha = 0.09f),
            GlassSurfaceLow,
            Color.White.copy(alpha = 0.03f)
        )
    )
    val tintedBodyBrush = Brush.verticalGradient(
        listOf(
            Color.White.copy(alpha = 0.24f * activeAlpha),
            accentColor.copy(alpha = 0.46f * activeAlpha),
            CyanAccent.copy(alpha = 0.16f * activeAlpha),
            accentColor.copy(alpha = 0.30f * activeAlpha)
        )
    )

    val borderBrush = if (selected) {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.85f),
                accentColor.copy(alpha = 0.80f),
                CyanAccent.copy(alpha = 0.34f),
                accentColor.copy(alpha = 0.50f)
            ),
            start = Offset.Zero,
            end = Offset.Infinite
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.34f),
                GlassBorderLow,
                Color.White.copy(alpha = 0.14f)
            ),
            start = Offset.Zero,
            end = Offset.Infinite
        )
    }

    val interactiveModifier = if (onClick != null) {
        val minMod = if (enforceMinTouchTarget) Modifier.minimumInteractiveComponentSize() else Modifier
        minMod
            .then(modifier)
            .scale(animatedScale)
            .then(
                if (selected) {
                    Modifier.shadow(
                        elevation = 8.dp,
                        shape = shape,
                        spotColor = accentColor.copy(alpha = 0.45f),
                        ambientColor = Color.Black.copy(alpha = 0.30f)
                    )
                } else {
                    Modifier
                }
            )
            .clip(shape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                onClick = onClick
            )
    } else {
        modifier
            .then(
                if (selected) {
                    Modifier.shadow(
                        elevation = 4.dp,
                        shape = shape,
                        spotColor = accentColor.copy(alpha = 0.38f),
                        ambientColor = Color.Black.copy(alpha = 0.20f)
                    )
                } else {
                    Modifier
                }
            )
            .clip(shape)
    }

    Box(
        modifier = interactiveModifier
            .alpha(if (enabled) 1f else 0.45f)
            .background(clearBodyBrush, shape)
            .background(tintedBodyBrush, shape)
            .border(BorderStroke(if (selected) 1.15.dp else 0.9.dp, borderBrush), shape),
        contentAlignment = contentAlignment
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = if (selected) 0.22f else 0.08f),
                            Color.Transparent
                        ),
                        endY = 60f
                    )
                )
        )
        Box(
            modifier = Modifier.padding(contentPadding),
            contentAlignment = contentAlignment,
            content = content
        )
    }
}

@Composable
fun LiquidGlassRadioIndicator(
    selected: Boolean,
    modifier: Modifier = Modifier,
    accentColor: Color = PurplePrimary
) {
    val ringColor by animateColorAsState(
        targetValue = if (selected) accentColor else Color.White.copy(alpha = 0.35f),
        animationSpec = tween(durationMillis = 180),
        label = "radio_ring_color"
    )
    Box(
        modifier = modifier
            .size(20.dp)
            .clip(CircleShape)
            .background(
                if (selected) {
                    Brush.verticalGradient(
                        listOf(
                            Color.White.copy(alpha = 0.26f),
                            accentColor.copy(alpha = 0.55f),
                            CyanAccent.copy(alpha = 0.22f)
                        )
                    )
                } else {
                    Brush.verticalGradient(
                        listOf(
                            Color.White.copy(alpha = 0.08f),
                            GlassSurfaceLow
                        )
                    )
                }
            )
            .border(
                width = if (selected) 1.3.dp else 1.dp,
                brush = Brush.linearGradient(
                    listOf(
                        Color.White.copy(alpha = if (selected) 0.85f else 0.35f),
                        ringColor
                    )
                ),
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        if (selected) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            listOf(
                                Color.White,
                                Color.White.copy(alpha = 0.85f)
                            )
                        )
                    )
            )
        }
    }
}

@Composable
fun LiquidGlassSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    activeColor: Color = PurplePrimary,
    enabled: Boolean = true,
    testTag: String? = null
) {
    val density = LocalDensity.current
    val thumbProgress by animateFloatAsState(
        targetValue = if (checked) 1f else 0f,
        animationSpec = spring(dampingRatio = 0.72f, stiffness = 420f),
        label = "liquid_switch_thumb"
    )
    val fluidAlpha by animateFloatAsState(
        targetValue = if (checked) 1f else 0f,
        animationSpec = tween(durationMillis = 200),
        label = "liquid_switch_fluid"
    )

    val trackWidth = 56.dp
    val trackHeight = 32.dp
    val thumbSize = 26.dp
    val thumbTravelPx = with(density) { (trackWidth - thumbSize - 6.dp).toPx() }
    val thumbOffsetPx = (thumbProgress * thumbTravelPx).roundToInt()

    val trackBorderBrush = if (checked) {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.85f),
                activeColor.copy(alpha = 0.85f),
                CyanAccent.copy(alpha = 0.38f),
                activeColor.copy(alpha = 0.52f)
            ),
            start = Offset.Zero,
            end = Offset.Infinite
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = 0.42f),
                GlassBorderLow,
                Color.White.copy(alpha = 0.16f)
            ),
            start = Offset.Zero,
            end = Offset.Infinite
        )
    }

    val baseModifier = if (testTag != null) modifier.testTag(testTag) else modifier

    Box(
        modifier = baseModifier
            .minimumInteractiveComponentSize()
            .toggleable(
                value = checked,
                enabled = enabled,
                role = Role.Switch,
                onValueChange = onCheckedChange
            )
            .alpha(if (enabled) 1f else 0.45f),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(width = trackWidth, height = trackHeight)
                .then(
                    if (checked) {
                        Modifier.shadow(
                            elevation = 8.dp,
                            shape = CircleShape,
                            spotColor = activeColor.copy(alpha = 0.48f),
                            ambientColor = Color.Black.copy(alpha = 0.30f)
                        )
                    } else {
                        Modifier
                    }
                )
                .clip(CircleShape)
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.White.copy(alpha = 0.11f),
                            GlassSurfaceLow,
                            Color.White.copy(alpha = 0.04f)
                        )
                    )
                )
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.White.copy(alpha = 0.24f * fluidAlpha),
                            activeColor.copy(alpha = 0.55f * fluidAlpha),
                            CyanAccent.copy(alpha = 0.20f * fluidAlpha),
                            activeColor.copy(alpha = 0.38f * fluidAlpha)
                        )
                    )
                )
                .border(BorderStroke(1.15.dp, trackBorderBrush), CircleShape),
            contentAlignment = Alignment.CenterStart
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
                                    Color.White.copy(alpha = if (checked) 0.34f else 0.18f),
                                    Color.Transparent,
                                    Color.White.copy(alpha = 0.08f)
                                )
                            )
                        ),
                        CircleShape
                    )
            )

            Box(
                modifier = Modifier
                    .padding(start = 3.dp)
                    .offset { IntOffset(thumbOffsetPx, 0) }
                    .size(thumbSize)
                    .shadow(
                        elevation = 6.dp,
                        shape = CircleShape,
                        spotColor = if (checked) activeColor.copy(alpha = 0.55f) else Color.Black.copy(alpha = 0.45f),
                        ambientColor = Color.Black.copy(alpha = 0.35f)
                    )
                    .clip(CircleShape)
                    .background(
                        Brush.verticalGradient(
                            listOf(
                                Color.White.copy(alpha = 0.96f),
                                Color.White.copy(alpha = 0.78f),
                                if (checked) activeColor.copy(alpha = 0.28f) else Color(0xFFD6E0EF)
                            )
                        )
                    )
                    .border(
                        BorderStroke(
                            1.dp,
                            Brush.linearGradient(
                                listOf(
                                    Color.White,
                                    if (checked) activeColor.copy(alpha = 0.45f) else Color.White.copy(alpha = 0.45f)
                                )
                            )
                        ),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.White.copy(alpha = 0.45f),
                                    Color.Transparent
                                ),
                                endY = 28f
                            )
                        )
                )
                if (checked) {
                    Icon(
                        imageVector = Icons.Filled.Check,
                        contentDescription = null,
                        modifier = Modifier.size(13.dp),
                        tint = activeColor
                    )
                }
            }
        }
    }
}

@Composable
fun LiquidGlassDialogButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    accentColor: Color = PurpleLight,
    shape: Shape = RoundedCornerShape(12.dp),
    contentPadding: PaddingValues = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
    content: @Composable RowScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val animatedScale by animateFloatAsState(
        targetValue = if (isPressed && enabled) 0.95f else 1.0f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "liquid_glass_btn_scale"
    )

    val borderBrush = if (enabled) {
        Brush.linearGradient(
            colors = listOf(
                Color.White.copy(alpha = if (isPressed) 0.85f else 0.65f),
                accentColor.copy(alpha = if (isPressed) 0.88f else 0.58f),
                CyanAccent.copy(alpha = if (isPressed) 0.38f else 0.18f),
                accentColor.copy(alpha = if (isPressed) 0.55f else 0.30f)
            ),
            start = Offset.Zero,
            end = Offset.Infinite
        )
    } else {
        Brush.verticalGradient(
            listOf(
                Color.White.copy(alpha = 0.15f),
                Color.White.copy(alpha = 0.05f)
            )
        )
    }

    val backgroundColor = if (enabled) {
        if (isPressed) accentColor.copy(alpha = 0.28f) else accentColor.copy(alpha = 0.15f)
    } else {
        Color.White.copy(alpha = 0.04f)
    }

    Surface(
        onClick = onClick,
        modifier = modifier
            .scale(animatedScale)
            .heightIn(min = 42.dp),
        enabled = enabled,
        shape = shape,
        color = backgroundColor,
        border = BorderStroke(1.dp, borderBrush),
        interactionSource = interactionSource
    ) {
        CompositionLocalProvider(
            LocalContentColor provides if (enabled) accentColor else TextMuted
        ) {
            Box(
                modifier = Modifier.background(
                    Brush.verticalGradient(
                        listOf(
                            Color.White.copy(alpha = if (enabled) 0.12f else 0f),
                            Color.Transparent
                        )
                    )
                ),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    modifier = Modifier.padding(contentPadding),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    content = content
                )
            }
        }
    }
}

@Composable
fun LiquidGlassAlertDialog(
    onDismissRequest: () -> Unit,
    confirmButton: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    dismissButton: (@Composable () -> Unit)? = null,
    icon: (@Composable () -> Unit)? = null,
    title: (@Composable () -> Unit)? = null,
    text: (@Composable () -> Unit)? = null,
    shape: Shape = RoundedCornerShape(24.dp),
    containerColor: Color = LiquidGlassDialogBg,
    accentColor: Color = PurpleLight,
    borderStrokeWidth: Dp = 1.4.dp,
    properties: DialogProperties = DialogProperties()
) {
    AlertDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = confirmButton,
        modifier = modifier
            .shadow(
                elevation = 24.dp,
                shape = shape,
                spotColor = accentColor.copy(alpha = 0.35f),
                ambientColor = Color.Black.copy(alpha = 0.75f)
            )
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color.White.copy(alpha = 0.08f),
                        Color.Transparent,
                        Color.White.copy(alpha = 0.03f)
                    )
                )
            )
            .border(
                borderStrokeWidth,
                Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.72f),
                        accentColor.copy(alpha = 0.65f),
                        CyanAccent.copy(alpha = 0.25f),
                        accentColor.copy(alpha = 0.42f)
                    ),
                    start = Offset.Zero,
                    end = Offset.Infinite
                ),
                shape
            ),
        dismissButton = dismissButton,
        icon = icon,
        title = title,
        text = text,
        shape = shape,
        containerColor = containerColor,
        properties = properties
    )
}

data class HoldParticle(
    val angle: Float,
    val speed: Float,
    val radius: Float
)

@Composable
fun LiquidGlassHoldButton(
    text: String,
    onAction: () -> Unit,
    modifier: Modifier = Modifier,
    holdingText: String = "Hold to commit",
    icon: ImageVector? = null,
    accentColor: Color = PurpleLight,
    holdDurationMillis: Long = 3000L,
    enabled: Boolean = true,
    shape: Shape = RoundedCornerShape(16.dp),
    testTag: String? = null
) {
    var isHolding by remember { mutableStateOf(false) }
    var isExploding by remember { mutableStateOf(false) }
    val progressAnimatable = remember { Animatable(0f) }
    val explodeAnimatable = remember { Animatable(0f) }
    val coroutineScope = rememberCoroutineScope()

    val isWaveActive = isHolding || progressAnimatable.value > 0f
    val wavePhase = if (isWaveActive) {
        val infiniteTransition = rememberInfiniteTransition(label = "fluid_wave")
        infiniteTransition.animateFloat(
            initialValue = 0f,
            targetValue = 2f * Math.PI.toFloat(),
            animationSpec = infiniteRepeatable(
                animation = tween(1200, easing = LinearEasing),
                repeatMode = RepeatMode.Restart
            ),
            label = "wave_phase"
        ).value
    } else 0f

    val particles = remember {
        List(40) { index ->
            val angle = (index * (2.0 * Math.PI / 40.0) + (index % 5) * 0.12).toFloat()
            val speed = 120f + (index % 7) * 45f
            val radius = 5f + (index % 4) * 2.5f
            HoldParticle(angle, speed, radius)
        }
    }

    LaunchedEffect(isHolding) {
        if (isHolding && enabled && !isExploding) {
            val remaining = (1f - progressAnimatable.value) * holdDurationMillis
            val result = progressAnimatable.animateTo(
                targetValue = 1f,
                animationSpec = tween(
                    durationMillis = remaining.toInt().coerceAtLeast(10),
                    easing = LinearEasing
                )
            )
            if (progressAnimatable.value >= 0.999f && isHolding) {
                isExploding = true
                coroutineScope.launch {
                    explodeAnimatable.snapTo(0f)
                    explodeAnimatable.animateTo(
                        targetValue = 1f,
                        animationSpec = tween(450, easing = FastOutSlowInEasing)
                    )
                    onAction()
                    isExploding = false
                    progressAnimatable.snapTo(0f)
                    explodeAnimatable.snapTo(0f)
                }
            }
        } else if (!isHolding && !isExploding) {
            if (progressAnimatable.value > 0f) {
                progressAnimatable.animateTo(
                    targetValue = 0f,
                    animationSpec = tween(250, easing = FastOutSlowInEasing)
                )
            }
        }
    }

    val progress = progressAnimatable.value
    val explodeVal = explodeAnimatable.value

    val buttonScale by animateFloatAsState(
        targetValue = when {
            isExploding -> 1.04f - explodeVal * 0.04f
            isHolding -> 0.97f
            else -> 1f
        },
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "btn_scale"
    )

    val currentModifier = modifier
        .scale(buttonScale)
        .then(if (testTag != null) Modifier.testTag(testTag) else Modifier)
        .pointerInput(enabled, isExploding) {
            if (!enabled || isExploding) return@pointerInput
            awaitEachGesture {
                awaitFirstDown(requireUnconsumed = false)
                isHolding = true
                waitForUpOrCancellation()
                isHolding = false
            }
        }

    Box(
        modifier = currentModifier,
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            shape = shape,
            color = if (isHolding) accentColor.copy(alpha = 0.16f) else accentColor.copy(alpha = 0.08f),
            border = BorderStroke(
                width = if (isHolding) 1.5.dp else 1.dp,
                brush = Brush.verticalGradient(
                    listOf(
                        accentColor.copy(alpha = if (isHolding) 0.85f else 0.45f),
                        accentColor.copy(alpha = if (isHolding) 0.50f else 0.20f)
                    )
                )
            )
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                if (progress > 0f) {
                    val fillWidth = size.width * progress
                    val waveAmplitude = 5.dp.toPx()
                    val wavePath = Path().apply {
                        moveTo(0f, 0f)
                        lineTo((fillWidth - waveAmplitude).coerceAtLeast(0f), 0f)
                        var y = 0f
                        val step = 4.dp.toPx()
                        while (y <= size.height) {
                            val waveOffset = sin((y / size.height) * 4f * Math.PI.toFloat() + wavePhase) * waveAmplitude
                            lineTo(fillWidth + waveOffset, y)
                            y += step
                        }
                        lineTo(0f, size.height)
                        close()
                    }

                    drawPath(
                        path = wavePath,
                        brush = Brush.horizontalGradient(
                            listOf(
                                accentColor.copy(alpha = 0.22f),
                                accentColor.copy(alpha = 0.45f + progress * 0.25f)
                            ),
                            startX = 0f,
                            endX = fillWidth.coerceAtLeast(1f)
                        )
                    )

                    drawPath(
                        path = wavePath,
                        brush = Brush.verticalGradient(
                            listOf(
                                Color.White.copy(alpha = 0.65f),
                                accentColor.copy(alpha = 0.85f)
                            )
                        ),
                        style = Stroke(width = 1.5.dp.toPx(), cap = StrokeCap.Round)
                    )

                    val flecks = 6
                    for (i in 0 until flecks) {
                        val fx = (fillWidth * (0.2f + (i * 0.13f))).coerceIn(0f, fillWidth)
                        val fy = (size.height * ((i * 0.28f + wavePhase * 0.1f) % 1f))
                        drawCircle(
                            color = Color.White.copy(alpha = 0.4f),
                            radius = 1.5.dp.toPx(),
                            center = Offset(fx, fy)
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = if (isHolding) Color.White else accentColor
                )
                Spacer(modifier = Modifier.width(8.dp))
            }
            Text(
                text = if (isHolding || progress > 0.05f) holdingText else text,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (isHolding) Color.White else accentColor
            )
        }

        if (isExploding && explodeVal > 0f) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val cx = size.width / 2f
                val cy = size.height / 2f
                val alpha = (1f - explodeVal).coerceIn(0f, 1f)
                val densityVal = density

                particles.forEach { p ->
                    val dist = p.speed * explodeVal * 2.5f * densityVal
                    val px = cx + cos(p.angle) * dist
                    val py = cy + sin(p.angle) * dist
                    val r = p.radius * densityVal * (1f - explodeVal * 0.25f)

                    drawCircle(
                        color = accentColor.copy(alpha = alpha * 0.40f),
                        radius = r * 1.6f,
                        center = Offset(px, py)
                    )
                    drawCircle(
                        color = accentColor.copy(alpha = alpha * 0.90f),
                        radius = r,
                        center = Offset(px, py)
                    )
                    drawCircle(
                        color = Color.White.copy(alpha = alpha * 0.95f),
                        radius = r * 0.45f,
                        center = Offset(px - r * 0.25f, py - r * 0.25f)
                    )
                }
            }
        }
    }
}
