package pt.iade.ei.gamestore.ui.view

import android.content.Context
import android.content.res.Configuration
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import pt.iade.ei.gamestore.model.Game
import pt.iade.ei.gamestore.model.GameStoreDataSource
import pt.iade.ei.gamestore.navigateToDetail
import pt.iade.ei.gamestore.ui.component.BottomBar
import pt.iade.ei.gamestore.ui.component.GameCard
import pt.iade.ei.gamestore.ui.theme.GameStoreTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    companyName: String,
    games: List<Game>,
    activityContext: Context
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = companyName,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    )
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.Notifications, contentDescription = "Notificações")
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.Settings, contentDescription = "Definições")
                    }
                }
            )
        },
        bottomBar = {
            BottomBar()
        }
    ) { paddingValues ->
        LazyColumn(contentPadding = paddingValues, modifier = Modifier.fillMaxSize()) {
            items(games) { game ->
                GameCard(
                    game = game,
                    onGameClick = { selectedGame ->
                        navigateToDetail(activityContext, selectedGame)
                    }
                )
            }
        }
    }
}


@Preview(
    showBackground = true,
    showSystemUi = true,
    device = "id:pixel_5",
    uiMode = Configuration.UI_MODE_NIGHT_NO
)
@Composable
fun MainScreenPreview() {
    GameStoreTheme {
        MainScreen(
            companyName = "Titanium Games",
            games = GameStoreDataSource.allGames,
            activityContext = LocalContext.current
        )
    }
}