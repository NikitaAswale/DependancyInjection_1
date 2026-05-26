package com.example.depedancyinjection_1

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(val apiService: APIService) {
    suspend fun getUsers(): List<UserDataClass> {
        return apiService.getUsers()
    }

    suspend fun getID(postId : Int): UserDataClass{
        return apiService.getID(postId)
    }
}