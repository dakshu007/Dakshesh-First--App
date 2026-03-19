package com.dakshesh.portfolio

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import com.dakshesh.portfolio.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        startAnimations()

        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        }, 2800)
    }

    private fun startAnimations() {
        val logoAnim = AnimationUtils.loadAnimation(this, R.anim.splash_logo_anim)
        val textAnim = AnimationUtils.loadAnimation(this, R.anim.splash_text_anim)
        val taglineAnim = AnimationUtils.loadAnimation(this, R.anim.splash_tagline_anim)

        binding.logoCard.startAnimation(logoAnim)
        binding.tvAppName.startAnimation(textAnim)
        binding.tvTagline.startAnimation(taglineAnim)
    }
}
