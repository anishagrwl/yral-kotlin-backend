package com.interview.yral.backend.dto

data class ResponseDTO<T>(
    val success: Boolean,
    val message: String,
    val data: T? = null,
    val page: Int,
    val size: Int,
    val total: Int,
)