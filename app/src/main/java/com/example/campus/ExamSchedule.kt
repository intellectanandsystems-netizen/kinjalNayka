package com.example.campus

data class ExamSchedule(
    val id: String,
    val subjectName: String,
    val examDate: String,
    val examTime: String,
    val seatNumber: String,
    val examinationVenue: String
)
