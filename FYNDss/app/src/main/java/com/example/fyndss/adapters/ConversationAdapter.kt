package com.example.fyndss.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.fyndss.R
import com.example.fyndss.models.Conversation
import java.text.SimpleDateFormat
import java.util.*

class ConversationAdapter(
    private val conversations: List<Conversation>,
    private val onConversationClick: (Conversation) -> Unit
) : RecyclerView.Adapter<ConversationAdapter.ConversationViewHolder>() {
    
    inner class ConversationViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvSellerName: TextView = itemView.findViewById(R.id.tvSellerName)
        val tvLastMessage: TextView = itemView.findViewById(R.id.tvLastMessage)
        val tvTime: TextView = itemView.findViewById(R.id.tvTime)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ConversationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_conversation, parent, false)
        return ConversationViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: ConversationViewHolder, position: Int) {
        val conversation = conversations[position]
        holder.tvSellerName.text = conversation.sellerName
        holder.tvLastMessage.text = conversation.lastMessage
        val timeFormat = SimpleDateFormat("hh:mm a", Locale.getDefault())
        holder.tvTime.text = timeFormat.format(Date(conversation.timestamp))
        
        holder.itemView.setOnClickListener {
            onConversationClick(conversation)
        }
    }
    
    override fun getItemCount() = conversations.size
}
