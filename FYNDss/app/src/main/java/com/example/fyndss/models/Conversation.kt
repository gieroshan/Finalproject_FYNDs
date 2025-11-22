package com.example.fyndss.models

data class Conversation(
    val id: String,
    val sellerId: String,
    val sellerName: String,
    val lastMessage: String,
    val timestamp: Long
)
