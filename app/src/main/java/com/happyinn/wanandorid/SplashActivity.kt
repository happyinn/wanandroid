package com.happyinn.wanandorid

import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import com.happyinn.wanandorid.core.logging.LogUtils
import com.happyinn.wanandorid.core.mmkv.MmkvManager
import com.happyinn.wanandorid.feature.auth.LoginActivity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull


class SplashActivity : AppCompatActivity() {

    companion object {
        private const val INIT_TIMEOUT = 3000L
        private const val SPLASH_DISPLAY_DURATION_MS = 1200L
        private const val TAG = "SplashActivity"
    }

    private var isInitOver = false
    private var isCountOver = false

    override fun onCreate(savedInstanceState: Bundle?) {
        if (Build.VERSION.SDK_INT >= 31) {
            val splash = installSplashScreen()
            super.onCreate(savedInstanceState)
            splash.setKeepOnScreenCondition {
                //初始化完成且倒计时执行完成才退出
                !isInitOver || !isCountOver
            }
        } else {
            super.onCreate(savedInstanceState)
            //安卓12以下
            setContentView(R.layout.activity_splash)
        }

        lifecycleScope.launch {
            //TODO 次数存在卡死隐患？
            val initDeferred = async(Dispatchers.IO){
                appInit()
            }

            val countDeferred = async {
                delay(SPLASH_DISPLAY_DURATION_MS)
                isCountOver = true
            }
            withTimeoutOrNull(INIT_TIMEOUT){initDeferred.await()}
            countDeferred.await()
            routePage()
        }
    }

    private fun appInit() {
        try {
            //TODO 此处本地初始化逻辑可能包含其他
            MmkvManager.init()
            LogUtils.d(TAG, "本地初始化完成")
        } catch (e: Exception) {
            LogUtils.e(TAG, "初始化出错：${e.message}", e)
        } finally {
            isInitOver = true
        }
    }


    private fun routePage() {
        val target =  if(MmkvManager.hasCookie())
            MainActivity::class.java
        else
            LoginActivity::class.java

        startActivity(Intent(this, target))

        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}