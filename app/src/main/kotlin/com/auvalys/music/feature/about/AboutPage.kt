package com.auvalys.music.feature.about

import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.PathFillType
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Matrix
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.compose.foundation.Canvas as ComposeCanvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.core.content.FileProvider
import com.auvalys.music.BuildConfig
import com.auvalys.music.R
import com.auvalys.music.core.feature.Features
import com.auvalys.music.core.feature.SettingsScope
import com.auvalys.music.feature.appearance.PageColumn
import com.auvalys.music.ui.components.PillButton
import com.auvalys.music.ui.components.Toasts
import com.auvalys.music.ui.findActivity
import com.auvalys.music.ui.icons.AuIcons
import com.auvalys.music.ui.nav.Route
import com.auvalys.music.ui.settings.ActionRow
import com.auvalys.music.ui.settings.ChevronTrailing
import com.auvalys.music.ui.settings.SettingsSection
import com.auvalys.music.ui.theme.Au
import java.io.File
import coil3.compose.AsyncImage

/**
 * "Tentang" (spec settings.md 6.10): header, update check, developer banner, social links, support button, and a last
 * row for the open-source licences.
 */
internal object AboutPage {
    private const val INSTAGRAM = "https://www.instagram.com/mwraaahh/"
    private const val TIKTOK = "https://www.tiktok.com/@ph4nkh"

    @Composable
    fun Content(scope: SettingsScope) {
        val context = LocalContext.current
        val c = Au.colors
        var support by remember { mutableStateOf(false) }
        Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = scope.screen.bottomPadding.calculateBottomPadding())) {
            com.auvalys.music.ui.settings.SettingsHeaderFirst()
            // Waven identity card and app description.
            Row(
                Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp).fillMaxWidth().clip(com.auvalys.music.ui.settings.SettingsCardShape).background(c.surface).padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Image(
                    painterResource(R.drawable.ic_launcher_foreground),
                    contentDescription = "Waven",
                    colorFilter = ColorFilter.tint(if (c.dark) Color.White else Color(0xFF1A1A1A)),
                    modifier = Modifier.size(64.dp),
                )
                Spacer(Modifier.width(16.dp))
                Column {
                    Text("Waven", style = Au.type.display.copy(fontSize = 28.sp, lineHeight = 34.sp, fontWeight = FontWeight.Bold), color = c.text)
                    Text(
                        stringResource(R.string.look_version_line, BuildConfig.VERSION_NAME) + if (BuildConfig.DEBUG) "  \u00B7  debug" else "",
                        style = com.auvalys.music.ui.settings.rowSubStyle(),
                        color = c.muted,
                    )
                    Text(
                        stringResource(R.string.look_about_description),
                        style = com.auvalys.music.ui.settings.rowSubStyle(),
                        color = c.muted,
                        modifier = Modifier.padding(top = 6.dp),
                    )
                }
            }
            Spacer(Modifier.height(12.dp))
            Box(Modifier.padding(horizontal = 16.dp)) {
                com.auvalys.music.ui.settings.SettingsCard { com.auvalys.music.feature.update.UpdateFeature.CheckRow(scope.highlight) }
            }
            Spacer(Modifier.height(24.dp))
            DeveloperBanner()
            Spacer(Modifier.height(4.dp))
            SettingsSection(stringResource(R.string.look_social), top = 0.dp) {
                com.auvalys.music.ui.settings.SettingsRow(stringResource(R.string.look_instagram), icon = BrandIcons.Instagram, value = "@mwraaahh", onClick = { openUrl(context, INSTAGRAM) })
                com.auvalys.music.ui.settings.SettingsRow(stringResource(R.string.look_tiktok), icon = BrandIcons.TikTok, value = "@ph4nkh", onClick = { openUrl(context, TIKTOK) })
            }
            Spacer(Modifier.height(20.dp))
            // support: a full-width 60 dp ink button, fully round in Kaca, 8 dp corners in Datar
            val shape = if (Au.look.glass) RoundedCornerShape(50) else RoundedCornerShape(8.dp)
            Row(
                Modifier.padding(horizontal = 16.dp).fillMaxWidth().height(60.dp).clip(shape).background(c.accent).clickable { support = true }.padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
            ) {
                Icon(AuIcons.HeartFilled, null, tint = c.onAccent, modifier = Modifier.size(22.dp))
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(stringResource(R.string.look_support), style = Au.type.body.copy(fontWeight = FontWeight.Bold), color = c.onAccent)
                    Text(stringResource(R.string.look_support_line), style = Au.type.caption.copy(fontSize = 11.sp, fontWeight = FontWeight.Normal), color = c.onAccent.copy(alpha = 0.8f))
                }
            }
            // the open-source licences (docs/LICENCES-AUDIT.md): one quiet row under everything else
            SettingsSection(null) {
                com.auvalys.music.ui.settings.SettingsRow(stringResource(R.string.look_licences), onClick = { scope.screen.open(Route.Settings(AboutFeature.LICENCES_PAGE)) })
            }
            Spacer(Modifier.height(48.dp))
        }
        if (support) SupportDialog { support = false }
    }

    private fun openUrl(context: Context, url: String) {
        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
            .onFailure { Toasts.show(context.getString(R.string.look_open_failed)) }
    }
}

/** Social marks, drawn as one-colour glyphs (they take the row's ink colour). */
private object BrandIcons {
    private fun glyph(name: String, d: String): ImageVector =
        ImageVector.Builder(name, 24.dp, 24.dp, 24f, 24f)
            .addPath(addPathNodes(d), pathFillType = PathFillType.EvenOdd, fill = SolidColor(Color.Black))
            .build()

    /** Instagram camera glyph. */
    val Instagram: ImageVector by lazy {
        glyph(
            "instagram",
            "M7 2.5h10A4.5 4.5 0 0 1 21.5 7v10a4.5 4.5 0 0 1-4.5 4.5H7A4.5 4.5 0 0 1 2.5 17V7A4.5 4.5 0 0 1 7 2.5Z" +
                "M12 7a5 5 0 1 0 0 10a5 5 0 1 0 0-10Z" +
                "M18 5.6a1.15 1.15 0 1 0 0 2.3a1.15 1.15 0 1 0 0-2.3Z",
        )
    }

    /** The TikTok note. */
    val TikTok: ImageVector by lazy {
        glyph(
            "tiktok",
            "M16.6 5.6C15.8 4.7 15.4 3.6 15.4 2.5h-3.1v12.6c0 1.45-1.2 2.6-2.6 2.6s-2.6-1.15-2.6-2.6 1.2-2.6 2.6-2.6c0.3 0 0.55 0.05 0.8 0.1V9.4c-0.25-0.05-0.55-0.05-0.8-0.05-3.15 0-5.7 2.55-5.7 5.75S6.55 20.9 9.7 20.9s5.7-2.55 5.7-5.7V8.8c1.25 0.9 2.75 1.4 4.3 1.4V7.1c-1.2 0-2.35-0.55-3.1-1.5Z",
        )
    }
}

/**
 * Waven developer banner. Uses original Compose artwork instead of the previous developer's media.
 */
@Composable
private fun DeveloperBanner() {
    Box(
        Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .height(230.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xFF101629),
                        Color(0xFF34245F),
                        Color(0xFF087E8B)
                    )
                )
            )
    ) {
        // Developer banner image
        AsyncImage(
            model = R.drawable.dev_banner,
            contentDescription = "Developer Banner",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Dark overlay for readable text
        Box(
            Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.30f))
        )

        // Developer name
        Column(
            Modifier
                .align(Alignment.BottomStart)
                .padding(20.dp)
        ) {
            Text(
                "ph4nkh",
                style = Au.type.display.copy(
                    fontSize = 28.sp,
                    lineHeight = 34.sp,
                    fontWeight = FontWeight.Bold
                ),
                color = Color.White
            )

            Text(
                stringResource(R.string.look_developer),
                style = Au.type.small.copy(fontSize = 13.sp),
                color = Color.White.copy(alpha = 0.85f)
            )
        }

        // Developer avatar
        Image(
            painter = painterResource(R.drawable.dev_avatar),
            contentDescription = "Developer Profile",
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(18.dp)
                .size(76.dp)
                .clip(CircleShape)
                .border(2.dp, Color.White, CircleShape),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
private fun SupportDialog(onDismiss: () -> Unit) {
    val context = LocalContext.current
    val c = Au.colors
    val window = remember { context.findActivity()?.window }
    DisposableEffect(window) {
        val before = window?.attributes?.screenBrightness
        window?.let { w -> w.attributes = w.attributes.apply { screenBrightness = 1f } }
        onDispose { window?.let { w -> w.attributes = w.attributes.apply { screenBrightness = before ?: -1f } } }
    }
    // an iOS alert without buttons (a tap beside it or Back closes it)
    com.auvalys.music.ui.theme.IosAlert(stringResource(R.string.look_support_title), null, emptyList(), onDismiss) {
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.fillMaxWidth(0.86f).aspectRatio(1f).clip(RoundedCornerShape(24.dp)).background(Color.White).padding(12.dp)) {
                Image(painterResource(R.drawable.qris), stringResource(R.string.look_qris), modifier = Modifier.fillMaxSize())
            }
            Spacer(Modifier.height(10.dp))
            Text(stringResource(R.string.look_merchant), style = Au.type.caption, color = c.muted)
            Text("Ph4nkh", style = Au.type.title.copy(fontSize = 20.sp, fontWeight = FontWeight.Bold), color = c.text)
            Spacer(Modifier.height(6.dp))
            Text(stringResource(R.string.look_qris_hint), style = Au.type.small.copy(fontWeight = FontWeight.Normal), color = c.muted, textAlign = TextAlign.Center)
            Spacer(Modifier.height(14.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Box(
                    Modifier.weight(1f).height(46.dp).clip(RoundedCornerShape(50)).border(1.dp, c.faint, RoundedCornerShape(50)).clickable {
                        if (Build.VERSION.SDK_INT < 29) {
                            // older Android needs a storage permission to write to Pictures: hand it to the share sheet
                            runCatching { shareQris(context) }
                        } else {
                            val ok = runCatching { saveQris(context) }.getOrDefault(false)
                            Toasts.show(context.getString(if (ok) R.string.look_qris_saved else R.string.look_qris_save_failed))
                        }
                    },
                    contentAlignment = Alignment.Center,
                ) { Text(stringResource(R.string.look_save_qris), style = Au.type.button, color = c.text) }
                Box(
                    Modifier.weight(1f).height(46.dp).clip(RoundedCornerShape(50)).background(c.accent).clickable { runCatching { shareQris(context) } },
                    contentAlignment = Alignment.Center,
                ) { Text(stringResource(R.string.look_share), style = Au.type.button, color = c.onAccent) }
            }
            Spacer(Modifier.height(12.dp))
            Text(stringResource(R.string.look_support_note), style = Au.type.caption.copy(fontWeight = FontWeight.Normal), color = c.faint, textAlign = TextAlign.Center)
        }
    }
}

/** The QRIS code redrawn at 1200 px on white, sharp (nearest-neighbour scaling). */
private fun qrisBitmap(context: Context): Bitmap {
    val src = BitmapFactory.decodeResource(context.resources, R.drawable.qris, BitmapFactory.Options().apply { inScaled = false })
    val size = 1200
    val out = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(out)
    canvas.drawColor(android.graphics.Color.WHITE)
    val margin = 40f
    val scale = minOf((size - 2 * margin) / src.width, (size - 2 * margin) / src.height)
    val m = Matrix().apply {
        setScale(scale, scale)
        postTranslate((size - src.width * scale) / 2f, (size - src.height * scale) / 2f)
    }
    canvas.drawBitmap(src, m, android.graphics.Paint().apply { isFilterBitmap = false })
    return out
}

private fun saveQris(context: Context): Boolean {
    if (Build.VERSION.SDK_INT < 29) return false
    val bitmap = qrisBitmap(context)
    val values = ContentValues().apply {
        put(MediaStore.Images.Media.DISPLAY_NAME, "waven_qris.png")
        put(MediaStore.Images.Media.MIME_TYPE, "image/png")
        put(MediaStore.Images.Media.RELATIVE_PATH, Environment.DIRECTORY_PICTURES + "/Waven")
    }
    val uri = context.contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values) ?: return false
    return context.contentResolver.openOutputStream(uri)?.use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) } == true
}

private fun shareQris(context: Context) {
    val file = File(context.cacheDir, "shared").apply { mkdirs() }.let { File(it, "waven_qris.png") }
    file.outputStream().use { qrisBitmap(context).compress(Bitmap.CompressFormat.PNG, 100, it) }
    val uri = FileProvider.getUriForFile(context, LookFileProvider.authority(context), file)
    val send = Intent(Intent.ACTION_SEND).setType("image/png").putExtra(Intent.EXTRA_STREAM, uri).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    context.startActivity(Intent.createChooser(send, null).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
}
