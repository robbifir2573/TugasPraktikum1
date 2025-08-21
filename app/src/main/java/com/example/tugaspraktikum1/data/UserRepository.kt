package com.example.tugaspraktikum.data

import android.R.attr.id

class UserRepository {
    private val users = mutableListOf<User>()

    fun register(user: User) {
        users.add(user)
    }

    fun login(username: String, password: String): User? {
        return users.find { it.username == username && it.password == password }
    }

    fun getAllUsers(): List<User> {
        return users
    }

    fun getUser ById(id: Int): User? {
        return users.find { it.id == id }
    }

    fun updateUser (updated:User  User) {
        val index = users.indexOfFirst { it.id == updatedUser .id }
        if (index != -1) {
            users[index] = updatedUser
        }
    }

    fun deleteUser (id: Int) {
        users.removeIf { it.id == id }
    }
}

annotation class UserRepository
annotation class UserRepository
