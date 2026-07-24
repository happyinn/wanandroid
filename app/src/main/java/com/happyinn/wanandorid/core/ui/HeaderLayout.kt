package com.happyinn.wanandorid.core.ui

import android.content.Context
import android.util.AttributeSet
import android.view.Gravity
import android.view.View
import android.view.ViewGroup.LayoutParams.MATCH_PARENT
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.happyinn.wanandorid.R

/**
 * 此类本想写一个可以设置Header区域标题和Icon的布局代码去复用，但发现需要花比较长时间，故决定放弃。
 */
class HeaderLayout(
    context: Context,
    attrs: AttributeSet? = null,
) : LinearLayout(context, attrs) {
    private lateinit var headerLayout: LinearLayout
    private lateinit var titleView: TextView
    private lateinit var iconView: ImageView
    private lateinit var contentLayout: LinearLayout

    init {
        //确定方向
        orientation = VERTICAL
        initView()
        initAttrs(attrs)
    }

    private fun initView() {
        headerLayout = LinearLayout(context).apply {
            orientation = HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(8, 0, 8, 0)
        }
        //左侧标题
        titleView = TextView(context).apply {
            textSize = 18f
            gravity = Gravity.CENTER_VERTICAL
        }

        //右侧Icon
        iconView = ImageView(context)

        headerLayout.addView(
            titleView,
            LayoutParams(
                0, MATCH_PARENT, 1f
            )
        )
        headerLayout.addView(
            iconView,
            LayoutParams(40, 40)
        )

        //加入Header
        addView(
            headerLayout,
            LayoutParams(
                MATCH_PARENT,
                56
            )
        )

        contentLayout = LinearLayout(context).apply {
            orientation = VERTICAL
        }

        addView(
            contentLayout,
            LayoutParams(
                MATCH_PARENT,
                0,
                1f
            )
        )
    }

    private fun initAttrs(attrs: AttributeSet?) {
        //获取属性容器 TypedArray
        val typedArray = context.obtainStyledAttributes(attrs, R.styleable.CommonHeaderLayout)
        titleView.text = typedArray.getString(R.styleable.CommonHeaderLayout_headerTitle)
        //右侧图片
        val icon = typedArray.getDrawable(R.styleable.CommonHeaderLayout_rightIcon)
        //不为null再执行
        icon?.let{
            iconView.setImageDrawable(it)
        }
        typedArray.recycle()
    }

    /**
     * 实现xml布局中往Content区域添加控件
     */
    override fun addView(child: View?) {
        //如果调用addView方法的是headerLayout或contentLayout，则直接调用父类的方法，否则一律添加进contentLayout
        if(child == headerLayout || child == contentLayout){
            super.addView(child)
        }else{
            contentLayout.addView(child)
        }
    }

    //给Icon添加
    fun setIconOnClickListener(l : OnClickListener){
        iconView.setOnClickListener (l)
    }
}