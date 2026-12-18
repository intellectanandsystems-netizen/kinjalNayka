package com.example.campus

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ExaminationAdapter(private val examList: List<ExamSchedule>) :
    RecyclerView.Adapter<ExaminationAdapter.ExamViewHolder>() {

    class ExamViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvSubjectName: TextView = itemView.findViewById(R.id.tvSubjectName)
        val tvSeatNumber: TextView = itemView.findViewById(R.id.tvSeatNumber)
        val tvExamDateTime: TextView = itemView.findViewById(R.id.tvExamDateTime)
        val tvExamVenue: TextView = itemView.findViewById(R.id.tvExamVenue)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExamViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_examination, parent, false)
        return ExamViewHolder(view)
    }

    override fun onBindViewHolder(holder: ExamViewHolder, position: Int) {
        val exam = examList[position]
        holder.tvSubjectName.text = exam.subjectName
        holder.tvSeatNumber.text = "Seat: ${exam.seatNumber}"
        holder.tvExamDateTime.text = "📅 ${exam.examDate} | ${exam.examTime}"
        holder.tvExamVenue.text = "📍 Venue: ${exam.examinationVenue}"
    }

    override fun getItemCount(): Int = examList.size
}
