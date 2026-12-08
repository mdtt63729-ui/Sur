// ItemsPage.kt

package com.manikdev.spotify.models

import com.manikdev.spotify.module.catalog.CatalogItem

data class ItemsPage(
    val items: List<CatalogItem>,
    val continuation: String?,
)
