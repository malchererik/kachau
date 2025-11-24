package com.example.kachau.model

import android.content.Context

object SessionManager {
    private const val PREF_NAME = "KachauSession"
    private const val KEY_IS_LOGGED = "is_logged"
    private const val KEY_USER_NAME = "user_name"
    private const val KEY_USER_EMAIL = "user_email"

    var usuarioLogado: User? = null

    fun init(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val isLogged = prefs.getBoolean(KEY_IS_LOGGED, false)
        if (isLogged) {
            val nome = prefs.getString(KEY_USER_NAME, "") ?: ""
            val email = prefs.getString(KEY_USER_EMAIL, "") ?: ""
            usuarioLogado = User(nome, email)
        }
    }

    fun login(context: Context, nome: String, email: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val editor = prefs.edit()
        editor.putBoolean(KEY_IS_LOGGED, true)
        editor.putString(KEY_USER_NAME, nome)
        editor.putString(KEY_USER_EMAIL, email)
        editor.apply()

        usuarioLogado = User(nome, email)
    }

    fun logout(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().clear().apply()
        usuarioLogado = null
    }
}

data class User(
    val nome: String,
    val email: String
)