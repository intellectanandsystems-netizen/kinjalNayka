package com.example.campus

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ResultAdapter(private val subjectList: List<SubjectMark>) :
    RecyclerView.Adapter<ResultAdapter.ResultViewHolder>() {

    class ResultViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvSubjectName: TextView = itemView.findViewById(R.id.tvSubjectName)
        val tvMarks: TextView = itemView.findViewById(R.id.tvMarks)
        val tvGrade: TextView = itemView.findViewById(R.id.tvGrade)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ResultViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_result_subject, parent, false)
        return ResultViewHolder(view)
    }

    override fun onBindViewHolder(holder: ResultViewHolder, position: Int) {
        val subject = subjectList[position]
        holder.tvSubjectName.text = subject.subjectName
        holder.tvMarks.text = "Marks: ${subject.obtainedMarks} / ${subject.maxMarks}"
        holder.tvGrade.text = subject.grade
    }

    override fun getItemCount(): Int = subjectList.size
}
