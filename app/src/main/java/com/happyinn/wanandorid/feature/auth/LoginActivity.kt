package com.happyinn.wanandorid.feature.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.activity.viewModels
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import com.happyinn.wanandorid.MainActivity
import com.happyinn.wanandorid.R
import com.happyinn.wanandorid.core.ui.BaseStateActivity
import com.happyinn.wanandorid.core.ui.UiState
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.jvm.java

class LoginActivity : BaseStateActivity<Any>() {

    private val loginViewModel : LoginViewModel by viewModels()

    private lateinit var usernameEditText : EditText
    private lateinit var passwordEditText: EditText
    private lateinit var loginBtn : Button
    private lateinit var rememberCheckBox : CheckBox

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        usernameEditText = findViewById(R.id.username_input)
        passwordEditText = findViewById(R.id.password_input)
        loginBtn = findViewById(R.id.loginButton)
        rememberCheckBox = findViewById(R.id.rememberLogin_checkBox)

        loginViewModel.initData()
        usernameEditText.setText(loginViewModel.username.value)
        passwordEditText.setText(loginViewModel.password.value)
        rememberCheckBox.isChecked = loginViewModel.rememberLogin.value ?: false

        loginBtn.setOnClickListener {
            loginViewModel.login()
        }

        usernameEditText.addTextChangedListener{ editable ->
            val input = editable.toString()
            loginViewModel.usernameChanged(input)
        }

        passwordEditText.addTextChangedListener { editable ->
            val input = editable.toString()
            loginViewModel.passwordChanged(input)
        }

        rememberCheckBox.setOnCheckedChangeListener {
            _, isChecked ->
            loginViewModel.rememberLogin(isChecked)
        }

        lifecycleScope.launch {
            uiStateFlow.collect { uiState ->
                if (uiState == UiState.Navigation) {
                    startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                }
            }
        }
    }

    override val uiStateFlow: StateFlow<UiState<Any>>
        get() = loginViewModel.uiState

    override fun bindContentData(data: Any?) {
        loginViewModel.initData()
    }

    override fun onRetryClick() {
    }
}