package com.happyinn.wanandorid.core.network

import retrofit2.http.GET

interface AuthService {

    //登录
    @GET("user/logout/json")
    fun logout() : ResponseResult<Any>

}