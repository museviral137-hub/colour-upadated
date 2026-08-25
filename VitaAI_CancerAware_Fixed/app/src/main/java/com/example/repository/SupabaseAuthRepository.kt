package com.example.repository

import android.util.Log
import com.example.model.AuthState
import com.example.model.User
import com.example.util.Resource
import com.example.util.SupabaseConfig
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

class SupabaseAuthRepository : BaseRepository(), AuthRepository {

    private val _authState = MutableStateFlow<AuthState>(AuthState.Unauthenticated)
    private val client = OkHttpClient()
    private var currentSessionToken: String? = null
    private var currentUserId: String? = null

    override fun getAuthState(): Flow<AuthState> = _authState.asStateFlow()

    override fun checkSession(): Flow<Resource<Boolean>> = safeApiCall {
        delay(800) // Simulate splash session check
        // In a real app, you would check if there's a stored session token
        // For now, we'll just check the in-memory state
        val isAuthenticated = _authState.value is AuthState.Authenticated
        Log.d("SupabaseAuth", "Session check: isAuthenticated=$isAuthenticated")
        isAuthenticated
    }

    override fun login(email: String, password: String): Flow<Resource<User>> = safeApiCall {
        try {
            Log.d("SupabaseAuth", "Attempting login with email: $email")

            // Call Supabase Auth API
            val requestBody = JSONObject().apply {
                put("email", email)
                put("password", password)
            }.toString().toRequestBody("application/json".toMediaType())

            val request = Request.Builder()
                .url("${SupabaseConfig.SUPABASE_URL}/auth/v1/token?grant_type=password")
                .header("apikey", SupabaseConfig.SUPABASE_ANON_KEY)
                .post(requestBody)
                .build()

            val response = client.newCall(request).execute()

            if (!response.isSuccessful) {
                val errorBody = response.body?.string()
                Log.e("SupabaseAuth", "Login failed: ${response.code} $errorBody")
                throw Exception("Login failed: ${response.code} ${response.message}")
            }

            val responseJson = JSONObject(response.body?.string() ?: "{}")
            val accessToken = responseJson.optString("access_token", "")
            val userId = responseJson.optJSONObject("user")?.optString("id", "") ?: ""

            if (accessToken.isEmpty() || userId.isEmpty()) {
                throw Exception("Invalid response from Supabase: missing access token or user ID")
            }

            currentSessionToken = accessToken
            currentUserId = userId

            Log.d("SupabaseAuth", "Login successful for user: $userId")

            // Load user profile
            val user = loadUserProfile(userId, accessToken)
            _authState.value = AuthState.Authenticated(user)
            user
        } catch (e: Exception) {
            Log.e("SupabaseAuth", "Login error", e)
            throw e
        }
    }

    override fun register(
        name: String,
        email: String,
        password: String,
        gender: String,
        age: Int,
        heightCm: Double,
        weightLb: Double,
        primaryGoal: String
    ): Flow<Resource<User>> = safeApiCall {
        try {
            Log.d("SupabaseAuth", "Attempting registration with email: $email")

            // Call Supabase Auth API to sign up
            val requestBody = JSONObject().apply {
                put("email", email)
                put("password", password)
            }.toString().toRequestBody("application/json".toMediaType())

            val request = Request.Builder()
                .url("${SupabaseConfig.SUPABASE_URL}/auth/v1/signup")
                .header("apikey", SupabaseConfig.SUPABASE_ANON_KEY)
                .post(requestBody)
                .build()

            val response = client.newCall(request).execute()

            if (!response.isSuccessful) {
                val errorBody = response.body?.string()
                Log.e("SupabaseAuth", "Registration failed: ${response.code} $errorBody")
                throw Exception("Registration failed: ${response.code} ${response.message}")
            }

            val responseJson = JSONObject(response.body?.string() ?: "{}")
            val userId = responseJson.optJSONObject("user")?.optString("id", "")
                ?: throw Exception("User ID not returned from Supabase")
            val accessToken = responseJson.optString("access_token", "")

            Log.d("SupabaseAuth", "Registration successful, user ID: $userId")

            // Create the user profile in the database
            val newUser = User(
                id = userId,
                name = name.ifBlank { "User" },
                email = email,
                age = age,
                heightCm = heightCm,
                weightLb = weightLb,
                gender = gender,
                primaryGoal = primaryGoal,
                isGuest = false
            )

            // Insert profile into Supabase
            try {
                if (accessToken.isNotEmpty()) {
                    createUserProfile(newUser, accessToken)
                    Log.d("SupabaseAuth", "Profile created successfully")
                }
            } catch (e: Exception) {
                Log.e("SupabaseAuth", "Failed to create profile, but auth succeeded", e)
                // Continue even if profile creation fails
            }

            currentSessionToken = accessToken
            currentUserId = userId
            _authState.value = AuthState.Authenticated(newUser)
            newUser
        } catch (e: Exception) {
            Log.e("SupabaseAuth", "Registration error", e)
            throw e
        }
    }

    override fun forgotPassword(email: String): Flow<Resource<String>> = safeApiCall {
        try {
            if (!email.contains("@")) {
                throw IllegalArgumentException("Please enter a valid email address.")
            }

            Log.d("SupabaseAuth", "Attempting password reset for email: $email")

            val requestBody = JSONObject().apply {
                put("email", email)
            }.toString().toRequestBody("application/json".toMediaType())

            val request = Request.Builder()
                .url("${SupabaseConfig.SUPABASE_URL}/auth/v1/recover")
                .header("apikey", SupabaseConfig.SUPABASE_ANON_KEY)
                .post(requestBody)
                .build()

            val response = client.newCall(request).execute()

            if (!response.isSuccessful) {
                throw Exception("Password reset failed: ${response.code}")
            }

            Log.d("SupabaseAuth", "Password reset email sent")
            "A password reset link has been sent to $email"
        } catch (e: Exception) {
            Log.e("SupabaseAuth", "Password reset error", e)
            throw e
        }
    }

    override fun logout(): Flow<Resource<Unit>> = safeApiCall {
        try {
            Log.d("SupabaseAuth", "Attempting logout")
            currentSessionToken = null
            currentUserId = null
            _authState.value = AuthState.Unauthenticated
            Log.d("SupabaseAuth", "Logout successful")
        } catch (e: Exception) {
            Log.e("SupabaseAuth", "Logout error", e)
            throw e
        }
    }

    override fun loginWithGoogle(): Flow<Resource<User>> = safeApiCall {
        throw UnsupportedOperationException("Google authentication requires additional Supabase OAuth configuration")
    }

    override fun loginWithApple(): Flow<Resource<User>> = safeApiCall {
        throw UnsupportedOperationException("Apple authentication requires additional Supabase OAuth configuration")
    }

    override fun loginAsGuest(): Flow<Resource<User>> = safeApiCall {
        delay(800)
        val guestUser = User(
            id = "guest_${System.currentTimeMillis()}",
            name = "Guest User",
            email = "guest@ainutrition.app",
            isGuest = true
        )
        _authState.value = AuthState.Authenticated(guestUser)
        guestUser
    }

    /**
     * Load user profile from Supabase profiles table
     */
    private suspend fun loadUserProfile(userId: String, token: String): User {
        return try {
            Log.d("SupabaseAuth", "Loading profile for user: $userId")
            
            val request = Request.Builder()
                .url("${SupabaseConfig.SUPABASE_URL}/rest/v1/${SupabaseConfig.Tables.PROFILES}?${SupabaseConfig.Columns.USER_ID}=eq.$userId")
                .header("Authorization", "Bearer $token")
                .header("apikey", SupabaseConfig.SUPABASE_ANON_KEY)
                .build()

            val response = client.newCall(request).execute()

            if (!response.isSuccessful) {
                Log.w("SupabaseAuth", "Failed to load profile: ${response.code}")
                // Return basic user without profile data
                return User(
                    id = userId,
                    name = "User",
                    email = "",
                    isGuest = false
                )
            }

            val responseBody = response.body?.string() ?: "[]"
            val profileArray = org.json.JSONArray(responseBody)

            if (profileArray.length() == 0) {
                Log.w("SupabaseAuth", "No profile found for user: $userId")
                // Profile doesn't exist yet - create basic user
                return User(
                    id = userId,
                    name = "User",
                    email = "",
                    isGuest = false
                )
            }

            val profileJson = profileArray.getJSONObject(0)
            profileJsonToUser(profileJson)
        } catch (e: Exception) {
            Log.e("SupabaseAuth", "Error loading profile", e)
            // Return basic user on error
            User(
                id = userId,
                name = "User",
                email = "",
                isGuest = false
            )
        }
    }

    /**
     * Create user profile in Supabase
     */
    private suspend fun createUserProfile(user: User, token: String) {
        try {
            Log.d("SupabaseAuth", "Creating profile for user: ${user.id}")

            val profileJson = JSONObject().apply {
                put(SupabaseConfig.Columns.USER_ID, user.id)
                put(SupabaseConfig.Columns.NAME, user.name)
                put(SupabaseConfig.Columns.EMAIL, user.email)
                put(SupabaseConfig.Columns.AGE, user.age)
                put(SupabaseConfig.Columns.GENDER, user.gender)
                put(SupabaseConfig.Columns.HEIGHT_CM, user.heightCm)
                put(SupabaseConfig.Columns.WEIGHT_LB, user.weightLb)
                put(SupabaseConfig.Columns.PRIMARY_GOAL, user.primaryGoal)
            }

            val requestBody = profileJson.toString().toRequestBody("application/json".toMediaType())

            val request = Request.Builder()
                .url("${SupabaseConfig.SUPABASE_URL}/rest/v1/${SupabaseConfig.Tables.PROFILES}")
                .header("Authorization", "Bearer $token")
                .header("apikey", SupabaseConfig.SUPABASE_ANON_KEY)
                .post(requestBody)
                .build()

            val response = client.newCall(request).execute()

            if (!response.isSuccessful) {
                throw Exception("Failed to create profile: ${response.code} ${response.message}")
            }

            Log.d("SupabaseAuth", "Profile created successfully")
        } catch (e: Exception) {
            Log.e("SupabaseAuth", "Error creating profile", e)
            throw e
        }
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
}

