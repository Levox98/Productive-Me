package com.levox.productiveme.domain.model

data class Task(
    val id: Int = 0,
    val name: String,
    val startTime: Long,
    val endTime: Long? = null
)
