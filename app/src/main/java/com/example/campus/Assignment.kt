package com.example.campus

data class Assignment(
    val id: String,
    val subjectName: String,
    val title: String,
    val deadline: String,
    val status: String, // "Pending" or "Submitted"
    val description: String
)
