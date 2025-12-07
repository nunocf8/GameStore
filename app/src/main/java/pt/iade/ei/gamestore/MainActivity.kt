package pt.iade.ei.gamestore

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import pt.iade.ei.gamestore.controller.GameController
import pt.iade.ei.gamestore.model.Game
import pt.iade.ei.gamestore.ui.theme.GameStoreTheme
import pt.iade.ei.gamestore.ui.view.MainScreen

const val EXTRA_GAME = "extra_game"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val controller = GameController()


        val gamesList = controller.getAllGames()

        val companyName = gamesList.first().companyName

        setContent {
            GameStoreTheme {
                MainScreen(
                    companyName = companyName,
                    games = gamesList,
                    activityContext = this
                )
            }
        }
    }
}


fun navigateToDetail(context: Context, game: Game) {
    val intent = Intent(context, GameDetailActivity::class.java).apply {
        putExtra(EXTRA_GAME, game)
    }
    context.startActivity(intent)
}