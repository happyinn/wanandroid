package com.happyinn.wanandorid.core.ui

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.happyinn.wanandorid.feature.home.HomeFragment
import com.happyinn.wanandorid.feature.profile.ProfileFragment
import com.happyinn.wanandorid.feature.project.ProjectFragment
import com.happyinn.wanandorid.feature.tree.TreeFragment
import kotlinx.coroutines.flow.MutableStateFlow

/**
 * ViewPager2适配器
 */
class MainPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity){

    private val fragments = listOf<Fragment>(
        HomeFragment(MutableStateFlow<UiState<String>>(UiState.Loading)),
        TreeFragment(),
        ProjectFragment(),
        ProfileFragment()
    )

    override fun createFragment(position: Int): Fragment {
        return fragments[position]
    }

    override fun getItemCount(): Int {
        return fragments.size
    }
}