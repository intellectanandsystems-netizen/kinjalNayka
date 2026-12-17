package com.example.campus

data class AttendanceSubject(
    val name: String,
    val totalLectures: Int,
    val presentCount: Int,
    val absentCount: Int
) {
    val percentage: Int
        get() = if (totalLectures > 0) (presentCount * 100) / totalLectures else 0
}
