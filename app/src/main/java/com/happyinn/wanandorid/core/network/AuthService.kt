package com.happyinn.wanandorid.core.network

import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthService {

    //退出登录
    @GET("user/logout/json")
    suspend fun logout() : ResponseResult<Any>

    //登录
    @POST("user/login")
    @FormUrlEncoded
    suspend fun login(
        @Field("username") username: String,
        @Field("password") password: String
    ) : ResponseResult<Any>
}