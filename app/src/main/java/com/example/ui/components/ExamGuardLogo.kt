package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.brandColors

/**
 * Exam Jitu emblem featuring a layered pearl-white shield,
 * bold crimson geometric "1" (JI) and "7" (TU) monogram,
 * and a circular cobalt-blue checkmark badge.
 */
@Composable
fun ExamGuardLogo(
    modifier: Modifier = Modifier,
    size: Dp = 68.dp,
    primaryRed: Color = MaterialTheme.brandColors.logoPrimary,
    deepRed: Color = MaterialTheme.brandColors.logoDeep,
    accentBlue: Color = MaterialTheme.brandColors.accentBlue
) {
    val description = stringResource(R.string.cd_examguard_logo)
    Box(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = description },
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size)) {
            val w = this.size.width
            val h = this.size.height

            // Main layered shield path
            val shieldPath = Path().apply {
                moveTo(w * 0.50f, h * 0.08f)
                lineTo(w * 0.84f, h * 0.21f)
                lineTo(w * 0.84f, h * 0.50f)
                cubicTo(
                    w * 0.84f, h * 0.72f,
                    w * 0.68f, h * 0.87f,
                    w * 0.50f, h * 0.93f
                )
                cubicTo(
                    w * 0.32f, h * 0.87f,
                    w * 0.16f, h * 0.72f,
                    w * 0.16f, h * 0.50f
                )
                lineTo(w * 0.16f, h * 0.21f)
                close()
            }

            // Crisp white shield fill
            drawPath(
                path = shieldPath,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.White,
                        Color(0xFFFEF2F2)
                    )
                )
            )

            // Subtle blue inner shield rim highlight
            val innerShieldPath = Path().apply {
                moveTo(w * 0.50f, h * 0.135f)
                lineTo(w * 0.785f, h * 0.245f)
                lineTo(w * 0.785f, h * 0.495f)
                cubicTo(
                    w * 0.785f, h * 0.685f,
                    w * 0.65f, h * 0.815f,
                    w * 0.50f, h * 0.87f
                )
                cubicTo(
                    w * 0.35f, h * 0.815f,
                    w * 0.215f, h * 0.685f,
                    w * 0.215f, h * 0.495f
                )
                lineTo(w * 0.215f, h * 0.245f)
                close()
            }
            drawPath(
                path = innerShieldPath,
                color = accentBlue.copy(alpha = 0.20f),
                style = Stroke(width = w * 0.022f, join = StrokeJoin.Round)
            )

            // Geometric "1" (JI) + "7" (TU) monogram in deep crimson red
            val monogramBrush = Brush.linearGradient(
                colors = listOf(primaryRed, deepRed)
            )
            val monogramStroke = Stroke(
                width = w * 0.072f,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )

            val onePath = Path().apply {
                moveTo(w * 0.31f, h * 0.39f)
                lineTo(w * 0.385f, h * 0.33f)
                lineTo(w * 0.385f, h * 0.64f)
                moveTo(w * 0.305f, h * 0.64f)
                lineTo(w * 0.455f, h * 0.64f)
            }
            drawPath(
                path = onePath,
                brush = monogramBrush,
                style = monogramStroke
            )

            val sevenPath = Path().apply {
                moveTo(w * 0.51f, h * 0.33f)
                lineTo(w * 0.70f, h * 0.33f)
                lineTo(w * 0.555f, h * 0.64f)
            }
            drawPath(
                path = sevenPath,
                brush = monogramBrush,
                style = monogramStroke
            )

            // Circular Cobalt Blue Checkmark Seal at bottom-right
            val badgeCenter = Offset(w * 0.75f, h * 0.75f)
            val badgeRadius = w * 0.175f

            drawCircle(
                color = Color.White,
                radius = badgeRadius + w * 0.035f,
                center = badgeCenter
            )
            drawCircle(
                brush = Brush.linearGradient(
                    colors = listOf(Color(0xFF2563EB), accentBlue)
                ),
                radius = badgeRadius,
                center = badgeCenter
            )

            val checkPath = Path().apply {
                moveTo(badgeCenter.x - badgeRadius * 0.46f, badgeCenter.y + badgeRadius * 0.04f)
                lineTo(badgeCenter.x - badgeRadius * 0.10f, badgeCenter.y + badgeRadius * 0.40f)
                lineTo(badgeCenter.x + badgeRadius * 0.48f, badgeCenter.y - badgeRadius * 0.34f)
            }
            drawPath(
                path = checkPath,
                color = Color.White,
                style = Stroke(
                    width = w * 0.055f,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )
        }
    }
}
