package com.example.p1

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.campus.R

class RegistrationActivity : AppCompatActivity() {

    lateinit var etName: EditText
    lateinit var etEmail: EditText
    lateinit var etMobile: EditText
    lateinit var etPassword: EditText
    lateinit var etConfirmPassword: EditText
    lateinit var rgGender: RadioGroup
    lateinit var spCourse: Spinner
    lateinit var cbTerms: CheckBox
    lateinit var btnRegister: Button
    lateinit var btnClear: Button

    lateinit var sp: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration)

        sp = getSharedPreferences("LoginData", MODE_PRIVATE)

        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etMobile = findViewById(R.id.etMobile)
        etPassword = findViewById(R.id.etPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        rgGender = findViewById(R.id.rgGender)
        spCourse = findViewById(R.id.spCourse)
        cbTerms = findViewById(R.id.cbTerms)
        btnRegister = findViewById(R.id.btnRegister)
        btnClear = findViewById(R.id.btnClear)

        // Spinner data
        val courses = arrayOf(
            "Select Course",
            "BCA",
            "BSc IT",
            "MCA",
            "MSc IT",
            "Data Analytics",
            "Cyber Security"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            courses
        )

        spCourse.adapter = adapter

        // Register button
        btnRegister.setOnClickListener {

            val name = etName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val mobile = etMobile.text.toString().trim()
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()

            if (name.isEmpty()) {
                etName.error = "Enter your name"
            }
            else if (email.isEmpty() ||
                !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.error = "Enter valid email"
            }
            else if (!mobile.matches(Regex("[0-9]{10}"))) {
                etMobile.error = "Enter valid 10 digit mobile number"
            }
            else if (password.length < 6) {
                etPassword.error = "Minimum 6 characters required"
            }
            else if (password != confirmPassword) {
                etConfirmPassword.error = "Passwords do not match"
            }
            else if (rgGender.checkedRadioButtonId == -1) {
                Toast.makeText(this, "Select gender", Toast.LENGTH_SHORT).show()
            }
            else if (spCourse.selectedItemPosition == 0) {
                Toast.makeText(this, "Select course", Toast.LENGTH_SHORT).show()
            }
            else if (!cbTerms.isChecked) {
                Toast.makeText(this, "Accept terms and conditions", Toast.LENGTH_SHORT).show()
            }
            else {
                val selectedId = rgGender.checkedRadioButtonId
                val selectedGender =
                    findViewById<RadioButton>(selectedId).text.toString()

                val course = spCourse.selectedItem.toString()

                // Save registered user details in SharedPreferences
                sp.edit()
                    .putString("reg_name", name)
                    .putString("reg_email", email)
                    .putString("reg_mobile", mobile)
                    .putString("reg_password", password)
                    .apply()

                Toast.makeText(
                    this,
                    "Registration Successful!\n$name\n$course",
                    Toast.LENGTH_LONG
                ).show()

                finish()
            }
        }

        // Clear button
        btnClear.setOnClickListener {
            etName.text.clear()
            etEmail.text.clear()
            etMobile.text.clear()
            etPassword.text.clear()
            etConfirmPassword.text.clear()

            rgGender.clearCheck()
            spCourse.setSelection(0)
            cbTerms.isChecked = false

            Toast.makeText(
                this,
                "Form Cleared",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
