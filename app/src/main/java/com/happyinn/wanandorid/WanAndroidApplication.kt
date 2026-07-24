package com.happyinn.wanandorid

import android.annotation.SuppressLint
import android.app.Application
import android.content.Context
import com.happyinn.wanandorid.core.mmkv.MmkvManager

class WanAndroidApplication : Application() {
    companion object{
        //TODO 这样到底会不会导致内存泄漏？
        @SuppressLint("StaticFieldLeak")
        lateinit var context : Context
    }

    override fun onCreate() {
        super.onCreate()
        context = applicationContext
        MmkvManager.init()
    }

}