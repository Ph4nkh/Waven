/*
 * SimpMusic - https://github.com/maxrave-dev/SimpMusic
 * Copyright (C) 2023-present maxrave-dev and contributors
 *
 * Licensed under the GNU General Public License v3.0 with additional terms
 * under section 7 (see the LICENSE file). In short:
 * - Do not use this code in closed-source or non-GPL software. Any software
 *   that includes it and is distributed must be released, with its full
 *   source code, under the GPL v3.
 * - Keep this notice intact and show "Based on SimpMusic by maxrave-dev"
 *   in the app's About or Credits screen.
 * - Give modified versions a different name, application ID and icon, and do
 *   not use the SimpMusic name or logo.
 * - Do not use this code to train, fine-tune or evaluate AI models.
 *
 * Violations will be reported, including DMCA takedown notices to the
 * hosting service or app store.
 */

package com.maxrave.simpmusic.expect.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.maxrave.simpmusic.ui.component.rememberSurfaceDarkColors
import com.maxrave.simpmusic.ui.theme.typo

/**
 * Reads a Listen Together room's QR code. Android scans with the camera in a bottom sheet, and keeps
 * scanning past a code that is not a room. Desktop has no camera API, so it reads the code from an
 * image file the user picks, and [onUnreadable] means that image held no room.
 */
@Composable
expect fun RoomQrScanner(
    onRoomCode: (String) -> Unit,
    onUnreadable: () -> Unit,
    onDismiss: () -> Unit,
)

/** A message centred in the viewfinder square, with an optional spinner above and action below. */
@Composable
internal fun Status(
    text: String,
    progress: Boolean,
    action: (@Composable () -> Unit)? = null,
) {
    Column(
        modifier = Modifier.padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        if (progress) CircularProgressIndicator()
        Text(
            text = text,
            style = typo().bodyMedium,
            color = rememberSurfaceDarkColors().content,
            textAlign = TextAlign.Center,
        )
        action?.invoke()
    }
}

/**
 * The sheet's button: the theme's primary fill, 12dp corners, so it follows the user's theme colour.
 * The text colour is set explicitly because typo() bakes a body colour into every style — a stock M3
 * Button inherits that instead of onPrimary and renders pale text on a pale fill.
 */
@Composable
internal fun SheetButton(
    text: String,
    onClick: () -> Unit,
) {
    Button(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(),
    ) {
        Text(
            text = text,
            style = typo().labelSmall,
            color = LocalContentColor.current,
            modifier = Modifier.padding(vertical = 4.dp),
        )
    }
}

/** Four corner brackets marking where the code should sit. */
@Composable
internal fun ViewfinderCorners(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val arm = size.minDimension * 0.14f
        val stroke = 4.dp.toPx()
        val corners =
            listOf(
                Offset(0f, 0f) to Offset(1f, 1f),
                Offset(size.width, 0f) to Offset(-1f, 1f),
                Offset(0f, size.height) to Offset(1f, -1f),
                Offset(size.width, size.height) to Offset(-1f, -1f),
            )
        corners.forEach { (corner, direction) ->
            drawLine(Color.White, corner, corner + Offset(direction.x * arm, 0f), stroke, StrokeCap.Round)
            drawLine(Color.White, corner, corner + Offset(0f, direction.y * arm), stroke, StrokeCap.Round)
        }
    }
}