package com.rizky.prak7

import com.google.gson.annotations.SerializedName

data class Book(
    val title: String?,
    val releaseDate: String?,
    val description: String?,
    val author: String?,
    val pages: Int?,
    @SerializedName("cover")
    val imageUrl: String?
)
