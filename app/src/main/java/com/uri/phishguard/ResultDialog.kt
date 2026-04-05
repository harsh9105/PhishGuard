package com.uri.phishguard
import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.widget.Button
import android.widget.TextView

class ResultDialog(context: Context) : Dialog(context) {
    init {
        // ERROR FIXED: Changed to result_dialog
        setContentView(R.layout.result_dialog)
        window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
    }

    fun showResult(isScam: Boolean, reason: String) {
        val tvStatus = findViewById<TextView>(R.id.tvStatus)
        val tvReason = findViewById<TextView>(R.id.tvReason)
        val btnClose = findViewById<Button>(R.id.btnClose)

        if (isScam) {
            tvStatus.text = "🚨 SCAM DETECTED"
            tvStatus.setTextColor(Color.RED)
        } else {
            tvStatus.text = "✅ SAFE MESSAGE"
            tvStatus.setTextColor(Color.GREEN)
        }

        tvReason.text = reason
        btnClose.setOnClickListener { dismiss() }
        show()
    }
}