package com.example.campus

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar

class ProfileActivity : AppCompatActivity() {

    private lateinit var etStudentName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etMobile: EditText
    private lateinit var spinnerCourse: Spinner
    private lateinit var spinnerSemester: Spinner
    private lateinit var btnSave: Button

    private val PREF_NAME = "EduSolvePrefs"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        etStudentName = findViewById(R.id.etStudentName)
        etEmail = findViewById(R.id.etEmail)
        etMobile = findViewById(R.id.etMobile)
        spinnerCourse = findViewById(R.id.spinnerCourse)
        spinnerSemester = findViewById(R.id.spinnerSemester)
        btnSave = findViewById(R.id.btnSave)

        // Setup Spinners
        ArrayAdapter.createFromResource(
            this,
            R.array.courses_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerCourse.adapter = adapter
        }

        ArrayAdapter.createFromResource(
            this,
            R.array.semesters_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            spinnerSemester.adapter = adapter
        }

        // Load existing values from SharedPreferences
        val prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE)
        etStudentName.setText(prefs.getString("reg_name", ""))
        etEmail.setText(prefs.getString("reg_email", ""))
        etMobile.setText(prefs.getString("reg_mobile", ""))

        val course = prefs.getString("reg_course", "")
        if (course != null) {
            val courseAdapter = spinnerCourse.adapter as ArrayAdapter<String>
            val position = courseAdapter.getPosition(course)
            if (position >= 0) spinnerCourse.setSelection(position)
        }

        val semester = prefs.getString("reg_semester", "")
        if (semester != null) {
            val semesterAdapter = spinnerSemester.adapter as ArrayAdapter<String>
            val position = semesterAdapter.getPosition(semester)
            if (position >= 0) spinnerSemester.setSelection(position)
        }

        btnSave.setOnClickListener {
            val name = etStudentName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val mobile = etMobile.text.toString().trim()
            val courseSelection = spinnerCourse.selectedItem.toString()
            val semesterSelection = spinnerSemester.selectedItem.toString()

            if (name.isEmpty()) {
                etStudentName.error = "Enter Name"
                etStudentName.requestFocus()
            } else if (email.isEmpty()) {
                etEmail.error = "Enter Email"
                etEmail.requestFocus()
            } else {
                prefs.edit().apply {
                    putString("reg_name", name)
                    putString("reg_email", email)
                    putString("reg_mobile", mobile)
                    putString("reg_course", courseSelection)
                    putString("reg_semester", semesterSelection)
                    apply()
                }

                Toast.makeText(this, "Profile Updated Successfully!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
