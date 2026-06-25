package com.example.proyectominex.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.proyectominex.model.User

class AuthViewModel : ViewModel() {

    private val users = mutableStateListOf<User>()

    init {
        users.add(
            User(
                username = "admin",
                password = "1234"
            )
        )
    }

    fun register(
        username: String,
        password: String
    ): Boolean {

        if (users.any { it.username == username }) {
            return false
        }

        users.add(
            User(
                username,
                password
            )
        )

        return true
    }

    fun login(
        username: String,
        password: String
    ): Boolean {

        return users.any {
            it.username == username &&
                    it.password == password
        }
    }
}