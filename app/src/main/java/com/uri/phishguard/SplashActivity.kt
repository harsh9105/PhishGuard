package com.uri.phishguard
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Tumhari layout file ka naam 'splash.xml' hai
        setContentView(R.layout.splash)

        // Title bar hide karne ke liye
        supportActionBar?.hide()

        // 2 Second ke baad Login Screen par bhejega
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish() // Taki user back dabane par wapas splash par na aaye
        }, 2000)
    }
}