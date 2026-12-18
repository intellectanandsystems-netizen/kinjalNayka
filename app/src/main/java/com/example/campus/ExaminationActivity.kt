package com.example.campus

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar

class ExaminationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_examination)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        val exams = listOf(
            ExamSchedule(
                "1",
                "Advanced Java Programming",
                "20 Jan 2026",
                "10:00 AM - 01:00 PM",
                "A-104",
                "Main Exam Hall - Block B"
            ),
            ExamSchedule(
                "2",
                "Database Management Systems",
                "23 Jan 2026",
                "10:00 AM - 01:00 PM",
                "B-208",
                "Computer Lab Complex - Floor 2"
            ),
            ExamSchedule(
                "3",
                "Computer Networks",
                "27 Jan 2026",
                "02:00 PM - 05:00 PM",
                "C-312",
                "Science Auditorium - Wing C"
            ),
            ExamSchedule(
                "4",
                "Data Structures & Algorithms",
                "30 Jan 2026",
                "10:00 AM - 01:00 PM",
                "A-105",
                "Main Exam Hall - Block B"
            ),
            ExamSchedule(
                "5",
                "Software Engineering",
                "03 Feb 2026",
                "10:00 AM - 01:00 PM",
                "D-101",
                "Academic Building 1 - Hall 4"
            )
        )

        val rvExaminations = findViewById<RecyclerView>(R.id.rvExaminations)
        rvExaminations.layoutManager = LinearLayoutManager(this)
        rvExaminations.adapter = ExaminationAdapter(exams)
    }
}
