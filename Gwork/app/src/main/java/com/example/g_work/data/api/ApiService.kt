package com.example.g_work.data.api

import com.example.g_work.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @POST("api/login")
    suspend fun login(@Body credentials: Map<String, String>): Response<LoginResponse>

    @POST("api/register")
    suspend fun register(@Body data: Map<String, String>): Response<LoginResponse>

    @GET("api/attendances")
    suspend fun getAttendances(): Response<List<Attendance>>

    @GET("api/leaves")
    suspend fun getLeaves(): Response<List<Leave>>

    @POST("api/logout")
    suspend fun logout(): Response<Unit>
}
