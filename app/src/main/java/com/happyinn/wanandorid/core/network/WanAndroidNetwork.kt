package com.happyinn.wanandorid.core.network

object WanAndroidNetwork {
    private const val TAG = "WanAndroidNetwork"
    private val authService = RetrofitManager.createService(AuthService::class.java)

    fun logout() = authService.logout()


}