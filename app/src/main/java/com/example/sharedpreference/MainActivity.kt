package com.example.sharedpreference

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import com.example.campus.R

class MainActivity : AppCompatActivity() {
    private var ed1: EditText? = null
    private var ed2: EditText? = null
    private var btn1: Button? = null
    private var cnt: Int = 0

    private var sp: SharedPreferences? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize SharedPreferences
        sp = getSharedPreferences("LoginData", MODE_PRIVATE)

        // Retrieve stored login status
        val status = sp?.getBoolean("isLoggedIn", false) ?: false

        // If already logged in, navigate to HomeActivity
        if (status) {
            val i = Intent(this@MainActivity, HomeActivity::class.java)
            startActivity(i)
            finish()
            return
        }

        ed1 = findViewById(R.id.ed1)
        ed2 = findViewById(R.id.ed2)
        btn1 = findViewById(R.id.btn1)

        btn1?.setOnClickListener {
            val user = ed1?.text.toString().trim()
            val pass = ed2?.text.toString().trim()

            if (user == "admin" && pass == "admin") {
                // Store login status
                sp?.edit {
                    putBoolean("isLoggedIn", true)
                }

                Toast.makeText(
                    applicationContext,
                    "Welcome",
                    Toast.LENGTH_LONG
                ).show()

                // Navigate to HomeActivity
                val i = Intent(
                    this@MainActivity,
                    HomeActivity::class.java
                )
                startActivity(i)
                finish()
            } else {
                cnt++

                if (cnt >= 3) {
                    Toast.makeText(
                        applicationContext,
                        "All attempts completed",
                        Toast.LENGTH_LONG
                    ).show()

                    btn1?.isEnabled = false
                } else {
                    Toast.makeText(
                        applicationContext,
                        "Invalid Username or Password. Attempts left: ${3 - cnt}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}
