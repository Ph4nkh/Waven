package com.auvalys.music.feature.sync

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.auvalys.music.R
import com.auvalys.music.core.feature.Feature
import com.auvalys.music.core.feature.FeatureScreen
import com.auvalys.music.core.feature.SettingsGroup
import com.auvalys.music.core.feature.SettingsPage

/**
 * Sync with the Windows app (Auvalys PC, still named Auralys) by QR code (FEATURES.md section 28): a settings page under Library, the full screen
 * `Route.Feature("pc_sync")`, [SyncEntryRow] for the Backup and restore page, and auvalys://sync links (or the earlier zaneva://sync and auralys://sync)
 * ([SyncLinkActivity]).
 */
object SyncFeature : Feature {
    override val id: String = "sync"

    /** Screen id of the full sync screen. */
    const val SCREEN = "pc_sync"

    override fun onAppStart(context: android.content.Context, graph: com.auvalys.music.AppGraph) {
        // the safety backup before a merge is the same ZIP as Settings > Backup
        if (SyncHooks.writeBackup == null) {
            val app = context.applicationContext
            SyncHooks.writeBackup = { file -> com.auvalys.music.feature.backup.BackupWriter.write(app, graph, android.net.Uri.fromFile(file)) }
        }
    }

    // PC sync is intentionally hidden from the Waven Android UI. Keep this feature registered so its
    // startup backup hook remains available to the existing backup/restore implementation.
    override fun settingsPages(): List<SettingsPage> = emptyList()

    override fun screens(): Map<String, FeatureScreen> = emptyMap()
}
