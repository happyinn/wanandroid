package com.happyinn.wanandorid.core.network

object WanAndroidNetwork {
    private const val TAG = "WanAndroidNetwork"
    private val authService = RetrofitManager.createService(AuthService::class.java)

    suspend fun logout() = authService.logout()

    suspend fun login(username : String , password : String) = authService.login(username,password)
}