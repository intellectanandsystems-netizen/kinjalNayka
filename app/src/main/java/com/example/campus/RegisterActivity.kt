package com.example.campus

import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class RegisterActivity : AppCompatActivity() {

    private lateinit var imgProfile: ImageView
    private lateinit var etStudentName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etMobile: EditText
    private lateinit var spinnerCourse: Spinner
    private lateinit var spinnerSemester: Spinner
    private lateinit var rgGender: RadioGroup
    private lateinit var etDob: EditText
    private lateinit var etPassword: EditText
    private lateinit var etConfirmPassword: EditText
    private lateinit var btnSubmit: Button
    private lateinit var tvLogin: TextView

    private val PREF_NAME = "EduSolvePrefs"

    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        if (uri != null) {
            imgProfile.setImageURI(uri)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Initialize Views
        imgProfile = findViewById(R.id.imgProfile)
        etStudentName = findViewById(R.id.etStudentName)
        etEmail = findViewById(R.id.etEmail)
        etMobile = findViewById(R.id.etMobile)
        spinnerCourse = findViewById(R.id.spinnerCourse)
        spinnerSemester = findViewById(R.id.spinnerSemester)
        rgGender = findViewById(R.id.rgGender)
        etDob = findViewById(R.id.etDob)
        etPassword = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        btnSubmit = findViewById(R.id.btnSubmit)
        tvLogin = findViewById(R.id.tvLogin)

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

        // Profile Photo Click
        imgProfile.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        // Date of Birth Picker
        etDob.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
                val formattedDate = String.format(Locale.getDefault(), "%02d/%02d/%d", selectedDay, selectedMonth + 1, selectedYear)
                etDob.setText(formattedDate)
            }, year, month, day).show()
        }

        // Submit Registration Button Click
        btnSubmit.setOnClickListener {
            val name = etStudentName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val mobile = etMobile.text.toString().trim()
            val course = spinnerCourse.selectedItem.toString()
            val semester = spinnerSemester.selectedItem.toString()
            val dob = etDob.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val confirmPassword = etConfirmPassword.text.toString().trim()

            val selectedGenderId = rgGender.checkedRadioButtonId

            if (name.isEmpty()) {
                etStudentName.error = "Enter Student Name"
                etStudentName.requestFocus()
            } else if (email.isEmpty()) {
                etEmail.error = "Enter Email Address"
                etEmail.requestFocus()
            } else if (mobile.isEmpty() || mobile.length < 10) {
                etMobile.error = "Enter Valid Mobile Number"
                etMobile.requestFocus()
            } else if (course == "Select Course") {
                Toast.makeText(this, "Please select a course", Toast.LENGTH_SHORT).show()
            } else if (semester == "Select Semester") {
                Toast.makeText(this, "Please select a semester", Toast.LENGTH_SHORT).show()
            } else if (selectedGenderId == -1) {
                Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show()
            } else if (dob.isEmpty()) {
                etDob.error = "Select Date of Birth"
                etDob.requestFocus()
            } else if (password.isEmpty()) {
                etPassword.error = "Enter Password"
                etPassword.requestFocus()
            } else if (confirmPassword.isEmpty()) {
                etConfirmPassword.error = "Confirm Password"
                etConfirmPassword.requestFocus()
            } else if (password != confirmPassword) {
                etConfirmPassword.error = "Passwords do not match"
                etConfirmPassword.requestFocus()
            } else {
                // Save user details to SharedPreferences
                val prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE)
                prefs.edit().apply {
                    putString("reg_name", name)
                    putString("reg_email", email)
                    putString("reg_mobile", mobile)
                    putString("reg_course", course)
                    putString("reg_semester", semester)
                    putString("reg_password", password)
                    apply()
                }

                Toast.makeText(
                    this,
                    "Registration Successful!",
                    Toast.LENGTH_SHORT
                ).show()

                // Navigate back to LoginActivity
                val intent = Intent(this, LoginActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                startActivity(intent)
                finish()
            }
        }

        // Login Navigation Click
        tvLogin.setOnClickListener {
            finish()
        }
    }
}
