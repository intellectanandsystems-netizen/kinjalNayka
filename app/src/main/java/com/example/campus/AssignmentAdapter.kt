package com.example.campus

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AssignmentAdapter(
    private val assignmentList: List<Assignment>,
    private val onViewClick: (Assignment) -> Unit
) : RecyclerView.Adapter<AssignmentAdapter.AssignmentViewHolder>() {

    class AssignmentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvSubjectName: TextView = itemView.findViewById(R.id.tvSubjectName)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvDeadline: TextView = itemView.findViewById(R.id.tvDeadline)
        val btnViewAssignment: Button = itemView.findViewById(R.id.btnViewAssignment)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AssignmentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_assignment, parent, false)
        return AssignmentViewHolder(view)
    }

    override fun onBindViewHolder(holder: AssignmentViewHolder, position: Int) {
        val assignment = assignmentList[position]
        holder.tvSubjectName.text = assignment.subjectName
        holder.tvTitle.text = assignment.title
        holder.tvDeadline.text = "⏳ Deadline: ${assignment.deadline}"
        holder.tvStatus.text = assignment.status

        if (assignment.status.equals("Submitted", ignoreCase = true)) {
            holder.tvStatus.setTextColor(Color.parseColor("#2E7D32"))
            holder.tvStatus.setBackgroundColor(Color.parseColor("#E8F5E9"))
        } else {
            holder.tvStatus.setTextColor(Color.parseColor("#E65100"))
            holder.tvStatus.setBackgroundColor(Color.parseColor("#FFF3E0"))
        }

        holder.btnViewAssignment.setOnClickListener {
            onViewClick(assignment)
        }
    }

    override fun getItemCount(): Int = assignmentList.size
}
