package pt.iade.ei.gamestore.ui.view

import android.content.Context
import android.content.res.Configuration
import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pt.iade.ei.gamestore.model.Game
import pt.iade.ei.gamestore.model.GameStoreDataSource
import pt.iade.ei.gamestore.model.PurchasableItem
import pt.iade.ei.gamestore.ui.component.DetailItemCard
import pt.iade.ei.gamestore.ui.component.GameImage
import pt.iade.ei.gamestore.ui.component.ItemBottomSheetContent
import pt.iade.ei.gamestore.ui.theme.GameStoreTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameDetailScreen(
    game: Game,
    activityContext: Context,
    onBuyItem: (PurchasableItem) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var showBottomSheet by remember { mutableStateOf(false) }
    var selectedItem by remember { mutableStateOf<PurchasableItem?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(game.name) },
                navigationIcon = {
                    IconButton(onClick = { (activityContext as ComponentActivity).finish() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.FavoriteBorder, contentDescription = "Favoritar")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(contentPadding = paddingValues) {
            item { GameHeaderSection(game) }

            item {
                Text(
                    text = "Purchasable Items",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(16.dp, 8.dp)
                )
            }

            items(game.purchasableItems) { item ->
                DetailItemCard(
                    item = item,
                    onItemClick = { clickedItem ->
                        selectedItem = clickedItem
                        showBottomSheet = true
                    }
                )
            }
        }
    }

    if (showBottomSheet && selectedItem != null) {
        ModalBottomSheet(
            onDismissRequest = { showBottomSheet = false },
            sheetState = sheetState
        ) {
            ItemBottomSheetContent(
                item = selectedItem!!,
                onBuyClick = { itemToBuy ->
                    showBottomSheet = false
                    onBuyItem(itemToBuy)
                }
            )
        }
    }
}

@Composable
fun GameHeaderSection(game: Game) {
    Row(modifier = Modifier.padding(16.dp)) {
        GameImage(
            imageUrl = game.headerImageUrl,
            contentDescription = game.name,
            contentScale = ContentScale.Crop,
            alignment = Alignment.TopCenter,
            modifier = Modifier
                .size(100.dp)
                .clip(RoundedCornerShape(8.dp))
        )

        Spacer(Modifier.width(16.dp))

        Text(
            text = game.description,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f)
        )
    }
}


@Preview(
    showBackground = true,
    showSystemUi = true,
    device = "id:pixel_5",
    uiMode = Configuration.UI_MODE_NIGHT_NO
)
@Composable
fun GameDetailScreenPreview() {
    GameStoreTheme {
        GameDetailScreen(
            game = GameStoreDataSource.allGames.first(),
            activityContext = LocalContext.current,
            onBuyItem = {}
        )
    }
}