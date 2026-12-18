package com.example.campus

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import java.util.Locale

class ResultActivity : AppCompatActivity() {

    private lateinit var spinnerSemester: Spinner
    private lateinit var tvPercentage: TextView
    private lateinit var tvTotalMarks: TextView
    private lateinit var tvStatus: TextView
    private lateinit var rvResultSubjects: RecyclerView

    private val semResults: Map<String, List<SubjectMark>> = mapOf(
        "Semester 1" to listOf(
            SubjectMark("Engineering Mathematics I", 100, 88),
            SubjectMark("Basic Electrical Engineering", 100, 75),
            SubjectMark("Engineering Physics", 100, 82),
            SubjectMark("Programming in C", 100, 92),
            SubjectMark("Environmental Studies", 100, 80)
        ),
        "Semester 2" to listOf(
            SubjectMark("Engineering Mathematics II", 100, 85),
            SubjectMark("Data Structures in C", 100, 90),
            SubjectMark("Digital Logic Design", 100, 78),
            SubjectMark("Engineering Graphics", 100, 82),
            SubjectMark("Communication Skills", 100, 88)
        ),
        "Semester 3" to listOf(
            SubjectMark("Discrete Mathematics", 100, 80),
            SubjectMark("Object Oriented Programming (Java)", 100, 94),
            SubjectMark("Computer Organization", 100, 76),
            SubjectMark("Database Management Systems", 100, 89),
            SubjectMark("Software Engineering", 100, 85)
        ),
        "Semester 4" to listOf(
            SubjectMark("Operating Systems", 100, 86),
            SubjectMark("Computer Networks", 100, 79),
            SubjectMark("Design & Analysis of Algorithms", 100, 91),
            SubjectMark("Web Technologies", 100, 95),
            SubjectMark("Microprocessors", 100, 83)
        ),
        "Semester 5" to listOf(
            SubjectMark("Advanced Java & Android", 100, 92),
            SubjectMark("Cloud Computing", 100, 88),
            SubjectMark("Artificial Intelligence", 100, 85),
            SubjectMark("Information Security", 100, 80),
            SubjectMark("Project Management", 100, 90)
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        spinnerSemester = findViewById(R.id.spinnerSemester)
        tvPercentage = findViewById(R.id.tvPercentage)
        tvTotalMarks = findViewById(R.id.tvTotalMarks)
        tvStatus = findViewById(R.id.tvStatus)
        rvResultSubjects = findViewById(R.id.rvResultSubjects)

        rvResultSubjects.layoutManager = LinearLayoutManager(this)

        val semesters = semResults.keys.toList()
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, semesters)
        spinnerSemester.adapter = adapter
        spinnerSemester.setSelection(semesters.size - 1) // default to Semester 5

        spinnerSemester.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                val selectedSem = semesters[position]
                loadResultsForSemester(selectedSem)
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun loadResultsForSemester(semester: String) {
        val subjects = semResults[semester] ?: emptyList()
        val totalMax = subjects.sumOf { s -> s.maxMarks }
        val totalObtained = subjects.sumOf { s -> s.obtainedMarks }
        val percentage = if (totalMax > 0) (totalObtained.toDouble() * 100.0) / totalMax.toDouble() else 0.0

        tvPercentage.text = String.format(Locale.getDefault(), "%.1f%%", percentage)
        tvTotalMarks.text = "Total: $totalObtained / $totalMax"

        val status = when {
            percentage >= 75.0 -> "Status: PASS (Distinction)"
            percentage >= 60.0 -> "Status: PASS (First Class)"
            percentage >= 50.0 -> "Status: PASS (Second Class)"
            percentage >= 40.0 -> "Status: PASS"
            else -> "Status: FAIL"
        }
        tvStatus.text = status

        rvResultSubjects.adapter = ResultAdapter(subjects)
    }
}
