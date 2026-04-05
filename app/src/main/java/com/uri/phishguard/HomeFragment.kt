package com.uri.phishguard
import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.cardview.widget.CardView
import androidx.fragment.app.Fragment
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textfield.TextInputEditText

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        // 1. Password Check logic
        val cardPassword = view.findViewById<CardView>(R.id.cardPassword)
        cardPassword.setOnClickListener {
            val intent = Intent(requireContext(), PasswordCheckerActivity::class.java)
            startActivity(intent)
        }

        // 2. Cyber Tips logic
        val cardTips = view.findViewById<CardView>(R.id.cardTips)
        cardTips.setOnClickListener {
            val intent = Intent(requireContext(), CyberTipsActivity::class.java)
            startActivity(intent)
        }

        // 3. Cyber Courses logic
        val cardCourses = view.findViewById<CardView>(R.id.cardCourses)
        cardCourses.setOnClickListener {
            val intent = Intent(requireContext(), CyberCoursesActivity::class.java)
            startActivity(intent)
        }

        // 4. AI Scanner Popup Logic (Dono button par same popup khulega)
        val fabQuickScan = view.findViewById<FloatingActionButton>(R.id.fabQuickScan)
        val cardScanner = view.findViewById<CardView>(R.id.cardScanner)

        fabQuickScan.setOnClickListener { showScannerDialog() }
        cardScanner.setOnClickListener { showScannerDialog() }

        return view
    }

    // Input Dialog dikhane ka function
    private fun showScannerDialog() {
        val dialog = Dialog(requireContext())
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.dialog_scanner_input)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.window?.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)

        val btnCancel = dialog.findViewById<TextView>(R.id.btnCancelScan)
        val btnScan = dialog.findViewById<Button>(R.id.btnStartScan)
        val etInput = dialog.findViewById<TextInputEditText>(R.id.etScannerInput)

        btnCancel.setOnClickListener { dialog.dismiss() }

        btnScan.setOnClickListener {
            val text = etInput.text.toString().trim()
            if (text.isEmpty()) {
                Toast.makeText(requireContext(), "Please paste some text first", Toast.LENGTH_SHORT).show()
            } else {
                dialog.dismiss()
                processMockScan(text) // Scan process start
            }
        }
        dialog.show()
    }

    // 2 Second ka Fake Loading aur Result
    private fun processMockScan(text: String) {
        Toast.makeText(requireContext(), "AI is analyzing... please wait.", Toast.LENGTH_LONG).show()

        // Handler se 2 second (2000ms) ka delay lagaya
        Handler(Looper.getMainLooper()).postDelayed({
            showResultDialog(text)
        }, 2000)
    }

    // Result Dialog dikhane ka function
    private fun showResultDialog(scannedText: String) {
        val dialog = Dialog(requireContext())
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.dialog_scanner_result)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.window?.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)

        val tvIcon = dialog.findViewById<TextView>(R.id.tvResultIcon)
        val tvTitle = dialog.findViewById<TextView>(R.id.tvResultTitle)
        val tvReason = dialog.findViewById<TextView>(R.id.tvResultReason)
        val btnClose = dialog.findViewById<Button>(R.id.btnCloseResult)

        // Mock Logic: Agar text chota hai toh SAFE, warna SCAM
        if (scannedText.length < 15) {
            tvIcon.text = "✅"
            tvIcon.backgroundTintList = requireContext().getColorStateList(R.color.cyber_green)
            tvTitle.text = "Looks Safe!"
            tvTitle.setTextColor(requireContext().getColor(R.color.cyber_green))
            tvReason.text = "AI did not find any suspicious patterns in this text."
        } else {
            tvIcon.text = "⚠️"
            tvIcon.backgroundTintList = requireContext().getColorStateList(R.color.danger_red)
            tvTitle.text = "Phishing Scam Detected!"
            tvTitle.setTextColor(requireContext().getColor(R.color.danger_red))
            tvReason.text = "This message matches patterns used by scammers to steal data. Do not interact with it."
        }

        btnClose.setOnClickListener { dialog.dismiss() }
        dialog.show()
    }
}