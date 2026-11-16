package game

import pt.isel.canvas.*

const val GAME_WIDTH = 700
const val GAME_HEIGHT = 500
const val FPS = 70

fun main() {
    onStart {
        val canvas = Canvas(GAME_WIDTH, GAME_HEIGHT, BLACK)

        var game = createGame()

        canvas.draw(game)

        canvas.onTimeProgress(1000 / FPS) {
            if (!game.over) {
                game = updateGame(game, canvas.mouse.x)
            }

            canvas.erase()
            canvas.draw(game)
        }

        canvas.onMouseDown {
            game = fireShip(game)
        }
    }

    onFinish {
    }
}