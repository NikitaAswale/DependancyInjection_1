package com.example.depedancyinjection_1

import retrofit2.http.GET
import retrofit2.http.Path

interface APIService {

    @GET("users")
    suspend fun getUsers(): List<UserDataClass>


    @GET("users/{id}")
    suspend fun getID(
        @Path("id" ) postId: Int
    ): UserDataClass
}