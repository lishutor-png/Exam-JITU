package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.brandColors

/**
 * Unified Exam Jitu emblem shared across launcher icon, splash screen, and in-app UI:
 * white shield, crimson "17" (JI TU) monogram, and cobalt-blue checkmark seal.
 */
@Suppress("UNUSED_PARAMETER")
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
        Image(
            painter = painterResource(id = R.drawable.ic_exam_jitu_logo),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxSize()
        )
    }
}
