package com.example.retrofit.ui.theme.network

import retrofit2.http.GET

interface RetrofitExampleApi {
    @GET("posts")
    suspend fun getPost():List<RetrofitExampleData>
}