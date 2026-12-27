package com.glasscust

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(12, 10, 18)
        window.navigationBarColor = Color.rgb(12, 10, 18)

        val view = TextView(this).apply {
            text = "GlassCust\n\nNIGHT GLASS\n\nYour app store starts here."
            textSize = 25f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setBackgroundColor(Color.rgb(12, 10, 18))
        }

        setContentView(view)
    }
}
