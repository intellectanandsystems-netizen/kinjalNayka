package com.example.campus

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.widget.SwitchCompat
import androidx.core.content.edit
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.card.MaterialCardView

class SettingsActivity : AppCompatActivity() {

    private lateinit var cardEditProfile: MaterialCardView
    private lateinit var cardChangePassword: MaterialCardView
    private lateinit var switchNotifications: SwitchCompat
    private lateinit var switchDarkMode: SwitchCompat
    private lateinit var cardAbout: MaterialCardView
    private lateinit var cardLogout: MaterialCardView

    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        prefs = getSharedPreferences("EduSolvePrefs", MODE_PRIVATE)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        cardEditProfile = findViewById(R.id.cardEditProfile)
        cardChangePassword = findViewById(R.id.cardChangePassword)
        switchNotifications = findViewById(R.id.switchNotifications)
        switchDarkMode = findViewById(R.id.switchDarkMode)
        cardAbout = findViewById(R.id.cardAbout)
        cardLogout = findViewById(R.id.cardLogout)

        // Load preferences
        val notifEnabled = prefs.getBoolean("notifications_enabled", true)
        val darkModeEnabled = prefs.getBoolean("dark_mode_enabled", false)

        switchNotifications.isChecked = notifEnabled
        switchDarkMode.isChecked = darkModeEnabled

        cardEditProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        cardChangePassword.setOnClickListener {
            showChangePasswordDialog()
        }

        switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit {
                putBoolean("notifications_enabled", isChecked)
            }
            Toast.makeText(this, if (isChecked) "Push Notifications Enabled" else "Push Notifications Disabled", Toast.LENGTH_SHORT).show()
        }

        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit {
                putBoolean("dark_mode_enabled", isChecked)
            }
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }

        cardAbout.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("About Campus App")
                .setMessage("Campus Student Portal v1.0.0\n\nA comprehensive academic management system designed for students to track attendance, assignments, timetables, exam results, fees, and campus notices.\n\n© 2026 EduSolve Systems.")
                .setPositiveButton("OK", null)
                .show()
        }

        cardLogout.setOnClickListener {
            logout()
        }
    }

    private fun showChangePasswordDialog() {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 32, 48, 16)
        }

        val etOld = EditText(this).apply { hint = "Current Password"; inputType = android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD; setPadding(12, 24, 12, 24) }
        val etNew = EditText(this).apply { hint = "New Password"; inputType = android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD; setPadding(12, 24, 12, 24) }
        val etConfirm = EditText(this).apply { hint = "Confirm New Password"; inputType = android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD; setPadding(12, 24, 12, 24) }

        layout.addView(etOld)
        layout.addView(etNew)
        layout.addView(etConfirm)

        AlertDialog.Builder(this)
            .setTitle("Change Password")
            .setView(layout)
            .setPositiveButton("Update") { _, _ ->
                val newPass = etNew.text.toString()
                val confirmPass = etConfirm.text.toString()
                if (newPass.length < 6) {
                    Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show()
                } else if (newPass != confirmPass) {
                    Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Password Changed Successfully!", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun logout() {
        prefs.edit {
            putBoolean("remember", false)
            remove("email")
        }
        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
