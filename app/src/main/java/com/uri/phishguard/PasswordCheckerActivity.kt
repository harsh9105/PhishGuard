package com.uri.phishguard
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class PasswordCheckerActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.password_checker)

        supportActionBar?.hide()

        // Views ko dhoondhna
        val btnBack = findViewById<TextView>(R.id.btnBack)
        val etPasswordInput = findViewById<TextInputEditText>(R.id.etPasswordInput)
        val progressBarStrength = findViewById<ProgressBar>(R.id.progressBarStrength)
        val tvStrengthLabel = findViewById<TextView>(R.id.tvStrengthLabel)

        val ruleLength = findViewById<TextView>(R.id.ruleLength)
        val ruleUppercase = findViewById<TextView>(R.id.ruleUppercase)
        val ruleNumber = findViewById<TextView>(R.id.ruleNumber)
        val ruleSpecial = findViewById<TextView>(R.id.ruleSpecial)

        // Back button ka logic
        btnBack.setOnClickListener {
            finish() // Activity close karke wapas Dashboard par le jayega
        }

        // Jaise hi user type karega, yeh code chalega
        etPasswordInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                val password = s.toString()
                var score = 0

                // Rule 1: Length check (Kam se kam 8 characters)
                if (password.length >= 8) {
                    score += 25
                    updateRuleText(ruleLength, true, "At least 8 characters")
                } else {
                    updateRuleText(ruleLength, false, "At least 8 characters")
                }

                // Rule 2: Uppercase check
                if (password.any { it.isUpperCase() }) {
                    score += 25
                    updateRuleText(ruleUppercase, true, "Contains uppercase letter")
                } else {
                    updateRuleText(ruleUppercase, false, "Contains uppercase letter")
                }

                // Rule 3: Number check
                if (password.any { it.isDigit() }) {
                    score += 25
                    updateRuleText(ruleNumber, true, "Contains a number")
                } else {
                    updateRuleText(ruleNumber, false, "Contains a number")
                }

                // Rule 4: Special character check
                val specialCharRegex = "[!@#\$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?]+".toRegex()
                if (password.contains(specialCharRegex)) {
                    score += 25
                    updateRuleText(ruleSpecial, true, "Contains a special character")
                } else {
                    updateRuleText(ruleSpecial, false, "Contains a special character")
                }

                // Score ke hisaab se Progress Bar aur Text update karna
                progressBarStrength.progress = score
                when {
                    score == 0 -> {
                        tvStrengthLabel.text = "Strength: None"
                        tvStrengthLabel.setTextColor(Color.parseColor("#8B949E")) // Grey
                        progressBarStrength.progressTintList = ColorStateList.valueOf(Color.parseColor("#8B949E"))
                    }
                    score <= 50 -> {
                        tvStrengthLabel.text = "Strength: Weak"
                        tvStrengthLabel.setTextColor(Color.parseColor("#F85149")) // Red
                        progressBarStrength.progressTintList = ColorStateList.valueOf(Color.parseColor("#F85149"))
                    }
                    score == 75 -> {
                        tvStrengthLabel.text = "Strength: Medium"
                        tvStrengthLabel.setTextColor(Color.parseColor("#FFC107")) // Yellow
                        progressBarStrength.progressTintList = ColorStateList.valueOf(Color.parseColor("#FFC107"))
                    }
                    score == 100 -> {
                        tvStrengthLabel.text = "Strength: Strong 🛡️"
                        tvStrengthLabel.setTextColor(Color.parseColor("#1DB954")) // Green
                        progressBarStrength.progressTintList = ColorStateList.valueOf(Color.parseColor("#1DB954"))
                    }
                }
            }
        })
    }

    // Yeh function Rules (Requirements) ke text aur color update karta hai
    private fun updateRuleText(textView: TextView, isMet: Boolean, text: String) {
        if (isMet) {
            textView.text = "✅ $text"
            textView.setTextColor(Color.parseColor("#1DB954")) // Green
        } else {
            textView.text = "❌ $text"
            textView.setTextColor(Color.parseColor("#F85149")) // Red
        }
    }
}