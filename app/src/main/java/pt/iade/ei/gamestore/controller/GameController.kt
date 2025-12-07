package pt.iade.ei.gamestore.controller

import pt.iade.ei.gamestore.model.Game
import pt.iade.ei.gamestore.model.GameStoreDataSource

class GameController {

    fun getAllGames(): List<Game> {
        return GameStoreDataSource.allGames
    }
}