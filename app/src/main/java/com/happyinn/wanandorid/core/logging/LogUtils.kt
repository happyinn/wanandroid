package com.happyinn.wanandorid.core.logging

import android.util.Log

//用于控制日志打印的细粒度
object LogUtils {
    private const val VERBOSE = 0;
    private const val DEBUG = 1;
    private const val INFO = 2;
    private const val WARN = 3;
    private const val ERROR = 4;

    //打印等级大于等于level以上的日志。
    private var level = 0;

    fun v(tag : String , msg : String){
        if(level <= VERBOSE)
            Log.v(tag,msg)
    }

    fun d(tag : String , msg : String){
        if(level <= DEBUG)
            Log.d(tag,msg)
    }

    fun i(tag : String , msg : String){
        if(level <= INFO)
            Log.i(tag,msg)
    }

    fun w(tag : String , msg : String){
        if(level <= WARN)
            Log.w(tag,msg)
    }

    fun e(tag : String , msg : String){
        if(level <= ERROR)
            Log.e(tag,msg)
    }

    fun e(tag : String , msg : String , e : Exception){
        if(level <= ERROR)
            Log.e(tag,msg,e)
    }
}