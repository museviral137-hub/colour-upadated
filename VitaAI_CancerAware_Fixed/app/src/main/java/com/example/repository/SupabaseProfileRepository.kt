package com.example.repository

import android.util.Log
import com.example.model.User
import com.example.util.Resource
import com.example.util.SupabaseConfig
import kotlinx.coroutines.flow.Flow
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

class SupabaseProfileRepository(
    private val authToken: suspend () -> String?
) : BaseRepository(), ProfileRepository {

    private val client = OkHttpClient()

    override fun getUserProfile(): Flow<Resource<User>> = safeApiCall {
        val token = authToken()
            ?: throw IllegalStateException("No authentication token available")

        val url = "${SupabaseConfig.SUPABASE_URL}/rest/v1/${SupabaseConfig.Tables.PROFILES}"
        val request = Request.Builder()
            .url(url)
            .header("Authorization", "Bearer $token")
            .header("apikey", SupabaseConfig.SUPABASE_ANON_KEY)
            .header("Content-Type", "application/json")
            .build()

        val response = client.newCall(request).execute()

        if (!response.isSuccessful) {
            throw Exception("Failed to fetch profile: ${response.code} ${response.message}")
        }

        val responseBody = response.body?.string()
            ?: throw Exception("Empty response body")

        val profiles = org.json.JSONArray(responseBody)
        if (profiles.length() == 0) {
            throw Exception("No profile found for current user")
        }

        val profileJson = profiles.getJSONObject(0)
        profileJsonToUser(profileJson)
    }

    override fun updateProfile(user: User): Flow<Resource<User>> = safeApiCall {
        val token = authToken()
            ?: throw IllegalStateException("No authentication token available")

        val url = "${SupabaseConfig.SUPABASE_URL}/rest/v1/${SupabaseConfig.Tables.PROFILES}?${SupabaseConfig.Columns.USER_ID}=eq.${user.id}"

        val profileJson = JSONObject().apply {
            put(SupabaseConfig.Columns.NAME, user.name)
            put(SupabaseConfig.Columns.EMAIL, user.email)
            put(SupabaseConfig.Columns.AGE, user.age)
            put(SupabaseConfig.Columns.GENDER, user.gender)
            put(SupabaseConfig.Columns.HEIGHT_CM, user.heightCm)
            put(SupabaseConfig.Columns.WEIGHT_LB, user.weightLb)
            put(SupabaseConfig.Columns.PRIMARY_GOAL, user.primaryGoal)
            put(SupabaseConfig.Columns.UPDATED_AT, getCurrentTimestamp())
        }

        val requestBody = profileJson.toString().toRequestBody("application/json".toMediaType())

        val request = Request.Builder()
            .url(url)
            .patch(requestBody)
            .header("Authorization", "Bearer $token")
            .header("apikey", SupabaseConfig.SUPABASE_ANON_KEY)
            .header("Content-Type", "application/json")
            .build()

        val response = client.newCall(request).execute()

        if (!response.isSuccessful) {
            throw Exception("Failed to update profile: ${response.code} ${response.message}")
        }

        user
    }

    private fun profileJsonToUser(json: JSONObject): User {
        return User(
            id = json.getString(SupabaseConfig.Columns.USER_ID),
            name = json.optString(SupabaseConfig.Columns.NAME, ""),
            email = json.optString(SupabaseConfig.Columns.EMAIL, ""),
            age = json.optInt(SupabaseConfig.Columns.AGE, 0),
            gender = json.optString(SupabaseConfig.Columns.GENDER, ""),
            heightCm = json.optDouble(SupabaseConfig.Columns.HEIGHT_CM, 0.0),
            weightLb = json.optDouble(SupabaseConfig.Columns.WEIGHT_LB, 0.0),
            primaryGoal = json.optString(SupabaseConfig.Columns.PRIMARY_GOAL, ""),
            isGuest = false
        )
    }

    private fun getCurrentTimestamp(): String {
        return java.time.Instant.now().toString()
    }
}
