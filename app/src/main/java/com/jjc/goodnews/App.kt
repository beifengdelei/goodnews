package com.jjc.goodnews

import android.annotation.SuppressLint
import android.app.Application
import android.content.Context
import com.jjc.goodnews.db.dao.AppDatabase
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class App :Application() {

    companion object{
        @SuppressLint("StaticFieldLeak")
        lateinit var context : Context
        lateinit var database: AppDatabase
        @SuppressLint("StaticFieldLeak")
        lateinit var instance: App
    }

    override fun onCreate() {
        super.onCreate()
        context = applicationContext
        database = AppDatabase.getInstance(context)
        instance = this
    }
}