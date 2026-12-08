// artist image cache that delegates lookups solely to installed .surpck cover providers; zero built-in network calls

package com.manikdev.spotify.utils

import com.manikdev.spotify.backend.CoverBackend
import com.manikdev.spotify.db.entities.ArtistEntity
import java.util.Locale
import java.util.concurrent.ConcurrentHashMap

object ArtistImageResolver {
    private val memoryCache = ConcurrentHashMap<String, String>()

    suspend fun resolveThumbnail(artist: ArtistEntity): String? {
        val normalizedName = artist.name.trim()
        if (normalizedName.isBlank()) return null

        val key = "${artist.id}:${normalizedName.lowercase(Locale.ROOT)}"
        memoryCache[key]?.let { return it }

        val resolved = CoverBackend.resolveArtistImage(normalizedName, artist.id)
        if (!resolved.isNullOrBlank()) {
            memoryCache[key] = resolved
        }
        return resolved
    }

    fun clearCache() {
        memoryCache.clear()
    }
}
