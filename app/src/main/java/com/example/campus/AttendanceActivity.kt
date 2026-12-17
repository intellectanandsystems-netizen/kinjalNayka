package com.example.campus

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.progressindicator.LinearProgressIndicator

class AttendanceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_attendance)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        val subjects = listOf(
            AttendanceSubject("Java Programming", 40, 35, 5),
            AttendanceSubject("Database Management Systems", 36, 30, 6),
            AttendanceSubject("Computer Networks", 30, 22, 8),
            AttendanceSubject("Data Structures & Algorithms", 38, 34, 4),
            AttendanceSubject("Software Engineering", 32, 28, 4)
        )

        val totalLectures = subjects.sumOf { it.totalLectures }
        val totalPresent = subjects.sumOf { it.presentCount }
        val totalAbsent = subjects.sumOf { it.absentCount }
        val overallPercentage = if (totalLectures > 0) (totalPresent * 100) / totalLectures else 0

        findViewById<TextView>(R.id.tvOverallPercentage).text = "$overallPercentage%"
        findViewById<TextView>(R.id.tvOverallTotal).text = "Total Lectures: $totalLectures"
        findViewById<TextView>(R.id.tvOverallPresentAbsent).text = "Present: $totalPresent | Absent: $totalAbsent"
        findViewById<LinearProgressIndicator>(R.id.progressOverall).progress = overallPercentage

        val rvAttendance = findViewById<RecyclerView>(R.id.rvAttendance)
        rvAttendance.layoutManager = LinearLayoutManager(this)
        rvAttendance.adapter = AttendanceAdapter(subjects)
    }
}
