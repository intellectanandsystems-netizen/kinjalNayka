package com.example.campus

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.card.MaterialCardView
import com.google.android.material.navigation.NavigationView
import com.google.android.material.progressindicator.LinearProgressIndicator

class DashboardActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout

    private var studentName = "Rahul Patel"
    private var email = "BCA-2023-045"
    private var mobile = ""
    private var course = "BCA"
    private var semester = "Semester 5"
    private val attendancePercent = 82
    private val pendingAssignments = 3
    private val upcomingExams = listOf("Java: 20 Jan", "DBMS: 23 Jan", "Networking: 27 Jan")

    private lateinit var tvWelcome: TextView
    private lateinit var tvName: TextView
    private lateinit var tvRollNo: TextView
    private lateinit var tvCourse: TextView
    private lateinit var navView: NavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        setupDrawer()
        loadUserData()
        bindData()
        setupQuickCards()
    }

    override fun onResume() {
        super.onResume()
        loadUserData()
        bindData()
    }

    private fun loadUserData() {
        val prefs = getSharedPreferences("EduSolvePrefs", MODE_PRIVATE)
        studentName = prefs.getString("reg_name", "Rahul Patel") ?: "Rahul Patel"
        email = prefs.getString("reg_email", "BCA-2023-045") ?: "BCA-2023-045"
        mobile = prefs.getString("reg_mobile", "") ?: ""
        course = prefs.getString("reg_course", "BCA") ?: "BCA"
        semester = prefs.getString("reg_semester", "Semester 5") ?: "Semester 5"
    }

    private fun setupDrawer() {
        drawerLayout = findViewById(R.id.drawerLayout)
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar,
            R.string.navigation_drawer_open, R.string.navigation_drawer_close
        )
        toggle.drawerArrowDrawable.color = getColor(android.R.color.white)
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        navView = findViewById(R.id.navView)
        navView.setCheckedItem(R.id.nav_dashboard)

        navView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> { /* already here */ }
                R.id.nav_attendance -> openScreen("Attendance")
                R.id.nav_timetable -> openScreen("Timetable")
                R.id.nav_assignments -> openScreen("Assignments")
                R.id.nav_exams -> openScreen("Examinations")
                R.id.nav_profile -> openScreen("Profile")
                R.id.nav_logout -> logout()
            }
            drawerLayout.closeDrawer(GravityCompat.START)
            true
        }

        onBackPressedDispatcher.addCallback(this, object :
            androidx.activity.OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START)
                } else {
                    isEnabled = false
                    onBackPressedDispatcher.onBackPressed()
                }
            }
        })
    }

    private fun bindData() {
        tvWelcome = findViewById(R.id.tvWelcome)
        tvName = findViewById(R.id.tvName)
        tvRollNo = findViewById(R.id.tvRollNo)
        tvCourse = findViewById(R.id.tvCourse)

        val firstName = if (studentName.contains(" ")) studentName.split(" ")[0] else studentName
        tvWelcome.text = "Welcome, $firstName!"
        tvName.text = "Name: $studentName"
        tvRollNo.text = "Email / ID: $email"
        tvCourse.text = "Course: $course, $semester"

        findViewById<TextView>(R.id.tvAttendance).text = "$attendancePercent%"
        findViewById<LinearProgressIndicator>(R.id.progressAttendance).progress = attendancePercent

        findViewById<TextView>(R.id.tvPending).text = pendingAssignments.toString()
        findViewById<TextView>(R.id.tvExams).text = upcomingExams.joinToString("\n")

        // Update nav header
        val header = navView.getHeaderView(0)
        header.findViewById<TextView>(R.id.navName).text = studentName
        header.findViewById<TextView>(R.id.navRoll).text = email.ifEmpty { mobile }
    }

    private fun setupQuickCards() {
        findViewById<MaterialCardView>(R.id.cardAttendance).setOnClickListener { openScreen("Attendance") }
        findViewById<MaterialCardView>(R.id.cardAssignments).setOnClickListener { openScreen("Assignments") }
        findViewById<MaterialCardView>(R.id.cardExams).setOnClickListener { openScreen("Examinations") }
        findViewById<MaterialCardView>(R.id.cardProfile).setOnClickListener { openScreen("Profile") }
        findViewById<MaterialCardView>(R.id.cardTimetable).setOnClickListener { openScreen("Timetable") }
    }

    private fun openScreen(name: String) {
        if (name == "Profile") {
            startActivity(Intent(this, ProfileActivity::class.java))
        } else if (name == "Attendance") {
            startActivity(Intent(this, AttendanceActivity::class.java))
        } else if (name == "Timetable") {
            startActivity(Intent(this, TimetableActivity::class.java))
        } else if (name == "Assignments") {
            startActivity(Intent(this, AssignmentActivity::class.java))
        } else {
            Toast.makeText(this, "$name screen", Toast.LENGTH_SHORT).show()
        }
    }

    private fun logout() {
        val prefs = getSharedPreferences("EduSolvePrefs", MODE_PRIVATE)
        prefs.edit().apply {
            putBoolean("remember", false)
            remove("email")
            apply()
        }
        Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show()
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
