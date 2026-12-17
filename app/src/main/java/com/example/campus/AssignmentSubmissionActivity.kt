package com.example.campus

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.card.MaterialCardView

class AssignmentSubmissionActivity : AppCompatActivity() {

    private lateinit var tvSubName: TextView
    private lateinit var tvAssignTitle: TextView
    private lateinit var tvAssignDeadline: TextView
    private lateinit var tvAssignDesc: TextView
    private lateinit var tvSelectedFile: TextView
    private lateinit var btnUploadFile: Button
    private lateinit var etRemarks: EditText
    private lateinit var btnSubmitAssignment: Button
    private lateinit var cardConfirmation: MaterialCardView
    private lateinit var tvReceiptDetails: TextView
    private lateinit var btnDone: Button

    private var selectedFileUri: Uri? = null
    private var selectedFileName: String = "No file chosen"

    private val filePickerLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            result.data?.data?.let { uri ->
                selectedFileUri = uri
                selectedFileName = uri.lastPathSegment ?: "document.pdf"
                tvSelectedFile.text = selectedFileName
                Toast.makeText(this, "File attached: $selectedFileName", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_assignment_submission)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        tvSubName = findViewById(R.id.tvSubName)
        tvAssignTitle = findViewById(R.id.tvAssignTitle)
        tvAssignDeadline = findViewById(R.id.tvAssignDeadline)
        tvAssignDesc = findViewById(R.id.tvAssignDesc)
        tvSelectedFile = findViewById(R.id.tvSelectedFile)
        btnUploadFile = findViewById(R.id.btnUploadFile)
        etRemarks = findViewById(R.id.etRemarks)
        btnSubmitAssignment = findViewById(R.id.btnSubmitAssignment)
        cardConfirmation = findViewById(R.id.cardConfirmation)
        tvReceiptDetails = findViewById(R.id.tvReceiptDetails)
        btnDone = findViewById(R.id.btnDone)

        val subject = intent.getStringExtra("subject") ?: "Java Programming"
        val title = intent.getStringExtra("title") ?: "Assignment"
        val deadline = intent.getStringExtra("deadline") ?: "Soon"
        val desc = intent.getStringExtra("description") ?: "Details..."

        tvSubName.text = subject
        tvAssignTitle.text = title
        tvAssignDeadline.text = "⏳ Deadline: $deadline"
        tvAssignDesc.text = desc

        btnUploadFile.setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT).apply {
                type = "*/*"
                putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("application/pdf", "application/msword", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"))
            }
            filePickerLauncher.launch(intent)
        }

        btnSubmitAssignment.setOnClickListener {
            if (selectedFileUri == null) {
                Toast.makeText(this, "Please attach a document/PDF before submitting", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val remarks = etRemarks.text.toString().trim()
            val timestamp = android.text.format.DateFormat.format("dd MMM yyyy, hh:mm a", java.util.Date()).toString()

            // Show submission confirmation receipt
            tvReceiptDetails.text = "Submitted File: $selectedFileName\nRemarks: ${if (remarks.isEmpty()) "None" else remarks}\nTimestamp: $timestamp\nStatus: Submitted Successfully"
            cardConfirmation.visibility = View.VISIBLE
            btnSubmitAssignment.isEnabled = false
            btnUploadFile.isEnabled = false
            etRemarks.isEnabled = false

            Toast.makeText(this, "Assignment Submitted Successfully!", Toast.LENGTH_LONG).show()
        }

        btnDone.setOnClickListener {
            finish()
        }
    }
}
