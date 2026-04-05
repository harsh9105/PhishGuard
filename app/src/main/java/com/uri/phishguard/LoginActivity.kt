package com.uri.phishguard
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class LoginActivity : AppCompatActivity() {

    private var isLoginMode = true // Check karne ke liye ki user Login page pe hai ya Register pe

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
        supportActionBar?.hide() // Upar ki title bar hide karne ke liye

        // UI Views ko find karna
        val tabLogin = findViewById<TextView>(R.id.tabLogin)
        val tabRegister = findViewById<TextView>(R.id.tabRegister)
        val btnAction = findViewById<Button>(R.id.btnAction)
        val etPhone = findViewById<TextInputEditText>(R.id.etPhone)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)

        // "Log In" Tab par click karne par
        tabLogin.setOnClickListener {
            isLoginMode = true

            // UI Change: Login ko highlight karo
            tabLogin.setBackgroundResource(R.drawable.bg_button)
            tabLogin.setTextColor(Color.WHITE)

            // Register ko normal karo
            tabRegister.setBackgroundColor(Color.TRANSPARENT)
            tabRegister.setTextColor(resources.getColor(R.color.login_blue))

            btnAction.text = "Log In"
        }

        // "Register" Tab par click karne par
        tabRegister.setOnClickListener {
            isLoginMode = false

            // UI Change: Register ko highlight karo
            tabRegister.setBackgroundResource(R.drawable.bg_button)
            tabRegister.setTextColor(Color.WHITE)

            // Login ko normal karo
            tabLogin.setBackgroundColor(Color.TRANSPARENT)
            tabLogin.setTextColor(resources.getColor(R.color.login_blue))

            btnAction.text = "Register Now"
        }

        // Main Action Button (Log In / Register) click
        btnAction.setOnClickListener {
            val phone = etPhone.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (phone.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter Phone and Password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (isLoginMode) {
                // TODO: Aage chal kar yahan SQLite Database check lagayenge
                Toast.makeText(this, "Logging in...", Toast.LENGTH_SHORT).show()

                // Temporary direct to MainActivity
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish() // Login page close kardo taaki back dabane par wapas na aaye
            } else {
                // TODO: Aage chal kar yahan SQLite mein save karenge
                Toast.makeText(this, "Registering account...", Toast.LENGTH_SHORT).show()
            }
        }
    }
}