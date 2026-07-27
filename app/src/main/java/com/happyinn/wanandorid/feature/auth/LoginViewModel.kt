package com.happyinn.wanandorid.feature.auth

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.happyinn.wanandorid.WanAndroidApplication
import com.happyinn.wanandorid.core.logging.LogUtils
import com.happyinn.wanandorid.core.mmkv.MmkvManager
import com.happyinn.wanandorid.core.network.WanAndroidNetwork
import com.happyinn.wanandorid.core.ui.ToastManager
import com.happyinn.wanandorid.core.ui.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
    companion object{
        private const val TAG = "LoginViewModel"
        private const val CHECKED_KEY = "rememberLogin"
        private const val USERNAME_KEY = "username"
        private const val PASSWORD_KEY = "password"
    }
    private val _uiState = MutableStateFlow<UiState<Any>>(UiState.Content<Any>(null))
    val uiState : StateFlow<UiState<Any>> = _uiState

    private val _username  = MutableLiveData<String>()
    val username : LiveData<String> = _username

    private val _password  = MutableLiveData<String>()
    val password : LiveData<String> = _password

    private val _rememberLogin  = MutableLiveData<Boolean>()
    val rememberLogin : LiveData<Boolean> = _rememberLogin

    fun login(){
        //前置检查账号和密码是否符合规范，不符合则弹出提示框
        //将UiState变成成为Loading

        //调用网络api,获取结果
        viewModelScope.launch{
            _uiState.value = UiState.Loading
            val username = _username.value ?: ""
            val password = _password.value ?: ""
            if(username.isBlank() || password.isBlank()) {
                _uiState.value = UiState.Content<Any>(null)
                return@launch
            }

            try {
                val result = WanAndroidNetwork.login(username, password)
                if(result.errorCode == 0){
                    //跳转首页

                    //此处应该协程常量
                    MmkvManager.putString(USERNAME_KEY,username)
                    MmkvManager.putString(PASSWORD_KEY,password)
                    MmkvManager.putBoolean(CHECKED_KEY,_rememberLogin.value == true)
                }else{
                    //弹出登录失败提示框
                    ToastManager.show(WanAndroidApplication.context,result.errorMsg)
                }
            }catch (e : Exception){
                LogUtils.e(TAG , "网络异常：${e.message}",e)
                ToastManager.show(WanAndroidApplication.context,"网络异常：${e.message}")
            }finally {
                _uiState.value = UiState.Content<Any>(null)
            }
        }
        //判断结果，成功则跳转到首页，失败则弹出登录失败提示框
    }

    fun usernameChanged(input : String){
        _username.value = input
        //校验是否符合规则
    }

    fun passwordChanged(input : String){
        _password.value = input
        //校验是否符合规则
    }

    fun rememberLogin(checked: Boolean) {
        _rememberLogin.value = checked
    }

    fun initData() {
        if(MmkvManager.getBoolean(CHECKED_KEY)){
            _username.value = MmkvManager.getString(USERNAME_KEY)
            _password.value = MmkvManager.getString(PASSWORD_KEY)
            _rememberLogin.value = true
        }
    }

}