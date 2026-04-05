package com.uri.phishguard
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CyberTipsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cyber_tips)
        supportActionBar?.hide()

        // Back button
        val btnBackTips = findViewById<TextView>(R.id.btnBackTips)
        btnBackTips.setOnClickListener {
            finish()
        }

        // Hardcoded 5-6 Tips (Backend ki zarurat nahi)
        val tipsData = listOf(
            CyberTip("Beware of Phishing", "Don't click on unverified links in SMS or Emails claiming you won a lottery or your bank account is blocked.", "🎣"),
            CyberTip("Use Strong Passwords", "Combine uppercase, lowercase, numbers, and symbols. Don't use your name or DOB.", "🔑"),
            CyberTip("Enable 2FA", "Always turn on Two-Factor Authentication for your email, banking, and social media accounts.", "📱"),
            CyberTip("Avoid Public Wi-Fi", "Never make online transactions or open banking apps while connected to free public Wi-Fi.", "📶"),
            CyberTip("Keep Apps Updated", "Always keep your phone OS and apps updated to get the latest security patches.", "🔄"),
            CyberTip("Check HTTPS", "Before entering passwords on a website, ensure the URL starts with 'https://' and has a padlock icon.", "🔒")
        )

        // RecyclerView ko Setup karna
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewTips)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Adapter ko List dekar RecyclerView mein set karna
        val adapter = CyberTipsAdapter(tipsData)
        recyclerView.adapter = adapter
    }
}