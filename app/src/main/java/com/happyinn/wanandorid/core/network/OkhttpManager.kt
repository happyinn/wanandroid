package com.happyinn.wanandorid.core.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import java.util.concurrent.TimeUnit

object OkhttpManager {

    private const val  CONNECT_TIMEOUT = 10L
    private const val READ_TIMEOUT = 10L
    private const val WRITE_TIMEOUT = 10L

    val client : OkHttpClient by lazy {

        //日志拦截器，打印请求、响应日志,此处注释掉，选择手写
/*
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
*/

        //创建Okhttp实例
        OkHttpClient.Builder()
            .connectTimeout(CONNECT_TIMEOUT, TimeUnit.SECONDS)
            .readTimeout(READ_TIMEOUT , TimeUnit.SECONDS)
            .writeTimeout(WRITE_TIMEOUT, TimeUnit.SECONDS)
            .addInterceptor  (InterceptorManager.cookieInterceptor)
            .addInterceptor(InterceptorManager.logInterceptor)
            .build()
    }
}