package com.uri.phishguard
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// Data Class: Ek tip mein kya kya hoga
data class CyberTip(val title: String, val description: String, val icon: String)

class CyberTipsAdapter(private val tipsList: List<CyberTip>) :
    RecyclerView.Adapter<CyberTipsAdapter.TipViewHolder>() {

    // View Holder: XML elements ko dhoondhne ke liye
    class TipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTipIcon: TextView = itemView.findViewById(R.id.tvTipIcon)
        val tvTipTitle: TextView = itemView.findViewById(R.id.tvTipTitle)
        val tvTipDescription: TextView = itemView.findViewById(R.id.tvTipDescription)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        // item_cyber_tip.xml ko yahan load karte hain
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cyber_tip, parent, false)
        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        // Data ko views me set karna
        val currentTip = tipsList[position]
        holder.tvTipIcon.text = currentTip.icon
        holder.tvTipTitle.text = currentTip.title
        holder.tvTipDescription.text = currentTip.description
    }

    override fun getItemCount(): Int {
        return tipsList.size
    }
}