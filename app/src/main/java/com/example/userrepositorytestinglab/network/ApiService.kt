package com.testing.userrepositorylab.network

import com.testing.userrepositorylab.model.User
import retrofit2.http.GET

interface ApiService {

    @GET("users")
    suspend fun getUsers(): List<User>
}