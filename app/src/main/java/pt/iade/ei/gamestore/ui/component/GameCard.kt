package pt.iade.ei.gamestore.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pt.iade.ei.gamestore.model.Game
import pt.iade.ei.gamestore.model.GameStoreDataSource
import pt.iade.ei.gamestore.ui.theme.GameStoreTheme

@Composable
fun GameCard(game: Game, onGameClick: (Game) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .height(220.dp)
            .clickable { onGameClick(game) }
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.BottomStart
        ) {

            GameImage(
                imageUrl = game.backgroundImageUrl,
                contentDescription = game.name,
                contentScale = ContentScale.Crop,
                alignment = Alignment.TopCenter,
                modifier = Modifier.matchParentSize()
            )


            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0x60000000))
            )

            Text(
                text = game.name,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GameCardPreview() {
    GameStoreTheme {
        GameCard(
            game = GameStoreDataSource.allGames.first(),
            onGameClick = {}
        )
    }
}