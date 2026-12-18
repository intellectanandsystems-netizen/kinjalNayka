package com.example.campus

data class SubjectMark(
    val subjectName: String,
    val maxMarks: Int,
    val obtainedMarks: Int
) {
    val grade: String
        get() {
            val percentage = if (maxMarks > 0) (obtainedMarks * 100) / maxMarks else 0
            return when {
                percentage >= 90 -> "A+"
                percentage >= 80 -> "A"
                percentage >= 70 -> "B+"
                percentage >= 60 -> "B"
                percentage >= 50 -> "C"
                percentage >= 40 -> "D"
                else -> "F"
            }
        }
}
