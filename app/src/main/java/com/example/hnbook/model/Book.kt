package com.example.hnbook.model

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
class Book (
    val id: Int,
    val title: String,
    val author: String,
    val price: Double,
    val description: String? = null, // Có thể null và có giá trị mặc định
    val imageUrl: String = ""
) : Parcelable