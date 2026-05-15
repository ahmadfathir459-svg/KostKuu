package com.kostku.app.util

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "kostku_session")

@Singleton
class SessionManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    companion object {
        val KEY_TOKEN = stringPreferencesKey("token")
        val KEY_REFRESH_TOKEN = stringPreferencesKey("refresh_token")
        val KEY_USER_ID = stringPreferencesKey("user_id")
        val KEY_USER_NAME = stringPreferencesKey("user_name")
        val KEY_USER_EMAIL = stringPreferencesKey("user_email")
        val KEY_USER_ROLE = stringPreferencesKey("user_role")   // pencari / pemilik
        val KEY_USER_AVATAR = stringPreferencesKey("user_avatar")
    }

    val tokenFlow: Flow<String?> = context.dataStore.data.map { it[KEY_TOKEN] }
    val roleFlow: Flow<String?> = context.dataStore.data.map { it[KEY_USER_ROLE] }

    fun getToken(): String? = runBlocking {
        context.dataStore.data.firstOrNull()?.get(KEY_TOKEN)
    }

    fun getRole(): String? = runBlocking {
        context.dataStore.data.firstOrNull()?.get(KEY_USER_ROLE)
    }

    fun getUserId(): String? = runBlocking {
        context.dataStore.data.firstOrNull()?.get(KEY_USER_ID)
    }

    fun getUserName(): String? = runBlocking {
        context.dataStore.data.firstOrNull()?.get(KEY_USER_NAME)
    }

    fun getUserEmail(): String? = runBlocking {
        context.dataStore.data.firstOrNull()?.get(KEY_USER_EMAIL)
    }

    fun isLoggedIn(): Boolean = getToken() != null

    suspend fun saveSession(
        token: String,
        refreshToken: String,
        userId: String,
        userName: String,
        userEmail: String,
        userRole: String,
        userAvatar: String? = null
    ) {
        context.dataStore.edit { prefs ->
            prefs[KEY_TOKEN] = token
            prefs[KEY_REFRESH_TOKEN] = refreshToken
            prefs[KEY_USER_ID] = userId
            prefs[KEY_USER_NAME] = userName
            prefs[KEY_USER_EMAIL] = userEmail
            prefs[KEY_USER_ROLE] = userRole
            userAvatar?.let { prefs[KEY_USER_AVATAR] = it }
        }
    }

    suspend fun clearSession() {
        context.dataStore.edit { it.clear() }
    }
}
