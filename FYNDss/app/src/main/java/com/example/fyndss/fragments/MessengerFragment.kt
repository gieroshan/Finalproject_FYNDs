package com.example.fyndss.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.fyndss.R
import com.example.fyndss.activities.MessengerActivity
import com.example.fyndss.adapters.ConversationAdapter
import com.example.fyndss.models.Conversation
import java.util.*

class MessengerFragment : Fragment() {
    
    private lateinit var rvConversations: RecyclerView
    private lateinit var tvEmpty: TextView
    private lateinit var conversationAdapter: ConversationAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_messenger, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        initViews(view)
        setupRecyclerView()
        loadConversations()
    }
    
    private fun initViews(view: View) {
        rvConversations = view.findViewById(R.id.rvConversations)
        tvEmpty = view.findViewById(R.id.tvEmpty)
    }
    
    private fun setupRecyclerView() {
        conversationAdapter = ConversationAdapter(emptyList()) { conversation ->
            val intent = Intent(requireContext(), MessengerActivity::class.java)
            intent.putExtra("seller_id", conversation.sellerId)
            intent.putExtra("seller_name", conversation.sellerName)
            startActivity(intent)
        }
        rvConversations.layoutManager = LinearLayoutManager(requireContext())
        rvConversations.adapter = conversationAdapter
    }
    
    private fun loadConversations() {
        // For now, show empty conversations
        val conversations = emptyList<Conversation>()
        if (conversations.isEmpty()) {
            tvEmpty.visibility = View.VISIBLE
            rvConversations.visibility = View.GONE
        } else {
            tvEmpty.visibility = View.GONE
            rvConversations.visibility = View.VISIBLE
            conversationAdapter = ConversationAdapter(conversations) { conversation ->
                val intent = Intent(requireContext(), MessengerActivity::class.java)
                intent.putExtra("seller_id", conversation.sellerId)
                intent.putExtra("seller_name", conversation.sellerName)
                startActivity(intent)
            }
            rvConversations.adapter = conversationAdapter
        }
    }
    
    override fun onResume() {
        super.onResume()
        loadConversations()
    }
}
