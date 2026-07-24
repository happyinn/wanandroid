package com.happyinn.wanandorid.core.network

data class ResponseResult<T>(val data:T,val errorCode : Int , val errorMsg : String)
