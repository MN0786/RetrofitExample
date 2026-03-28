package com.example.retrofit

import android.app.Application
import com.example.retrofit.ui.theme.data.RetrofitExampleAppContainer
import com.example.retrofit.ui.theme.data.RetrofitExampleDefaultAppContainer

class RetrofitApplication: Application() {


    lateinit var container : RetrofitExampleAppContainer
    override fun onCreate() {
        super.onCreate()
        container = RetrofitExampleDefaultAppContainer()
    }
}