package pt.iade.ei.gamestore.controller

import pt.iade.ei.gamestore.model.PurchasableItem
import java.util.Locale

class GameDetailController {

    fun processPurchase(item: PurchasableItem): String {
        val priceFormatted = String.format(Locale.US, "%.2f", item.price)
        return "Acabou de comprar o item ${item.name} por $$priceFormatted"
    }
}