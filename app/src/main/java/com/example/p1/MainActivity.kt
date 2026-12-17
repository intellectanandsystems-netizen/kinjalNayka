package com.example.p1

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.campus.R

class MainActivity : AppCompatActivity() {

    private lateinit var ed1: EditText
    private lateinit var ed2: EditText
    private lateinit var btn1: Button
    private lateinit var btnRegisterNav: Button
    private var cnt = 0

    private lateinit var sp: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize SharedPreferences
        sp = getSharedPreferences("LoginData", MODE_PRIVATE)

        // Retrieve stored login status
        val status = sp.getBoolean("isLoggedIn", false)

        // If already logged in, navigate to HomeActivity
        if (status) {
            val i = Intent(this, HomeActivity::class.java)
            startActivity(i)
            finish()
            return
        }

        ed1 = findViewById(R.id.ed1)
        ed2 = findViewById(R.id.ed2)
        btn1 = findViewById(R.id.btn1)
        btnRegisterNav = findViewById(R.id.btnRegisterNav)

        btn1.setOnClickListener {
            val user = ed1.text.toString().trim()
            val pass = ed2.text.toString()

            val regEmail = sp.getString("reg_email", "")
            val regName = sp.getString("reg_name", "")
            val regPassword = sp.getString("reg_password", "")

            val isValidAdmin = (user == "admin" && pass == "admin")
            val isValidRegisteredUser = (user.isNotEmpty() && pass.isNotEmpty() &&
                    (user == regEmail || user == regName) && pass == regPassword)

            if (isValidAdmin || isValidRegisteredUser) {
                // Store login status
                sp.edit().putBoolean("isLoggedIn", true).apply()

                Toast.makeText(applicationContext, "Welcome", Toast.LENGTH_LONG).show()

                // Navigate to HomeActivity
                val i = Intent(this, HomeActivity::class.java)
                startActivity(i)
                finish()
            } else {
                cnt++

                if (cnt >= 3) {
                    Toast.makeText(applicationContext, "All attempts completed", Toast.LENGTH_LONG).show()
                    btn1.isEnabled = false
                } else {
                    Toast.makeText(
                        applicationContext,
                        "Invalid Username or Password. Attempts left: ${3 - cnt}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }

        btnRegisterNav.setOnClickListener {
            val intent = Intent(this, RegistrationActivity::class.java)
            startActivity(intent)
        }
    }
}
