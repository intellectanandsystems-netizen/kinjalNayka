package com.example.sharebite

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.campus.R


class CustomerAdapter(
    private var customerList: List<Customer>,
    private val onEditClick: (Customer) -> Unit,
    private val onDeleteClick: (Customer) -> Unit
) : RecyclerView.Adapter<CustomerAdapter.CustomerViewHolder>() {

    class CustomerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCid: TextView = itemView.findViewById(R.id.tvCid)
        val tvCname: TextView = itemView.findViewById(R.id.tvCname)
        val tvCity: TextView = itemView.findViewById(R.id.tvCity)
        val btnEdit: Button = itemView.findViewById(R.id.btnEdit)
        val btnDelete: Button = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CustomerViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_customer, parent, false)
        return CustomerViewHolder(view)
    }

    override fun onBindViewHolder(holder: CustomerViewHolder, position: Int) {
        val customer = customerList[position]
        val cidText = "CID: #${customer.cid}"
        val cityText = "City: ${customer.city}"
        holder.tvCid.text = cidText
        holder.tvCname.text = customer.cname
        holder.tvCity.text = cityText

        holder.btnEdit.setOnClickListener { onEditClick(customer) }
        holder.btnDelete.setOnClickListener { onDeleteClick(customer) }
    }

    override fun getItemCount(): Int = customerList.size

    fun updateData(newList: List<Customer>) {
        customerList = newList
        notifyDataSetChanged()
    }
}