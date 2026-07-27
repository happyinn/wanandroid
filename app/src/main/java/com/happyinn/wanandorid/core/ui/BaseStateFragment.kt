package com.happyinn.wanandorid.core.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.happyinn.wanandorid.R
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

abstract class BaseStateFragment<T> : Fragment() {
    // 四态视图容器
    private var viewLoading: View? = null
    private var contentContainer: ViewGroup? = null
    private var viewEmpty: View? = null
    private var viewError: View? = null

    // 错误页控件
    private var tvErrorMsg: TextView? = null
    private var btnRetry: Button? = null

    // 子类提供页面数据流
    protected abstract val uiStateFlow: StateFlow<UiState<T>>

    // 子类返回当前Fragment业务布局ID
    protected abstract fun getLayoutResId(): Int

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // 1. 加载通用四态根布局
        val rootView = inflater.inflate(R.layout.base_state_root, container, false)
        // 2. 绑定加载/空/错误/内容容器
        bindStateViews(rootView)
        // 3. 填充子类自己的业务布局到content容器
        inflater.inflate(getLayoutResId(), contentContainer, true)
        // 4. 初始化重试按钮点击
        initRetryBtn()
        return rootView
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // 5. 监听UI状态流，渲染页面状态
        observeUiState()
    }

    // 绑定四态布局内控件
    private fun bindStateViews(root: View) {
        viewLoading = root.findViewById(R.id.view_state_loading)
        contentContainer = root.findViewById(R.id.view_state_content_container)
        viewEmpty = root.findViewById(R.id.view_state_empty)
        viewError = root.findViewById(R.id.view_state_error)

        tvErrorMsg = viewError?.findViewById(R.id.tv_error_msg)
        btnRetry = viewError?.findViewById(R.id.btn_retry)
    }

    // 重试按钮监听，回调给子类实现
    private fun initRetryBtn() {
        btnRetry?.setOnClickListener { onRetryClick() }
    }

    // 生命周期安全收集StateFlow（使用viewLifecycleOwner）
    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                uiStateFlow.collect { uiState ->
                    renderUiState(uiState)
                }
            }
        }
    }

    // 统一渲染页面四态：Loading / Content / Empty / Error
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

    // ========== 子类必须实现抽象方法 ==========
    /** 渲染业务数据，填充页面控件 */
    protected abstract fun bindContentData(data: T?)

    /** 错误页点击重试，重新请求接口 */
    protected abstract fun onRetryClick()

    // 销毁清空引用，避免内存泄漏
    override fun onDestroyView() {
        super.onDestroyView()
        viewLoading = null
        contentContainer = null
        viewEmpty = null
        viewError = null
        tvErrorMsg = null
        btnRetry = null
    }
}