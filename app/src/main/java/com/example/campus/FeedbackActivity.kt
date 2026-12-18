package com.example.campus

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar

class FeedbackActivity : AppCompatActivity() {

    private lateinit var spinnerSubject: Spinner
    private lateinit var etFacultyName: EditText
    private lateinit var ratingBar: RatingBar
    private lateinit var etFeedback: EditText
    private lateinit var btnSubmitFeedback: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_feedback)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        spinnerSubject = findViewById(R.id.spinnerSubject)
        etFacultyName = findViewById(R.id.etFacultyName)
        ratingBar = findViewById(R.id.ratingBar)
        etFeedback = findViewById(R.id.etFeedback)
        btnSubmitFeedback = findViewById(R.id.btnSubmitFeedback)

        val subjects = arrayOf(
            "Select Subject",
            "Advanced Java Programming",
            "Database Management Systems",
            "Computer Networks",
            "Data Structures & Algorithms",
            "Software Engineering"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, subjects)
        spinnerSubject.adapter = adapter

        btnSubmitFeedback.setOnClickListener {
            val selectedSubject = spinnerSubject.selectedItem.toString()
            val faculty = etFacultyName.text.toString().trim()
            val rating = ratingBar.rating
            val feedbackText = etFeedback.text.toString().trim()

            if (spinnerSubject.selectedItemPosition == 0) {
                Toast.makeText(this, "Please select a subject", Toast.LENGTH_SHORT).show()
            } else if (faculty.isEmpty()) {
                etFacultyName.error = "Enter faculty name"
                etFacultyName.requestFocus()
            } else if (feedbackText.isEmpty()) {
                etFeedback.error = "Enter your feedback"
                etFeedback.requestFocus()
            } else {
                Toast.makeText(
                    this,
                    "Feedback Submitted Successfully!\nSubject: $selectedSubject\nRating: $rating ⭐",
                    Toast.LENGTH_LONG
                ).show()

                // Reset form
                spinnerSubject.setSelection(0)
                etFacultyName.text.clear()
                ratingBar.rating = 4.0f
                etFeedback.text.clear()

                finish()
            }
        }
    }
}
