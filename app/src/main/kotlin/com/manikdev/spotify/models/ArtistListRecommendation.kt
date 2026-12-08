// ArtistListRecommendation.kt

package com.manikdev.spotify.models

import com.manikdev.spotify.module.catalog.CatalogItem

data class ArtistGroup(
    val artistName: String,
    val artistId: String?,
    val artistThumbnailUrl: String?,
    val items: List<CatalogItem>,
)
