package com.example.campus

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TimetableAdapter(private val lectureList: List<TimetableLecture>) :
    RecyclerView.Adapter<TimetableAdapter.TimetableViewHolder>() {

    class TimetableViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvSubjectName: TextView = itemView.findViewById(R.id.tvSubjectName)
        val tvClassroom: TextView = itemView.findViewById(R.id.tvClassroom)
        val tvTimeSlot: TextView = itemView.findViewById(R.id.tvTimeSlot)
        val tvFacultyName: TextView = itemView.findViewById(R.id.tvFacultyName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TimetableViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_timetable, parent, false)
        return TimetableViewHolder(view)
    }

    override fun onBindViewHolder(holder: TimetableViewHolder, position: Int) {
        val lecture = lectureList[position]
        holder.tvSubjectName.text = lecture.subjectName
        holder.tvClassroom.text = "Room: ${lecture.classroomNumber}"
        holder.tvTimeSlot.text = "⏰ ${lecture.timeSlot}"
        holder.tvFacultyName.text = "👨‍🏫 ${lecture.facultyName}"
    }

    override fun getItemCount(): Int = lectureList.size
}
