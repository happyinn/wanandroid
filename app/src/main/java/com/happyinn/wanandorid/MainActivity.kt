package com.happyinn.wanandorid

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationBarView
import com.happyinn.wanandorid.core.ui.MainPagerAdapter

class MainActivity : AppCompatActivity() , NavigationBarView.OnItemSelectedListener {
    private lateinit var viewPager2 : ViewPager2
    private lateinit var bottomNav : BottomNavigationView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //给viewPager2设置适配器
        viewPager2 = findViewById(R.id.viewPager2)
        val pagerAdapter = MainPagerAdapter(this)
        viewPager2.adapter = pagerAdapter


        //给viewPager2设置滑动监听(改变底部导航的图标)
        //TODO 这里会造成内存泄漏吗？
        viewPager2.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback(){
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                val menu = bottomNav.menu
                //防止越界
                if(menu.size() > position) {
                    menu.getItem(position).isChecked = true
                }
            }
        })

        bottomNav = findViewById(R.id.bottomNavigationView)
        //给导航设置点击item切换逻辑
        bottomNav.setOnItemSelectedListener(this)



    }

    //导航切换逻辑
    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when(item.itemId){
            R.id.menu_home -> {
                viewPager2.currentItem = 0
                return true
            }
            R.id.menu_tree -> {
                viewPager2.currentItem = 1
                return true
            }
            R.id.menu_project -> {
                viewPager2.currentItem = 2
                return true
            }
            R.id.menu_profile -> {
                viewPager2.currentItem = 3
                return true
            }
            else -> return false
        }
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}