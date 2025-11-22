package com.example.fyndss.models

data class Message(
    val id: String,
    val senderId: String,
    val receiverId: String,
    val message: String,
    val timestamp: Long,
    val isFromBuyer: Boolean
)
