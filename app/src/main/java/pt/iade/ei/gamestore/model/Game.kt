package pt.iade.ei.gamestore.model

import java.io.Serializable

data class Game(
    val id: String,
    val name: String,
    val companyName: String,
    val description: String,
    val backgroundImageUrl: String,
    val headerImageUrl: String,
    val purchasableItems: List<PurchasableItem>
) : Serializable