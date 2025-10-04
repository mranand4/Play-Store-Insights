package com.shivansh.pojo

import java.util.Date

data class Review(
    val comment: String,
    val rating: Short,
    val reviewDate: Date
)