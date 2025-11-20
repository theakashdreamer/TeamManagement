package com.skysoftsolutions.teammanagementsystem

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import android.widget.ImageView
import androidx.core.content.ContextCompat
import com.skysoftsolutions.teammanagementsystem.dashBoard.DashboardActivity

class SplashActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)   // ⬅️ use splash layout

        window.statusBarColor = ContextCompat.getColor(this, R.color.status_bar_color)

        // Start logo animation
        val logo = findViewById<ImageView>(R.id.splashLogo)
        val anim = AnimationUtils.loadAnimation(this, R.anim.splash_logo_anim)
        logo.startAnimation(anim)

        setUi()
    }

    private fun setUi() {
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this@SplashActivity, DashboardActivity::class.java)
            startActivity(intent)
            finish()
        }, 2000) // 3 seconds
    }
}
