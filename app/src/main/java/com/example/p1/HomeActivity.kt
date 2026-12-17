package com.example.p1

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.campus.R

class HomeActivity : AppCompatActivity() {

    private lateinit var sp: SharedPreferences
    private lateinit var btnLogout: Button
    private lateinit var tvWelcome: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        sp = getSharedPreferences("LoginData", MODE_PRIVATE)
        val name = sp.getString("reg_name", "User")

        tvWelcome = findViewById(R.id.tvWelcome)
        btnLogout = findViewById(R.id.btnLogout)

        tvWelcome.text = if (!name.isNullOrEmpty()) "Welcome, $name!" else "Welcome Home"

        btnLogout.setOnClickListener {
            // Clear login status
            sp.edit().putBoolean("isLoggedIn", false).apply()

            // Navigate back to Login (MainActivity)
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}
