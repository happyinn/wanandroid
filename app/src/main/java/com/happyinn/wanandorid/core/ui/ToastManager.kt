package com.happyinn.wanandorid.core.ui

import android.content.Context
import android.widget.Toast

object ToastManager {


    fun show(
        context: Context,
        message: String
    ){

        Toast.makeText(
            context,
            message,
            Toast.LENGTH_SHORT
        ).show()

    }


}