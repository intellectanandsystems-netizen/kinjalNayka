package com.example.campus

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class NoticeAdapter(
    private val noticeList: List<NoticeItem>,
    private val onNoticeClick: (NoticeItem) -> Unit
) : RecyclerView.Adapter<NoticeAdapter.NoticeViewHolder>() {

    class NoticeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCategory: TextView = itemView.findViewById(R.id.tvCategory)
        val tvDate: TextView = itemView.findViewById(R.id.tvDate)
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvDescription: TextView = itemView.findViewById(R.id.tvDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoticeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_notice, parent, false)
        return NoticeViewHolder(view)
    }

    override fun onBindViewHolder(holder: NoticeViewHolder, position: Int) {
        val notice = noticeList[position]
        holder.tvCategory.text = notice.category
        holder.tvDate.text = notice.date
        holder.tvTitle.text = notice.title
        holder.tvDescription.text = notice.description

        when (notice.category.lowercase()) {
            "announcement" -> {
                holder.tvCategory.setTextColor(Color.parseColor("#0D47A1"))
                holder.tvCategory.setBackgroundColor(Color.parseColor("#E3F2FD"))
            }
            "event" -> {
                holder.tvCategory.setTextColor(Color.parseColor("#4A148C"))
                holder.tvCategory.setBackgroundColor(Color.parseColor("#F3E5F5"))
            }
            "holiday" -> {
                holder.tvCategory.setTextColor(Color.parseColor("#1B5E20"))
                holder.tvCategory.setBackgroundColor(Color.parseColor("#E8F5E9"))
            }
            "circular" -> {
                holder.tvCategory.setTextColor(Color.parseColor("#E65100"))
                holder.tvCategory.setBackgroundColor(Color.parseColor("#FFF3E0"))
            }
        }

        holder.itemView.setOnClickListener {
            onNoticeClick(notice)
        }
    }

    override fun getItemCount(): Int = noticeList.size
}
