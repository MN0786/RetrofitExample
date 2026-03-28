package com.example.retrofit.ui.theme.data

import com.example.retrofit.ui.theme.network.RetrofitExampleApi
import com.example.retrofit.ui.theme.network.RetrofitExampleData

interface RetrofitExampleRepository {
    suspend fun getPost(): List<RetrofitExampleData>
}

class NetworkRetrofitExampleRepository(
    private val retrofitExampleApi: RetrofitExampleApi
): RetrofitExampleRepository{
    override suspend fun getPost(): List<RetrofitExampleData> =
        retrofitExampleApi.getPost()

}