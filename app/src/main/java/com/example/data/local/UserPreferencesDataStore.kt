package com.example.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.DemoUserProfile
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "idea_unlock_prefs")

class UserPreferencesDataStore(private val context: Context) {

    private object Keys {
        val DARK_THEME = booleanPreferencesKey("dark_theme")
        val USER_NAME = stringPreferencesKey("demo_user_name")
        val USER_EMAIL = stringPreferencesKey("demo_user_email")
        val USER_BIO = stringPreferencesKey("demo_user_bio")
        val IS_SIGNED_IN = booleanPreferencesKey("demo_signed_in")
        val IS_ADMIN_UNLOCKED = booleanPreferencesKey("admin_unlocked")
    }

    val isDarkTheme: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[Keys.DARK_THEME] ?: true
    }

    val demoUserProfile: Flow<DemoUserProfile> = context.dataStore.data.map { prefs ->
        val signedIn = prefs[Keys.IS_SIGNED_IN] ?: true
        DemoUserProfile(
            name = prefs[Keys.USER_NAME] ?: "Aarav Mehta (Demo)",
            email = prefs[Keys.USER_EMAIL] ?: "founder.demo@ideaunlock.local",
            roleLabel = if (prefs[Keys.IS_ADMIN_UNLOCKED] == true) "Admin Demo Session" else "Explorer (Local Demo)",
            bio = prefs[Keys.USER_BIO] ?: "Exploring low-investment, AI-assisted, and high-growth startup opportunities.",
            isSignedIn = signedIn,
            isAdminUnlocked = prefs[Keys.IS_ADMIN_UNLOCKED] ?: false
        )
    }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.dataStore.edit { it[Keys.DARK_THEME] = enabled }
    }

    suspend fun updateDemoProfile(name: String, email: String, bio: String) {
        context.dataStore.edit { prefs ->
            prefs[Keys.USER_NAME] = name
            prefs[Keys.USER_EMAIL] = email
            prefs[Keys.USER_BIO] = bio
            prefs[Keys.IS_SIGNED_IN] = true
        }
    }

    suspend fun signOutDemo() {
        context.dataStore.edit { prefs ->
            prefs[Keys.IS_SIGNED_IN] = false
            prefs[Keys.IS_ADMIN_UNLOCKED] = false
        }
    }

    suspend fun signInDemo(name: String, email: String) {
        context.dataStore.edit { prefs ->
            prefs[Keys.USER_NAME] = name
            prefs[Keys.USER_EMAIL] = email
            prefs[Keys.IS_SIGNED_IN] = true
        }
    }

    suspend fun setAdminUnlocked(unlocked: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.IS_ADMIN_UNLOCKED] = unlocked
        }
    }
}
