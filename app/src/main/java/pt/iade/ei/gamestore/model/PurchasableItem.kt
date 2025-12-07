package pt.iade.ei.gamestore.model

import java.io.Serializable

data class PurchasableItem(
    val id: String,
    val name: String,
    val description: String,
    val fullDescription: String,
    val price: Double,
    val imageUrl: String
) : Serializable

