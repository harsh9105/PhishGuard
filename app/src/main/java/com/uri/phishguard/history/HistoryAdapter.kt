package com.uri.phishguard.history

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.uri.phishguard.R
import com.uri.phishguard.data.local.ScanHistoryEntity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Adapter for local scan history.
 *
 * Notes for interviews:
 * - `ListAdapter` + `DiffUtil` makes updates efficient and smooth.
 * - Click callback is injected so the adapter stays UI-only.
 */
class HistoryAdapter(
    private val onItemClick: (ScanHistoryEntity) -> Unit,
) : ListAdapter<ScanHistoryEntity, HistoryAdapter.HistoryViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.history_item, parent, false)
        return HistoryViewHolder(view, onItemClick)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class HistoryViewHolder(
        itemView: View,
        private val onItemClick: (ScanHistoryEntity) -> Unit,
    ) : RecyclerView.ViewHolder(itemView) {

        private val tvVerdict: TextView = itemView.findViewById(R.id.tvVerdict)
        private val tvTime: TextView = itemView.findViewById(R.id.tvTime)
        private val tvMessagePreview: TextView = itemView.findViewById(R.id.tvMessagePreview)
        private val tvReasonPreview: TextView = itemView.findViewById(R.id.tvReasonPreview)
        private val viewVerdictIndicator: View = itemView.findViewById(R.id.viewVerdictIndicator)

        fun bind(item: ScanHistoryEntity) {
            val ctx = itemView.context

            val verdictText = if (item.isScam) "SCAM DETECTED" else "SAFE MESSAGE"
            val verdictColor = if (item.isScam) {
                ContextCompat.getColor(ctx, R.color.danger_red)
            } else {
                ContextCompat.getColor(ctx, R.color.cyber_green)
            }

            tvVerdict.text = verdictText
            tvVerdict.setTextColor(verdictColor)
            viewVerdictIndicator.setBackgroundColor(verdictColor)

            tvTime.text = formatEpochMillis(ctx, item.scannedAtEpochMillis)

            tvMessagePreview.text = item.messageText.ifBlank { "No message stored." }
            tvReasonPreview.text = item.reasoning.ifBlank { "No reasoning stored." }

            itemView.setOnClickListener { onItemClick(item) }
        }

        private fun formatEpochMillis(ctx: android.content.Context, epochMillis: Long): String {
            // Cyber theme: show a concise local timestamp (useful when comparing scan attempts).
            // Use SimpleDateFormat to avoid relying on java.time desugaring.
            val formatter = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
            return formatter.format(Date(epochMillis))
        }
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<ScanHistoryEntity>() {
            override fun areItemsTheSame(oldItem: ScanHistoryEntity, newItem: ScanHistoryEntity): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: ScanHistoryEntity, newItem: ScanHistoryEntity): Boolean {
                return oldItem == newItem
            }
        }
    }
}

