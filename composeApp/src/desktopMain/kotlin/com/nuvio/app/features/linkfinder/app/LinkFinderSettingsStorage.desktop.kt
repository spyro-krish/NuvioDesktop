package com.nuvio.app.features.linkfinder.app

import com.nuvio.app.core.storage.DesktopStorage
import com.nuvio.app.core.storage.ProfileScopedKey

internal actual object LinkFinderSettingsStorage {
    private val store = DesktopStorage.store("nuviolf_link_finder_settings")
    private val cacheStore = DesktopStorage.store("nuviolf_link_finder_cache")

    actual fun loadPayload(): String? =
        store.getString(ProfileScopedKey.of("link_finder_settings"))

    actual fun savePayload(payload: String) {
        store.putString(ProfileScopedKey.of("link_finder_settings"), payload)
    }

    actual fun loadCachePayload(): String? =
        cacheStore.getString(ProfileScopedKey.of("best_links_cache"))

    actual fun saveCachePayload(payload: String) {
        cacheStore.putString(ProfileScopedKey.of("best_links_cache"), payload)
    }
}
