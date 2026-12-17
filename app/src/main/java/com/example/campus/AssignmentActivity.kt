package com.example.campus

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar

class AssignmentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_assignment)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        val assignments = listOf(
            Assignment(
                "1",
                "Java Programming",
                "Build a Multi-threaded Java Server",
                "25 Jan 2026, 11:59 PM",
                "Pending",
                "Create a client-server application in Java using sockets and threads to handle multiple simultaneous client connections."
            ),
            Assignment(
                "2",
                "Database Management Systems",
                "Normalization & ER Diagram Design",
                "28 Jan 2026, 05:00 PM",
                "Pending",
                "Design a complete ER Diagram for a University Campus Management System and normalize relations up to BCNF."
            ),
            Assignment(
                "3",
                "Computer Networks",
                "Wireshark Packet Analysis Report",
                "20 Jan 2026, 11:59 PM",
                "Submitted",
                "Capture TCP/IP handshake packets using Wireshark and submit an analysis report explaining sequence numbers and flags."
            ),
            Assignment(
                "4",
                "Data Structures & Algorithms",
                "Implement AVL Trees with Rotations",
                "02 Feb 2026, 11:59 PM",
                "Pending",
                "Implement insertion, deletion, and single/double rotations in AVL Trees in Java or C++ with test cases."
            )
        )

        val rvAssignments = findViewById<RecyclerView>(R.id.rvAssignments)
        rvAssignments.layoutManager = LinearLayoutManager(this)
        rvAssignments.adapter = AssignmentAdapter(assignments) { assignment ->
            showAssignmentDetails(assignment)
        }
    }

    private fun showAssignmentDetails(assignment: Assignment) {
        AlertDialog.Builder(this)
            .setTitle(assignment.title)
            .setMessage("Subject: ${assignment.subjectName}\nDeadline: ${assignment.deadline}\nStatus: ${assignment.status}\n\nDescription:\n${assignment.description}")
            .setPositiveButton("Close", null)
            .setNeutralButton("Submit / View") { _, _ ->
                val intent = Intent(this, AssignmentSubmissionActivity::class.java).apply {
                    putExtra("subject", assignment.subjectName)
                    putExtra("title", assignment.title)
                    putExtra("deadline", assignment.deadline)
                    putExtra("description", assignment.description)
                }
                startActivity(intent)
            }
            .show()
    }
}
