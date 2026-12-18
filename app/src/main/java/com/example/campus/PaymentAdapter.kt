package com.example.campus

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PaymentAdapter(private val paymentList: List<PaymentRecord>) :
    RecyclerView.Adapter<PaymentAdapter.PaymentViewHolder>() {

    class PaymentViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTransactionId: TextView = itemView.findViewById(R.id.tvTransactionId)
        val tvPaymentDate: TextView = itemView.findViewById(R.id.tvPaymentDate)
        val tvAmountPaid: TextView = itemView.findViewById(R.id.tvAmountPaid)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PaymentViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_payment_history, parent, false)
        return PaymentViewHolder(view)
    }

    override fun onBindViewHolder(holder: PaymentViewHolder, position: Int) {
        val payment = paymentList[position]
        holder.tvTransactionId.text = "TXN# ${payment.transactionId}"
        holder.tvPaymentDate.text = "${payment.paymentDate} | ${payment.paymentMode}"
        holder.tvAmountPaid.text = "₹ %.0f".format(payment.amountPaid)
        holder.tvStatus.text = payment.status
    }

    override fun getItemCount(): Int = paymentList.size
}
