package com.nuvio.app.features.linkfinder.app

import com.nuvio.app.core.storage.DesktopStorage
import com.nuvio.app.core.storage.ProfileScopedKey

internal actual object LinkFinderSettingsStorage {
    private val store = DesktopStorage.store("nuviolf_link_finder_settings")

    actual fun loadPayload(): String? =
        store.getString(ProfileScopedKey.of("link_finder_settings"))

    actual fun savePayload(payload: String) {
        store.putString(ProfileScopedKey.of("link_finder_settings"), payload)
    }
}
