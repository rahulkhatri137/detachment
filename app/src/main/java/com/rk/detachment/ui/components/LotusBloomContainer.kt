package com.rk.detachment.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.rk.detachment.ui.theme.CyanAccent
import com.rk.detachment.ui.theme.FrostedBackgroundDarker
import com.rk.detachment.ui.theme.PurpleLight
import com.rk.detachment.ui.theme.RoseAccent
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.sqrt

fun createLotusPetalPath(size: Size, progress: Float): Path {
    var compositePath = Path()
    if (size.width <= 0f || size.height <= 0f || progress <= 0f) {
        return compositePath
    }

    val p = progress.coerceIn(0f, 1f)
    val cx = size.width / 2f
    val cy = size.height / 2f
    val maxD = sqrt(cx * cx + cy * cy) * 1.45f

    val mergeProgress = ((p - 0.66f) / 0.34f).coerceIn(0f, 1f)
    val mergeEased = mergeProgress * mergeProgress * (3f - 2f * mergeProgress)
    val coreR = maxD * (0.045f + 0.22f * p.pow(1.6f) + 0.78f * mergeEased)

    compositePath.addOval(
        Rect(
            left = cx - coreR,
            top = cy - coreR,
            right = cx + coreR,
            bottom = cy + coreR
        )
    )

    val numPetals = 8
    val sweepSpan = 0.44f
    val twoPi = 2f * PI.toFloat()

    for (k in 0 until numPetals) {
        val onset = (k.toFloat() / numPetals.toFloat()) * sweepSpan
        val rawPk = ((p - onset) / (1f - sweepSpan)).coerceIn(0f, 1f)
        val pk = 1f - (1f - rawPk).pow(2.4f)
        if (pk <= 0.004f) continue

        val length = maxD * (0.04f + 0.96f * pk)
        val baseAngle = (-PI.toFloat() / 2f) + k.toFloat() * (twoPi / numPetals.toFloat())
        val angle = baseAngle - 0.45f * (1f - pk)

        val widthFactor = 0.25f + 0.72f * mergeEased
        val halfWidth = length * widthFactor * (0.65f + 0.35f * pk)

        val ux = cos(angle)
        val uy = sin(angle)
        val nx = -uy
        val ny = ux

        val tipX = cx + ux * length
        val tipY = cy + uy * length

        val c1Len = length * 0.24f
        val c1Side = halfWidth * 1.10f
        val c2Len = length * 0.66f
        val c2Side = halfWidth * 0.56f

        val petalPath = Path().apply {
            moveTo(cx, cy)
            cubicTo(
                cx + ux * c1Len + nx * c1Side,
                cy + uy * c1Len + ny * c1Side,
                cx + ux * c2Len + nx * c2Side,
                cy + uy * c2Len + ny * c2Side,
                tipX,
                tipY
            )
            cubicTo(
                cx + ux * c2Len - nx * c2Side,
                cy + uy * c2Len - ny * c2Side,
                cx + ux * c1Len - nx * c1Side,
                cy + uy * c1Len - ny * c1Side,
                cx,
                cy
            )
            close()
        }

        compositePath = Path.combine(PathOperation.Union, compositePath, petalPath)
    }

    return compositePath
}

@Composable
fun LotusBloomContainer(
    modifier: Modifier = Modifier,
    triggerKey: Any? = Unit,
    durationMillis: Int = 1200,
    backgroundColor: Color = FrostedBackgroundDarker,
    content: @Composable BoxScope.() -> Unit
) {
    val bloomAnim = remember { Animatable(0f) }
    LaunchedEffect(triggerKey) {
        bloomAnim.snapTo(0f)
        bloomAnim.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = durationMillis,
                easing = FastOutSlowInEasing
            )
        )
    }

    val bloomProgress = bloomAnim.value
    val contentScale = remember(bloomProgress) {
        0.92f + 0.08f * bloomProgress
    }
    val contentAlpha = remember(bloomProgress) {
        (bloomProgress * 2.2f).coerceIn(0f, 1f)
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .drawWithContent {
                    if (bloomProgress >= 1f) {
                        drawContent()
                    } else if (bloomProgress > 0.002f && size.width > 0f && size.height > 0f) {
                        val path = createLotusPetalPath(size, bloomProgress)
                        clipPath(path) {
                            this@drawWithContent.drawContent()
                        }

                        val rimAlpha = if (bloomProgress < 0.72f) {
                            1f
                        } else {
                            (1f - (bloomProgress - 0.72f) / 0.28f).coerceIn(0f, 1f)
                        }

                        if (rimAlpha > 0.01f) {
                            drawPath(
                                path = path,
                                brush = Brush.linearGradient(
                                    colors = listOf(
                                        PurpleLight.copy(alpha = 0.42f * rimAlpha),
                                        RoseAccent.copy(alpha = 0.36f * rimAlpha),
                                        CyanAccent.copy(alpha = 0.28f * rimAlpha)
                                    ),
                                    start = Offset.Zero,
                                    end = Offset(size.width, size.height)
                                ),
                                style = Stroke(width = 6.dp.toPx())
                            )
                            drawPath(
                                path = path,
                                brush = Brush.linearGradient(
                                    colors = listOf(
                                        Color.White.copy(alpha = 0.92f * rimAlpha),
                                        PurpleLight.copy(alpha = 0.86f * rimAlpha),
                                        RoseAccent.copy(alpha = 0.86f * rimAlpha),
                                        CyanAccent.copy(alpha = 0.70f * rimAlpha)
                                    ),
                                    start = Offset.Zero,
                                    end = Offset(size.width, size.height)
                                ),
                                style = Stroke(width = 1.8.dp.toPx())
                            )
                        }
                    }
                }
                .graphicsLayer {
                    scaleX = contentScale
                    scaleY = contentScale
                    alpha = contentAlpha
                    transformOrigin = TransformOrigin.Center
                },
            content = content
        )
    }
}
