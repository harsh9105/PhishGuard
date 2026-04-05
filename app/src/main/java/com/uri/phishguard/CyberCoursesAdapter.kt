package com.uri.phishguard
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// Data Class for a Course
data class CyberCourse(val title: String, val author: String, val videoUrl: String)

class CyberCoursesAdapter(private val coursesList: List<CyberCourse>) :
    RecyclerView.Adapter<CyberCoursesAdapter.CourseViewHolder>() {

    class CourseViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCourseTitle: TextView = itemView.findViewById(R.id.tvCourseTitle)
        val tvCourseAuthor: TextView = itemView.findViewById(R.id.tvCourseAuthor)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cyber_course, parent, false)
        return CourseViewHolder(view)
    }

    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
        val currentCourse = coursesList[position]
        holder.tvCourseTitle.text = currentCourse.title
        holder.tvCourseAuthor.text = currentCourse.author

        // Click Event: Open YouTube link using Intent
        holder.itemView.setOnClickListener {
            val context = holder.itemView.context
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(currentCourse.videoUrl))
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return coursesList.size
    }
}