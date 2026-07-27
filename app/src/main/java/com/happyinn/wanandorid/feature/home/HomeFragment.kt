package com.happyinn.wanandorid.feature.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.happyinn.wanandorid.R
import com.happyinn.wanandorid.core.ui.BaseStateFragment
import com.happyinn.wanandorid.core.ui.UiState
import kotlinx.coroutines.flow.StateFlow


class HomeFragment(override val uiStateFlow: StateFlow<UiState<String>>) : BaseStateFragment<String>() {

    override fun getLayoutResId(): Int {
        return R.layout.fragment_home
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
         return super.onCreateView(inflater, container, savedInstanceState)
    }

    override fun bindContentData(data: String?) {
        TODO("Not yet implemented")
    }


    override fun onRetryClick() {
        TODO("Not yet implemented")
    }
}