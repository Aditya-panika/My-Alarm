package com.example.myalarm

data class Alarm(
    val id: Int,
    val timeInMillis: Long,
    var isEnabled: Boolean
)
