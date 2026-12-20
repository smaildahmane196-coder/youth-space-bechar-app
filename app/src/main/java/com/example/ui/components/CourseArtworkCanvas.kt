package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Brush
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.PhoneAndroid
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.CourseArtworkType
import com.example.ui.theme.DesertGold
import com.example.ui.theme.EmeraldDark
import com.example.ui.theme.EmeraldLight
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.EmeraldSecondary

/**
 * Clean, respectful, high-craft exhibition graphics for the Techouse showcase gallery.
 * Rendered natively in Compose Canvas so every gallery tile and lightbox zoom stays razor-sharp.
 */
@Composable
fun CourseArtworkTile(
    artworkType: CourseArtworkType,
    badgeLabel: String,
    modifier: Modifier = Modifier
) {
    val palette = when (artworkType) {
        CourseArtworkType.WEB_ARCHITECTURE,
        CourseArtworkType.WEB_RESPONSIVE,
        CourseArtworkType.WEB_DEPLOYMENT,
        CourseArtworkType.WEB_TEAM_SHOWCASE -> Triple(EmeraldDark, EmeraldSecondary, DesertGold)

        CourseArtworkType.AI_NEURAL_MAP,
        CourseArtworkType.AI_DATA_INSIGHTS,
        CourseArtworkType.AI_PROMPT_LAB,
        CourseArtworkType.AI_ETHICS_DEMO -> Triple(Color(0xFF064E4B), EmeraldLight, DesertGold)

        CourseArtworkType.UI_WIREFRAMES,
        CourseArtworkType.UI_DESIGN_SYSTEM,
        CourseArtworkType.UI_BRAND_IDENTITY,
        CourseArtworkType.UI_PROTOTYPE_FLOW -> Triple(Color(0xFF2B4C3F), Color(0xFFD98E14), Color(0xFFFDE6B8))

        CourseArtworkType.MOBILE_COMPOSE_UI,
        CourseArtworkType.MOBILE_NAVIGATION,
        CourseArtworkType.MOBILE_OFFLINE_DATA,
        CourseArtworkType.MOBILE_APP_LAUNCH -> Triple(Color(0xFF083E30), Color(0xFF008963), DesertGold)
    }

    val centerIcon = when (artworkType) {
        CourseArtworkType.WEB_ARCHITECTURE,
        CourseArtworkType.WEB_RESPONSIVE,
        CourseArtworkType.WEB_DEPLOYMENT,
        CourseArtworkType.WEB_TEAM_SHOWCASE -> Icons.Rounded.Code

        CourseArtworkType.AI_NEURAL_MAP,
        CourseArtworkType.AI_DATA_INSIGHTS,
        CourseArtworkType.AI_PROMPT_LAB,
        CourseArtworkType.AI_ETHICS_DEMO -> Icons.Rounded.AutoAwesome

        CourseArtworkType.UI_WIREFRAMES,
        CourseArtworkType.UI_DESIGN_SYSTEM,
        CourseArtworkType.UI_BRAND_IDENTITY,
        CourseArtworkType.UI_PROTOTYPE_FLOW -> Icons.Rounded.Brush

        CourseArtworkType.MOBILE_COMPOSE_UI,
        CourseArtworkType.MOBILE_NAVIGATION,
        CourseArtworkType.MOBILE_OFFLINE_DATA,
        CourseArtworkType.MOBILE_APP_LAUNCH -> Icons.Rounded.PhoneAndroid
    }

    Box(
        modifier = modifier
            .background(
                Brush.linearGradient(
                    colors = listOf(palette.first, palette.second),
                    start = Offset.Zero,
                    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Subtle architectural grid lines
            val step = w / 8f
            var x = step
            while (x < w) {
                drawLine(
                    color = Color.White.copy(alpha = 0.06f),
                    start = Offset(x, 0f),
                    end = Offset(x, h),
                    strokeWidth = 1f
                )
                x += step
            }
            var y = step
            while (y < h) {
                drawLine(
                    color = Color.White.copy(alpha = 0.06f),
                    start = Offset(0f, y),
                    end = Offset(w, y),
                    strokeWidth = 1f
                )
                y += step
            }

            // Soft glowing circle accent
            drawCircle(
                color = palette.third.copy(alpha = 0.22f),
                radius = minOf(w, h) * 0.42f,
                center = Offset(w * 0.85f, h * 0.16f)
            )

            when (artworkType) {
                CourseArtworkType.WEB_ARCHITECTURE,
                CourseArtworkType.WEB_RESPONSIVE,
                CourseArtworkType.WEB_DEPLOYMENT,
                CourseArtworkType.WEB_TEAM_SHOWCASE -> {
                    // Browser window mockup
                    drawRoundRect(
                        color = Color.White.copy(alpha = 0.94f),
                        topLeft = Offset(w * 0.10f, h * 0.16f),
                        size = Size(w * 0.80f, h * 0.68f),
                        cornerRadius = CornerRadius(14f, 14f)
                    )
                    drawRoundRect(
                        color = EmeraldPrimary.copy(alpha = 0.14f),
                        topLeft = Offset(w * 0.10f, h * 0.16f),
                        size = Size(w * 0.80f, h * 0.14f),
                        cornerRadius = CornerRadius(14f, 14f)
                    )
                    // Browser dots
                    listOf(0.16f, 0.22f, 0.28f).forEachIndexed { idx, cx ->
                        drawCircle(
                            color = if (idx == 0) DesertGold else EmeraldPrimary.copy(alpha = 0.6f),
                            radius = 4.5f,
                            center = Offset(w * cx, h * 0.23f)
                        )
                    }
                    // Hero bar + layout cards
                    drawRoundRect(
                        color = EmeraldPrimary,
                        topLeft = Offset(w * 0.16f, h * 0.36f),
                        size = Size(w * 0.68f, h * 0.14f),
                        cornerRadius = CornerRadius(8f, 8f)
                    )
                    val cardW = w * 0.20f
                    listOf(0.16f, 0.40f, 0.64f).forEachIndexed { idx, lx ->
                        drawRoundRect(
                            color = if (idx == 1) DesertGold.copy(alpha = 0.35f) else EmeraldSecondary.copy(alpha = 0.20f),
                            topLeft = Offset(w * lx, h * 0.56f),
                            size = Size(cardW, h * 0.20f),
                            cornerRadius = CornerRadius(8f, 8f)
                        )
                    }
                }

                CourseArtworkType.AI_NEURAL_MAP,
                CourseArtworkType.AI_DATA_INSIGHTS,
                CourseArtworkType.AI_PROMPT_LAB,
                CourseArtworkType.AI_ETHICS_DEMO -> {
                    val leftNodes = listOf(0.28f, 0.50f, 0.72f).map { Offset(w * 0.20f, h * it) }
                    val midNodes = listOf(0.22f, 0.42f, 0.62f, 0.80f).map { Offset(w * 0.50f, h * it) }
                    val rightNodes = listOf(0.36f, 0.64f).map { Offset(w * 0.80f, h * it) }

                    leftNodes.forEach { l ->
                        midNodes.forEach { m ->
                            drawLine(Color.White.copy(alpha = 0.35f), l, m, strokeWidth = 2f)
                        }
                    }
                    midNodes.forEach { m ->
                        rightNodes.forEach { r ->
                            drawLine(DesertGold.copy(alpha = 0.55f), m, r, strokeWidth = 2.2f)
                        }
                    }
                    leftNodes.forEach { drawCircle(Color.White, radius = 9f, center = it) }
                    midNodes.forEach {
                        drawCircle(Color.White, radius = 10f, center = it)
                        drawCircle(EmeraldPrimary, radius = 5f, center = it)
                    }
                    rightNodes.forEach { drawCircle(DesertGold, radius = 12f, center = it) }

                    // Overlay bar chart for data insights variant
                    if (artworkType == CourseArtworkType.AI_DATA_INSIGHTS) {
                        val bars = listOf(0.28f, 0.45f, 0.38f, 0.62f, 0.52f)
                        bars.forEachIndexed { i, frac ->
                            drawRoundRect(
                                color = if (i == 3) DesertGold else Color.White.copy(alpha = 0.82f),
                                topLeft = Offset(w * (0.18f + i * 0.14f), h * (0.86f - frac * 0.52f)),
                                size = Size(w * 0.09f, h * frac * 0.52f),
                                cornerRadius = CornerRadius(6f, 6f)
                            )
                        }
                    }
                }

                CourseArtworkType.UI_WIREFRAMES,
                CourseArtworkType.UI_DESIGN_SYSTEM,
                CourseArtworkType.UI_BRAND_IDENTITY,
                CourseArtworkType.UI_PROTOTYPE_FLOW -> {
                    // Palette swatches & floating wireframe cards
                    drawRoundRect(
                        color = Color.White.copy(alpha = 0.94f),
                        topLeft = Offset(w * 0.12f, h * 0.16f),
                        size = Size(w * 0.44f, h * 0.68f),
                        cornerRadius = CornerRadius(14f, 14f)
                    )
                    drawRoundRect(
                        color = EmeraldPrimary.copy(alpha = 0.85f),
                        topLeft = Offset(w * 0.16f, h * 0.24f),
                        size = Size(w * 0.36f, h * 0.16f),
                        cornerRadius = CornerRadius(8f, 8f)
                    )
                    drawRoundRect(
                        color = Color(0xFFE5ECE8),
                        topLeft = Offset(w * 0.16f, h * 0.45f),
                        size = Size(w * 0.24f, h * 0.08f),
                        cornerRadius = CornerRadius(6f, 6f)
                    )
                    drawRoundRect(
                        color = Color(0xFFE5ECE8),
                        topLeft = Offset(w * 0.16f, h * 0.57f),
                        size = Size(w * 0.36f, h * 0.20f),
                        cornerRadius = CornerRadius(8f, 8f)
                    )
                    // Floating color swatches on right
                    val swatches = listOf(EmeraldPrimary, EmeraldSecondary, DesertGold, Color.White)
                    swatches.forEachIndexed { idx, col ->
                        drawRoundRect(
                            color = col,
                            topLeft = Offset(w * 0.64f, h * (0.18f + idx * 0.165f)),
                            size = Size(w * 0.24f, h * 0.13f),
                            cornerRadius = CornerRadius(10f, 10f)
                        )
                    }
                }

                CourseArtworkType.MOBILE_COMPOSE_UI,
                CourseArtworkType.MOBILE_NAVIGATION,
                CourseArtworkType.MOBILE_OFFLINE_DATA,
                CourseArtworkType.MOBILE_APP_LAUNCH -> {
                    // Two sleek overlapping mobile device frames
                    drawRoundRect(
                        color = Color.White.copy(alpha = 0.24f),
                        topLeft = Offset(w * 0.16f, h * 0.22f),
                        size = Size(w * 0.34f, h * 0.64f),
                        cornerRadius = CornerRadius(18f, 18f)
                    )
                    drawRoundRect(
                        color = Color.White.copy(alpha = 0.96f),
                        topLeft = Offset(w * 0.36f, h * 0.12f),
                        size = Size(w * 0.38f, h * 0.76f),
                        cornerRadius = CornerRadius(20f, 20f)
                    )
                    drawRoundRect(
                        color = Color(0xFF0A3F32),
                        topLeft = Offset(w * 0.36f, h * 0.12f),
                        size = Size(w * 0.38f, h * 0.76f),
                        cornerRadius = CornerRadius(20f, 20f),
                        style = Stroke(width = 4f)
                    )
                    // Inside screen elements
                    drawRoundRect(
                        color = EmeraldPrimary,
                        topLeft = Offset(w * 0.41f, h * 0.22f),
                        size = Size(w * 0.28f, h * 0.18f),
                        cornerRadius = CornerRadius(10f, 10f)
                    )
                    drawRoundRect(
                        color = DesertGold.copy(alpha = 0.85f),
                        topLeft = Offset(w * 0.41f, h * 0.45f),
                        size = Size(w * 0.18f, h * 0.08f),
                        cornerRadius = CornerRadius(6f, 6f)
                    )
                    drawRoundRect(
                        color = EmeraldSecondary.copy(alpha = 0.20f),
                        topLeft = Offset(w * 0.41f, h * 0.58f),
                        size = Size(w * 0.28f, h * 0.16f),
                        cornerRadius = CornerRadius(8f, 8f)
                    )
                    // Bottom curved wave accent
                    val wave = Path().apply {
                        moveTo(0f, h * 0.92f)
                        quadraticTo(w * 0.5f, h * 0.82f, w, h * 0.96f)
                        lineTo(w, h)
                        lineTo(0f, h)
                        close()
                    }
                    drawPath(wave, color = DesertGold.copy(alpha = 0.28f))
                }
            }
        }

        // Top icon pill
        Surface(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(8.dp),
            shape = RoundedCornerShape(10.dp),
            color = Color.Black.copy(alpha = 0.28f)
        ) {
            Icon(
                imageVector = centerIcon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.padding(6.dp)
            )
        }

        // Bottom caption chip
        Surface(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(8.dp),
            shape = RoundedCornerShape(50),
            color = Color.White.copy(alpha = 0.92f)
        ) {
            Text(
                text = badgeLabel,
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = EmeraldPrimary,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                maxLines = 1
            )
        }
    }
}
