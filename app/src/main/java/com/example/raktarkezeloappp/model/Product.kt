package com.example.raktarkezeloappp.model

import com.google.firebase.firestore.Exclude

data class Product(
    @get:Exclude var id: String = "",
    val title: String = "",
    val price: Int = 0,
    val category: String = "",
    val quantity: Int = 0
)