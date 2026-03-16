package com.interview.yral.backend.dto

data class VideoInteraction(
    var likes: Int = 0,
    var comments: MutableList<String> = mutableListOf()
)