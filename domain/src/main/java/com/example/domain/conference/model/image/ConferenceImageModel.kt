package com.example.domain.conference.model.image

data class ConferenceImageModel(
    val id: String,
    val url: String,
    val preview: String,
    val placeholderColor : String?,
    val width: Int,
    val height: Int
)