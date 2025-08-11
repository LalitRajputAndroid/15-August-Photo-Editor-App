package com.geniusapphub.genius.independencedayphotoeditor

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.WindowInsets
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import com.geniusapphub.genius.independencedayphotoeditor.databinding.ActivitySpashScreenBinding

class SpashScreenActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySpashScreenBinding

    @RequiresApi(Build.VERSION_CODES.R)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySpashScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        window.insetsController?.hide(WindowInsets.Type.statusBars())

//        binding.imageID.setBackgroundColor(Color.TRANSPARENT)
        binding.imageID.alpha = 0.8f

        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this@SpashScreenActivity, MainActivity::class.java))
            finish()
        }, 2000)
    }
}