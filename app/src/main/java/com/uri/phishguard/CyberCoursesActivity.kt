package com.uri.phishguard
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CyberCoursesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cyber_courses)
        supportActionBar?.hide()

        val btnBackCourses = findViewById<TextView>(R.id.btnBackCourses)
        btnBackCourses.setOnClickListener {
            finish()
        }

        // Hardcoded YouTube Course Links
        val coursesData = listOf(
            CyberCourse(
                title = "Cyber Security Full Course",
                author = "Simplilearn",
                videoUrl = "https://www.youtube.com/watch?v=inWWhr5tnEA"
            ),
            CyberCourse(
                title = "Ethical Hacking in 12 Hours",
                author = "The Cyber Mentor",
                videoUrl = "https://www.youtube.com/watch?v=3Kq1MIfTWCE"
            ),
            CyberCourse(
                title = "Phishing Attacks Explained",
                author = "IBM Technology",
                videoUrl = "https://www.youtube.com/watch?v=Y7zNlEMPmI4"
            ),
            CyberCourse(
                title = "How to Create Strong Passwords",
                author = "Google Help",
                videoUrl = "https://www.youtube.com/watch?v=3Kq1MIfTWCE" // Dummy link for demo
            ),
            CyberCourse(
                title = "What is Malware?",
                author = "Kaspersky",
                videoUrl = "https://www.youtube.com/watch?v=sW-K2hR1v2g"
            )
        )

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewCourses)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val adapter = CyberCoursesAdapter(coursesData)
        recyclerView.adapter = adapter
    }
}