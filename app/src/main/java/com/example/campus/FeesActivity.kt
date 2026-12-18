package com.example.campus

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.progressindicator.LinearProgressIndicator

class FeesActivity : AppCompatActivity() {

    private lateinit var tvTotalFees: TextView
    private lateinit var tvPaidAmount: TextView
    private lateinit var tvPendingAmount: TextView
    private lateinit var progressFee: LinearProgressIndicator
    private lateinit var btnPayNow: Button
    private lateinit var rvPaymentHistory: RecyclerView

    private var totalFees = 85000.0
    private var paidAmount = 60000.0
    private var pendingAmount = 25000.0

    private val paymentHistory = mutableListOf(
        PaymentRecord("9876543210", "15 Nov 2025", 35000.0, "Net Banking", "Successful"),
        PaymentRecord("8765432109", "10 Aug 2025", 25000.0, "UPI (GooglePay)", "Successful")
    )

    private lateinit var adapter: PaymentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fees)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        tvTotalFees = findViewById(R.id.tvTotalFees)
        tvPaidAmount = findViewById(R.id.tvPaidAmount)
        tvPendingAmount = findViewById(R.id.tvPendingAmount)
        progressFee = findViewById(R.id.progressFee)
        btnPayNow = findViewById(R.id.btnPayNow)
        rvPaymentHistory = findViewById(R.id.rvPaymentHistory)

        rvPaymentHistory.layoutManager = LinearLayoutManager(this)
        adapter = PaymentAdapter(paymentHistory)
        rvPaymentHistory.adapter = adapter

        updateUI()

        btnPayNow.setOnClickListener {
            if (pendingAmount <= 0) {
                Toast.makeText(this, "All dues are already cleared!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            AlertDialog.Builder(this)
                .setTitle("Confirm Fee Payment")
                .setMessage("Proceed to pay pending dues of ₹ %.0f?".format(pendingAmount))
                .setPositiveButton("Pay Now") { _, _ ->
                    val txId = (1000000000L..9999999999L).random().toString()
                    val currentDate = android.text.format.DateFormat.format("dd MMM yyyy", java.util.Date()).toString()
                    val paidNow = pendingAmount

                    paidAmount += paidNow
                    pendingAmount = 0.0

                    paymentHistory.add(0, PaymentRecord(txId, currentDate, paidNow, "UPI / Card", "Successful"))
                    adapter.notifyDataSetChanged()
                    updateUI()

                    Toast.makeText(this, "Payment of ₹ %.0f successful! (TXN: $txId)".format(paidNow), Toast.LENGTH_LONG).show()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    private fun updateUI() {
        tvTotalFees.text = "₹ %.0f".format(totalFees)
        tvPaidAmount.text = "₹ %.0f".format(paidAmount)
        tvPendingAmount.text = "₹ %.0f".format(pendingAmount)

        val percent = if (totalFees > 0) ((paidAmount * 100.0) / totalFees).toInt() else 100
        progressFee.progress = percent

        if (pendingAmount <= 0) {
            btnPayNow.text = "DUE CLEARED (₹ 0)"
            btnPayNow.isEnabled = false
            btnPayNow.alpha = 0.6f
        } else {
            btnPayNow.text = "PAY NOW (₹ %.0f)".format(pendingAmount)
            btnPayNow.isEnabled = true
            btnPayNow.alpha = 1.0f
        }
    }
}
