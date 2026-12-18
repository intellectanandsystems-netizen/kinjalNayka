package com.example.campus

data class NoticeItem(
    val id: String,
    val title: String,
    val category: String, // "Announcement", "Event", "Holiday", "Circular"
    val date: String,
    val description: String,
    val priority: String  // "High", "Normal"
)
