package com.example.campus

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.chip.ChipGroup

class NoticeActivity : AppCompatActivity() {

    private lateinit var rvNotices: RecyclerView
    private lateinit var chipGroupCategory: ChipGroup
    private lateinit var adapter: NoticeAdapter

    private val allNotices: List<NoticeItem> = listOf(
        NoticeItem(
            "1",
            "Mid-Semester Examination Schedule Released",
            "Announcement",
            "24 Jan 2026",
            "The timetable for the upcoming mid-semester examinations has been published. All students are advised to check their respective seat numbers and report 30 minutes prior to exam commencement.",
            "High"
        ),
        NoticeItem(
            "2",
            "Annual Tech Fest 'TechnoVanza 2026' Registration",
            "Event",
            "22 Jan 2026",
            "Registrations are now open for coding, robotics, and gaming events at TechnoVanza 2026. Exciting prizes worth ₹2 Lakhs to be won! Register via the campus portal by 5th Feb.",
            "Normal"
        ),
        NoticeItem(
            "3",
            "Republic Day Holiday Notice",
            "Holiday",
            "20 Jan 2026",
            "The institute will remain closed on 26th January 2026 on account of Republic Day. Flag hoisting ceremony will be held at the main ground at 8:30 AM sharp.",
            "High"
        ),
        NoticeItem(
            "4",
            "Fee Payment Deadline Circular",
            "Circular",
            "18 Jan 2026",
            "All students with pending semester fee dues are required to clear payments on or before 31st January 2026 to avoid late fine penalties.",
            "High"
        ),
        NoticeItem(
            "5",
            "Guest Lecture on Artificial Intelligence & LLMs",
            "Event",
            "15 Jan 2026",
            "Department of Computer Science is organizing an expert guest lecture on Large Language Models by Dr. Alan Turing on 29th January at the Seminar Hall.",
            "Normal"
        ),
        NoticeItem(
            "6",
            "Library Book Return Reminder",
            "Circular",
            "12 Jan 2026",
            "Students who have borrowed reference books for the odd semester are requested to return or renew them at the central library before 30th January.",
            "Normal"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notice)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        rvNotices = findViewById(R.id.rvNotices)
        chipGroupCategory = findViewById(R.id.chipGroupCategory)

        rvNotices.layoutManager = LinearLayoutManager(this)
        filterNotices("All")

        chipGroupCategory.setOnCheckedStateChangeListener { _, checkedIds ->
            val checkedId = checkedIds.firstOrNull() ?: R.id.chipAll
            val category = when (checkedId) {
                R.id.chipAnnouncement -> "Announcement"
                R.id.chipEvent -> "Event"
                R.id.chipHoliday -> "Holiday"
                R.id.chipCircular -> "Circular"
                else -> "All"
            }
            filterNotices(category)
        }
    }

    private fun filterNotices(category: String) {
        val filtered = if (category.equals("All", ignoreCase = true)) {
            allNotices
        } else {
            allNotices.filter { it.category.equals(category, true) }
        }
        adapter = NoticeAdapter(filtered) { notice ->
            showNoticeDetails(notice)
        }
        rvNotices.adapter = adapter
    }

    private fun showNoticeDetails(notice: NoticeItem) {
        AlertDialog.Builder(this)
            .setTitle(notice.title)
            .setMessage("Category: ${notice.category}\nDate: ${notice.date}\nPriority: ${notice.priority}\n\nDetails:\n${notice.description}")
            .setPositiveButton("Close", null)
            .show()
    }
}
