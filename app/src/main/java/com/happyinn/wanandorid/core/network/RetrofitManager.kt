package com.happyinn.wanandorid.core.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitManager {
    private const val BASEURL = "https://www.wanandroid.com/"

    val retrofit : Retrofit by lazy {
        Retrofit.Builder()
            //配置服务器地址
            .baseUrl(BASEURL)
            //增加Gson转换器
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
    }
    fun <T> createService(serviceClass : Class<T>) : T{
        return retrofit.create(serviceClass)
    }

}