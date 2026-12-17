package com.example.campus

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.chip.ChipGroup

class TimetableActivity : AppCompatActivity() {

    private lateinit var rvTimetable: RecyclerView
    private lateinit var chipGroupDays: ChipGroup
    private lateinit var adapter: TimetableAdapter

    private val allLectures = listOf(
        // Monday
        TimetableLecture("Monday", "Data Structures & Algorithms", "09:00 AM - 10:00 AM", "Dr. Sharma", "LH-204"),
        TimetableLecture("Monday", "Java Programming", "10:00 AM - 11:00 AM", "Prof. R. K. Verma", "CS Lab 1"),
        TimetableLecture("Monday", "Database Management", "11:15 AM - 12:15 PM", "Dr. Anita Roy", "LH-105"),
        TimetableLecture("Monday", "Computer Networks", "01:30 PM - 02:30 PM", "Prof. Suresh Kumar", "LH-202"),

        // Tuesday
        TimetableLecture("Tuesday", "Software Engineering", "09:00 AM - 10:00 AM", "Dr. Meenakshi", "LH-103"),
        TimetableLecture("Tuesday", "Data Structures Lab", "10:00 AM - 12:00 PM", "Dr. Sharma", "CS Lab 2"),
        TimetableLecture("Tuesday", "Operating Systems", "01:00 PM - 02:00 PM", "Prof. Alok Gupta", "LH-301"),

        // Wednesday
        TimetableLecture("Wednesday", "Java Programming", "09:00 AM - 10:00 AM", "Prof. R. K. Verma", "LH-204"),
        TimetableLecture("Wednesday", "Computer Networks", "10:00 AM - 11:00 AM", "Prof. Suresh Kumar", "LH-202"),
        TimetableLecture("Wednesday", "Database Management", "11:15 AM - 12:15 PM", "Dr. Anita Roy", "DB Lab"),
        TimetableLecture("Wednesday", "Web Technologies", "02:00 PM - 03:00 PM", "Dr. Neha Singh", "LH-108"),

        // Thursday
        TimetableLecture("Thursday", "Operating Systems", "09:00 AM - 10:00 AM", "Prof. Alok Gupta", "LH-301"),
        TimetableLecture("Thursday", "Software Engineering", "10:00 AM - 11:00 AM", "Dr. Meenakshi", "LH-103"),
        TimetableLecture("Thursday", "Web Tech Lab", "11:15 AM - 01:15 PM", "Dr. Neha Singh", "CS Lab 3"),
        TimetableLecture("Thursday", "Professional Ethics", "02:00 PM - 03:00 PM", "Dr. V. P. Rao", "LH-102"),

        // Friday
        TimetableLecture("Friday", "Data Structures & Algorithms", "09:00 AM - 10:00 AM", "Dr. Sharma", "LH-204"),
        TimetableLecture("Friday", "Java Programming", "10:00 AM - 11:00 AM", "Prof. R. K. Verma", "LH-204"),
        TimetableLecture("Friday", "Computer Networks Lab", "11:15 AM - 01:15 PM", "Prof. Suresh Kumar", "Network Lab"),
        TimetableLecture("Friday", "Project Seminar", "02:00 PM - 04:00 PM", "All Faculty", "Auditorium"),

        // Saturday
        TimetableLecture("Saturday", "Skill Development", "10:00 AM - 11:30 AM", "Guest Lecturer", "Seminar Hall"),
        TimetableLecture("Saturday", "Library & Mentorship", "11:30 AM - 01:00 PM", "Faculty Mentors", "Central Library")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_timetable)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        rvTimetable = findViewById(R.id.rvTimetable)
        chipGroupDays = findViewById(R.id.chipGroupDays)

        rvTimetable.layoutManager = LinearLayoutManager(this)
        filterLectures("Monday")

        chipGroupDays.setOnCheckedChangeListener { group, checkedId ->
            val day = when (checkedId) {
                R.id.chipMon -> "Monday"
                R.id.chipTue -> "Tuesday"
                R.id.chipWed -> "Wednesday"
                R.id.chipThu -> "Thursday"
                R.id.chipFri -> "Friday"
                R.id.chipSat -> "Saturday"
                else -> "Monday"
            }
            filterLectures(day)
        }
    }

    private fun filterLectures(day: String) {
        val filtered = allLectures.filter { it.day.equals(day, ignoreCase = true) }
        adapter = TimetableAdapter(filtered)
        rvTimetable.adapter = adapter
    }
}
