
package com.example.sharebite

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        // Find Buttons
        val btnDonate = findViewById<Button>(R.id.btnDonate)
        val btnExplore = findViewById<Button>(R.id.btnExplore)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        // Donate Food Button
        btnDonate.setOnClickListener {
            Toast.makeText(
                this,
                "Donate Food selected 💚",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Explore Food Button
        btnExplore.setOnClickListener {
            Toast.makeText(
                this,
                "Explore Food selected 🥗",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Login Button
        btnLogin.setOnClickListener {
            Toast.makeText(
                this,
                "Login Selected",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Register Button
        btnRegister.setOnClickListener {
            Toast.makeText(
                this,
                "Register Selected",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
