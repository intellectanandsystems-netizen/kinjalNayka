package com.example.campus

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Display Splash Screen
        setContentView(R.layout.activity_splash)

        // Automatically open LoginActivity after 3 seconds
        Handler(Looper.getMainLooper()).postDelayed({

            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)

            // Close SplashActivity
            finish()

        }, 3000)
    }
}
