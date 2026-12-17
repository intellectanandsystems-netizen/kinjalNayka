package com.example.campus

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.progressindicator.LinearProgressIndicator

class AttendanceAdapter(private val subjectList: List<AttendanceSubject>) :
    RecyclerView.Adapter<AttendanceAdapter.AttendanceViewHolder>() {

    class AttendanceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvSubjectName: TextView = itemView.findViewById(R.id.tvSubjectName)
        val tvPercentage: TextView = itemView.findViewById(R.id.tvPercentage)
        val progressSubject: LinearProgressIndicator = itemView.findViewById(R.id.progressSubject)
        val tvTotal: TextView = itemView.findViewById(R.id.tvTotal)
        val tvPresent: TextView = itemView.findViewById(R.id.tvPresent)
        val tvAbsent: TextView = itemView.findViewById(R.id.tvAbsent)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AttendanceViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_attendance, parent, false)
        return AttendanceViewHolder(view)
    }

    override fun onBindViewHolder(holder: AttendanceViewHolder, position: Int) {
        val subject = subjectList[position]
        holder.tvSubjectName.text = subject.name
        holder.tvPercentage.text = "${subject.percentage}%"
        holder.progressSubject.progress = subject.percentage
        holder.tvTotal.text = "Total: ${subject.totalLectures}"
        holder.tvPresent.text = "Present: ${subject.presentCount}"
        holder.tvAbsent.text = "Absent: ${subject.absentCount}"
    }

    override fun getItemCount(): Int = subjectList.size
}
