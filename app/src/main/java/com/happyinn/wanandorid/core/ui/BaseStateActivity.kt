package com.happyinn.wanandorid.core.ui

import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.happyinn.wanandorid.R
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

abstract class BaseStateActivity<T> : AppCompatActivity() {
    // 四层状态View
    private var viewLoading: View? = null
    private var contentContainer: ViewGroup? = null
    private var viewEmpty: View? = null
    private var viewError: View? = null

    // 错误页控件
    private var tvErrorMsg: TextView? = null
    private var btnRetry: Button? = null

    // 子类传入的状态流
    protected abstract val uiStateFlow: StateFlow<UiState<T>>

    override fun setContentView(layoutResID: Int) {
        // 1. 加载通用四态根布局
        super.setContentView(R.layout.base_state_root)
        // 2. 绑定全局状态View
        bindStateViews()
        // 3. 将业务页面布局填充到content容器中
        layoutInflater.inflate(layoutResID, contentContainer, true)
        // 4. 初始化重试按钮监听
        initRetryBtn()
        // 5. 开启状态流监听
        observeUiState()
    }

    // 绑定通用布局里的四层状态View
    private fun bindStateViews() {
        viewLoading = findViewById(R.id.view_state_loading)
        contentContainer = findViewById(R.id.view_state_content_container)
        viewEmpty = findViewById(R.id.view_state_empty)
        viewError = findViewById(R.id.view_state_error)

        tvErrorMsg = viewError?.findViewById(R.id.tv_error_msg)
        btnRetry = viewError?.findViewById(R.id.btn_retry)
    }

    // 重试按钮点击，交给子类实现重试逻辑
    private fun initRetryBtn() {
        btnRetry?.setOnClickListener { onRetryClick() }
    }

    // 生命周期安全监听UiState
    private fun observeUiState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                uiStateFlow.collect { uiState ->
                    renderUiState(uiState)
                }
            }
        }
    }

    // 【核心通用转换逻辑：UiState -> View显隐】
    // 所有页面共用一套切换规则，统一管控
    private fun renderUiState(uiState: UiState<T>) {
        // 全部先隐藏
        viewLoading?.visibility = View.GONE
        contentContainer?.visibility = View.GONE
        viewEmpty?.visibility = View.GONE
        viewError?.visibility = View.GONE

        when (uiState) {
            is UiState.Loading -> {
                viewLoading?.visibility = View.VISIBLE
            }
            is UiState.Content -> {
                contentContainer?.visibility = View.VISIBLE
                // 子类实现：把data绑定到业务控件
                bindContentData(uiState.data)
            }
            is UiState.Empty -> {
                viewEmpty?.visibility = View.VISIBLE
            }
            is UiState.Error -> {
                viewError?.visibility = View.VISIBLE
                tvErrorMsg?.text = uiState.message
            }
            is UiState.Navigation -> {

            }
        }
    }

    // ========== 抽象方法，子类必须实现 ==========
    /** 业务数据绑定，仅处理自己页面的列表/控件赋值 */
    protected abstract fun bindContentData(data: T?)

    /** 错误页点击重试，子类实现重新请求接口逻辑 */
    protected abstract fun onRetryClick()
}