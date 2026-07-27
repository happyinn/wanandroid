package com.happyinn.wanandorid.core.network

import android.content.Intent
import android.util.Log
import androidx.core.content.ContextCompat.startActivity
import com.happyinn.wanandorid.WanAndroidApplication
import com.happyinn.wanandorid.core.logging.LogUtils
import com.happyinn.wanandorid.core.mmkv.MmkvManager
import com.happyinn.wanandorid.feature.auth.LoginActivity
import okhttp3.Interceptor
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import okio.Buffer
import kotlin.apply
object InterceptorManager {

    val logInterceptor: Interceptor by lazy { LogInterceptor() }

    val cookieInterceptor : Interceptor by lazy { CookieInterceptor() }

    //日志拦截器
    private class LogInterceptor : Interceptor {

        private val TAG = "LogInterceptor"

        private val enableLog = true

        override fun intercept(chain: Interceptor.Chain): Response {
            val originRequest = chain.request()
            //打印请求日志
            if (enableLog)
                printRequestLog(originRequest)

            val response = try {
                chain.proceed(originRequest)
            } catch (e: Exception) {
                LogUtils.e(TAG, "网络请求异常： ${e.message}", e)
                throw e
            }

            //打印响应日志
            if (enableLog)
                return printResponseLog(response)

            return response
        }

        private fun printRequestLog(request: Request) {
            val requestBody = request.body

            val sb: StringBuilder =
                StringBuilder().apply {
                    StringBuilder("------------- 发送请求 ---------------\n")
                    append("Method: ${request.method}\n")
                    append("Url: ${request.url}\n")
                    append("Headers: ${request.headers}\n")
                    if (requestBody != null) {
                        val buffer = Buffer()
                        requestBody.writeTo(buffer)
                        var bodyText = buffer.clone().readUtf8()
                        // 过滤敏感密码字段
                        bodyText = bodyText.replace(
                            Regex(
                                "\"password\"\\s*:\\s*\"(.*?)\"",
                                RegexOption.IGNORE_CASE
                            ), "\"password\":\"***\""
                        )
                        append("RequestBody: $bodyText")
                        //TODO 此处可以加上非json数据不打印的逻辑，防止过于庞大
                    } else {
                        append("RequestBody: 无请求体")
                    }
                    append("------------- 发送请求 ---------------\n")
                }
            Log.d(TAG, sb.toString())
        }

        private fun printResponseLog(response: Response): Response {

            val sb: StringBuilder =
                StringBuilder().apply {
                    StringBuilder("------------- 接收响应 ---------------\n")
                    append("Code: ${response.code}\n")
                    append("Headers: ${response.headers}\n")
                    val responseBody = response.body
                    if (responseBody != null) {
                        val source = responseBody.source()
                        source.request(Long.MAX_VALUE)
                        val buffer = source.buffer
                        var responseText = buffer.clone().readUtf8()
                        // 过滤敏感密码字段
                        responseText = responseText.replace(
                            Regex(
                                "\"password\"\\s*:\\s*\"(.*?)\"",
                                RegexOption.IGNORE_CASE
                            ), "\"password\":\"***\""
                        )
                        append("ResponseBody: $responseText")
                        //TODO 此处可以加上非json数据不打印的逻辑，防止过于庞大
                    } else {
                        append("ResponseBody: 无响应体")
                    }
                }
            LogUtils.d(TAG, sb.toString())
            return response
        }

    }

    //登录时判断有无cookie，发请求时，有无cookie
    private class CookieInterceptor : Interceptor {

        private val TAG = "CookieInterceptor"

        override fun intercept(chain: Interceptor.Chain): Response {
            val originRequest = chain.request();
            val isLoginRequest =
                originRequest.url.toString() == "https://www.wanandroid.com/user/login"
            //若不是登录请求且没有cookie，则跳转到登录页面
            if (!isLoginRequest and !MmkvManager.hasCookie()) {

                //TODO跳转到登录页的逻辑需要补充进UI层

                //拦截请求
                return Response.Builder()
                    .request(originRequest)
                    .protocol(Protocol.HTTP_1_1)
                    .code(401)
                    .message("未登录，请求拦截")
                    .build()
            }

            //正常发请求
            val response : Response= try {
                chain.proceed(originRequest)
            } catch (e: Exception) {
                LogUtils.e(TAG, "网络请求异常： ${e.message}", e)
                //网络异常构造一个异常响应返回
                Response.Builder()
                    .request(originRequest)
                    .protocol(Protocol.HTTP_1_1)
                    .code(-1)
                    .message("网络异常")
                    .build()
            }

            //如果请求时登录请求，则存放cookie
            if(isLoginRequest){
                //此处cookie的值存放的是账号和密码，不需要存入。
                MmkvManager.putCookie()

                //获取cookie的代码
                val cookieList = response.headers("Set-Cookie")
                if(cookieList.isNotEmpty()){
                    //TODO 这里处理cookie，具体可不实现，不影响功能
                    val fullCookie = cookieList.joinToString(";")
                }
            }

            return response
        }

    }
}