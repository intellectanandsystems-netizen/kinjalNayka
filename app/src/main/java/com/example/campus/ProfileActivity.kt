package com.example.campus

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.example.campus.R

class ProfileActivity : AppCompatActivity() {

    private lateinit var etStudentName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etMobile: EditText
    private lateinit var spinnerCourse: Spinner
    private lateinit var spinnerSemester: Spinner
    private lateinit var tvStudentId: TextView
    private lateinit var ivProfilePhoto: ImageView
    private lateinit var btnEditSave: Button

    private var isEditing = false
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
        tvStudentId = findViewById(R.id.tvStudentId)
        ivProfilePhoto = findViewById(R.id.ivProfilePhoto)
        btnEditSave = findViewById(R.id.btnEditSave)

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

        loadUserData()

        setEditingEnabled(false)

        btnEditSave.setOnClickListener {
            if (!isEditing) {
                // Switch to edit mode
                isEditing = true
                setEditingEnabled(true)
                btnEditSave.text = "SAVE CHANGES"
            } else {
                // Validate and save
                val name = etStudentName.text.toString().trim()
                val email = etEmail.text.toString().trim()
                val mobile = etMobile.text.toString().trim()
                val courseSelection = spinnerCourse.selectedItem.toString()
                val semesterSelection = spinnerSemester.selectedItem.toString()

                if (name.isEmpty()) {
                    etStudentName.error = "Enter Name"
                    etStudentName.requestFocus()
                } else if (email.isEmpty()) {
                    etEmail.error = "Enter Email / Student ID"
                    etEmail.requestFocus()
                } else {
                    val prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE)
                    prefs.edit().apply {
                        putString("reg_name", name)
                        putString("reg_email", email)
                        putString("reg_mobile", mobile)
                        putString("reg_course", courseSelection)
                        putString("reg_semester", semesterSelection)
                        apply()
                    }

                    Toast.makeText(this, "Profile Updated Successfully!", Toast.LENGTH_SHORT).show()

                    isEditing = false
                    setEditingEnabled(false)
                    btnEditSave.text = "EDIT PROFILE"
                    loadUserData()
                }
            }
        }
    }

    private fun loadUserData() {
        val prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE)
        val name = prefs.getString("reg_name", "Rahul Patel") ?: "Rahul Patel"
        val email = prefs.getString("reg_email", "BCA-2023-045") ?: "BCA-2023-045"
        val mobile = prefs.getString("reg_mobile", "9876543210") ?: "9876543210"
        val course = prefs.getString("reg_course", "BCA") ?: "BCA"
        val semester = prefs.getString("reg_semester", "Semester 5") ?: "Semester 5"

        etStudentName.setText(name)
        etEmail.setText(email)
        etMobile.setText(mobile)
        tvStudentId.text = "ID: $email"

        val courseAdapter = spinnerCourse.adapter as ArrayAdapter<String>
        val coursePos = courseAdapter.getPosition(course)
        if (coursePos >= 0) spinnerCourse.setSelection(coursePos)

        val semesterAdapter = spinnerSemester.adapter as ArrayAdapter<String>
        val semPos = semesterAdapter.getPosition(semester)
        if (semPos >= 0) spinnerSemester.setSelection(semPos)
    }

    private fun setEditingEnabled(enabled: Boolean) {
        etStudentName.isEnabled = enabled
        etEmail.isEnabled = enabled
        etMobile.isEnabled = enabled
        spinnerCourse.isEnabled = enabled
        spinnerSemester.isEnabled = enabled
    }
}
