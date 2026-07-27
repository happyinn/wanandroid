package com.happyinn.wanandorid.core.mmkv

import com.happyinn.wanandorid.WanAndroidApplication
import com.tencent.mmkv.MMKV

object MmkvManager {
    private lateinit var mmkv : MMKV
    private var isInit = false
    private const val COOKIE_KEY = "cookie"

    fun init() {
        //防止重复
        if(isInit){
            return
        }
        MMKV.initialize(WanAndroidApplication.context)
        mmkv = MMKV.defaultMMKV()
        isInit = true
    }


    //-------------- 获取数据-----------------
    fun getInt(key : String) = mmkv.getInt(key,0)

    fun getString(key: String) = mmkv.getString(key,null)

    fun getBoolean(key : String) = mmkv.getBoolean(key,false)

    //------------------存放数据-----------------
    fun putInt(key: String , value : Int) {
        mmkv.putInt(key,value)
    }

    fun putString(key: String , value : String){
        mmkv.putString(key,value)
    }
    fun putBoolean(key: String , value : Boolean){
        mmkv.putBoolean(key,value)
    }

    fun putCookie() {
        mmkv.putInt(COOKIE_KEY , 0)
    }

    //---------------------清楚存在的某个key-------------------
    fun remove(key : String) = mmkv.remove(key)

    //---------------------判断是否存在某个key-------------------
    //判断是否存在cookie
    fun hasCookie() = mmkv.contains(COOKIE_KEY)

    fun contains(key : String) = mmkv.contains(key)
}