package com.uri.phishguard
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment

class ContactFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_contact, container, false)

        val btnCallNow = view.findViewById<Button>(R.id.btnCallNow)
        val cardEmail = view.findViewById<CardView>(R.id.cardEmail)

        // 1930 Cybercrime Helpline par call karne ke liye Intent
        btnCallNow.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:1930")
            startActivity(intent)
        }

        // Email bhejne ke liye Intent
        cardEmail.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO)
            intent.data = Uri.parse("mailto:support@phishguard.in")
            intent.putExtra(Intent.EXTRA_SUBJECT, "Need Help with PhishGuard")
            startActivity(intent)
        }

        return view
    }
}