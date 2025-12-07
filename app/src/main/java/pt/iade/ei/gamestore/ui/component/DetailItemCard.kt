package pt.iade.ei.gamestore.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pt.iade.ei.gamestore.model.GameStoreDataSource
import pt.iade.ei.gamestore.model.PurchasableItem
import pt.iade.ei.gamestore.ui.theme.GameStoreTheme
import java.util.Locale

@Composable
fun DetailItemCard(item: PurchasableItem, onItemClick: (PurchasableItem) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onItemClick(item) }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        GameImage(
            imageUrl = item.imageUrl,
            contentDescription = item.name,
            contentScale = ContentScale.Crop,
            alignment = Alignment.Center,
            modifier = Modifier
                .size(70.dp)
                .clip(RoundedCornerShape(8.dp))
        )

        Spacer(Modifier.width(16.dp))


        Column(modifier = Modifier.weight(1f)) {
            Text(item.name, fontWeight = FontWeight.Bold)
            Text(
                item.description,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2
            )
        }

        val priceFormatted = String.format(Locale.US, "%.2f", item.price)
        Text(
            text = "$$priceFormatted",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 16.dp)
        )
    }
}


@Preview(showBackground = true)
@Composable
fun DetailItemCardPreview() {
    GameStoreTheme {

        DetailItemCard(
            item = GameStoreDataSource.allGames.first().purchasableItems.first(),
            onItemClick = {}
        )
    }
}