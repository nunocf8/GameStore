package pt.iade.ei.gamestore.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pt.iade.ei.gamestore.model.GameStoreDataSource
import pt.iade.ei.gamestore.model.PurchasableItem
import pt.iade.ei.gamestore.ui.theme.GameStoreTheme
import java.util.Locale

@Composable
fun ItemBottomSheetContent(item: PurchasableItem, onBuyClick: (PurchasableItem) -> Unit) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = item.name,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Row(verticalAlignment = Alignment.Top) {
            GameImage(
                imageUrl = item.imageUrl,
                contentDescription = item.name,
                contentScale = ContentScale.Crop,
                alignment = Alignment.Center,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp))
            )

            Spacer(Modifier.width(16.dp))

            Text(
                text = item.fullDescription,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val priceFormatted = String.format(Locale.US, "%.2f", item.price)
            Text(
                text = "$$priceFormatted",
                style = MaterialTheme.typography.headlineMedium
            )

            Button(
                onClick = { onBuyClick(item) },
                modifier = Modifier.height(48.dp)
            ) {
                Text("Buy with 1-click")
            }
        }
        Spacer(Modifier.height(32.dp))
    }
}


@Preview(showBackground = true)
@Composable
fun ItemBottomSheetContentPreview() {
    GameStoreTheme {
        ItemBottomSheetContent(
            item = GameStoreDataSource.allGames.first().purchasableItems.first(),
            onBuyClick = {}
        )
    }
}