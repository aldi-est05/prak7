package com.kemas7.prak7

import com.google.gson.annotations.SerializedName
import java.io.Serializable // Wajib ditambahkan

data class Book(
    val title: String?,
    val originalTitle: String?,

    @SerializedName("release") // Field dari API
    val releaseDate: String?,

    @SerializedName("description") // Field dari API
    val descriptionText: String?,
    @SerializedName("cover")
    val coverImageUrl: String?
) : Serializable // Wajib ditambahkan