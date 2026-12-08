// SimilarRecommendation.kt

package com.manikdev.spotify.models

import com.manikdev.spotify.module.catalog.CatalogItem
import com.manikdev.spotify.db.entities.LocalItem

data class SimilarRecommendation(
    val title: LocalItem,
    val items: List<CatalogItem>,
)
