package com.example.retrofit.ui.theme.data

import com.example.retrofit.ui.theme.network.RetrofitExampleApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

interface RetrofitExampleAppContainer {

val retrofitExampleRepository: RetrofitExampleRepository

}
class RetrofitExampleDefaultAppContainer: RetrofitExampleAppContainer{
private val baseurl = "https://jsonplaceholder.typicode.com/"
    private val retrofit  = Retrofit.Builder()
        .baseUrl(baseurl)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val retrofitServices : RetrofitExampleApi  by lazy{
        retrofit.create(RetrofitExampleApi::class.java)
    }
    override val retrofitExampleRepository : RetrofitExampleRepository by lazy {
        NetworkRetrofitExampleRepository(retrofitServices)
    }

}