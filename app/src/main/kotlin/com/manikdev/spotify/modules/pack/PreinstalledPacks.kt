// the packs that come inside Sur's own apk: they go in on the first start and again when an update brings a newer copy

package com.mochyy.mochymusic.modules.pack

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import timber.log.Timber

internal object PreinstalledPacks {

    // every pack that ships inside the apk: the essentials bundle plus the provider packs
    private val AssetPaths =
        listOf(
            "packs/sur-essentials.surpck",
            "packs/sur-spotify.surpck",
            "packs/sur-applemusic.surpck",
            "packs/sur-navidrome.surpck",
        )

    // the apk install this was last looked at for, so a normal start doesn't copy and hash 6 mb again
    private const val CheckedKey = "preinstalled_checked_for"

    /** the bundled pack when it should go in now: missing, or an older preinstalled copy; never over a copy someone added themselves */
    fun assetPaths(): List<String> = AssetPaths

    fun due(context: Context, prefs: SharedPreferences, assetPath: String): PreparedPack? {
        val stamp = installStamp(context)
        if (stamp == 0L || prefs.getLong(CheckedKey, 0L) == stamp) return null
        val saved = SurPackManager.savedPacks(prefs)
        val prepared = when (val outcome = SurPackManager.checkPreinstalled(context, assetPath, saved.map { it.packId }.toSet())) {
            is PackCheckOutcome.Ready -> outcome.prepared
            is PackCheckOutcome.Invalid -> {
                // don't mark the whole check done here: the other bundled packs still have to go in
                Timber.w("The preinstalled pack %s didn't pass its checks: %s", assetPath, outcome.reason)
                return null
            }
        }
        val current = saved.firstOrNull { it.packId == prepared.index.packId }
        val wanted = current == null || (current.preinstalled && !current.packSha256.equals(prepared.packSha256, ignoreCase = true))
        if (!wanted) {
            prepared.stagedFile.delete()
            markChecked(context, prefs)
            return null
        }
        return prepared
    }

    /** called once the pack is in, so the next start skips the check */
    fun markChecked(context: Context, prefs: SharedPreferences) {
        prefs.edit { putLong(CheckedKey, installStamp(context)) }
    }

    // changes on every install and update of the apk, debug builds included, unlike the version code
    private fun installStamp(context: Context): Long = runCatching {
        context.packageManager.getPackageInfo(context.packageName, 0).lastUpdateTime
    }.getOrDefault(0L)
}
