package com.example.campus

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var cbRemember: CheckBox
    private lateinit var btnLogin: Button
    private lateinit var tvForgot: TextView
    private lateinit var tvRegister: TextView

    private val PREF_NAME = "EduSolvePrefs"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Initialize Views
        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        cbRemember = findViewById(R.id.cbRemember)
        btnLogin = findViewById(R.id.btnLogin)
        tvForgot = findViewById(R.id.tvForgot)
        tvRegister = findViewById(R.id.tvRegister)

        // Load Remember Me details
        val pref = getSharedPreferences(PREF_NAME, MODE_PRIVATE)

        val savedEmail = pref.getString("email", "")
        val remember = pref.getBoolean("remember", false)

        if (remember) {
            etEmail.setText(savedEmail)
            cbRemember.isChecked = true
        }

        // Login Button
        btnLogin.setOnClickListener {

            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty()) {
                etEmail.error = "Enter Email or Student ID"
                etEmail.requestFocus()

            } else if (password.isEmpty()) {
                etPassword.error = "Enter Password"
                etPassword.requestFocus()

            } else {
                // Verify against saved registered user
                val registeredEmail = pref.getString("reg_email", null)
                val registeredPassword = pref.getString("reg_password", null)

                if (registeredEmail != null && registeredPassword != null) {
                    if (email == registeredEmail && password == registeredPassword) {
                        // Save Remember Me preference
                        val editor = pref.edit()

                        if (cbRemember.isChecked) {
                            editor.putString("email", email)
                            editor.putBoolean("remember", true)
                        } else {
                            editor.remove("email")
                            editor.putBoolean("remember", false)
                        }

                        editor.apply()

                        Toast.makeText(
                            this,
                            "Login Successful",
                            Toast.LENGTH_SHORT
                        ).show()

                        // Open Dashboard
                        startActivity(
                            Intent(this, DashboardActivity::class.java)
                        )
                        finish()
                    } else {
                        Toast.makeText(
                            this,
                            "Invalid Email or Password",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                } else {
                    Toast.makeText(
                        this,
                        "No account found. Please register first!",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }

        // Forgot Password
        tvForgot.setOnClickListener {
            Toast.makeText(
                this,
                "Forgot Password Selected",
                Toast.LENGTH_SHORT
            ).show()
        }

        // Register Navigation
        tvRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}
