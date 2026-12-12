package game

import pt.isel.canvas.*

// dimensões da janela do jogo
const val GAME_WIDTH = 700
const val GAME_HEIGHT = 500

// número de atualizações do jogo por segundo
const val FPS = 70

fun main() {
    // vamos começar o jogo
    onStart {
        // cria a janela com o tamanho e a cor de fundo definidos
        val canvas = Canvas(GAME_WIDTH, GAME_HEIGHT, BLACK)
        var game = createGame()
        canvas.draw(game)

        // Atualiza o estado do jogo aproximadamente 70 vezes por segundo       
        canvas.onTimeProgress(1000 / FPS) {
           if (!game.over && !game.win) {
                game = updateGame(game, canvas.mouse.x)
            }

            canvas.erase()
            canvas.draw(game)
        }

        // O clique do rato dispara um projétil.
        canvas.onMouseDown {
            game = fireShip(game)
        }

        // A barra de espaços também dispara um projétil.
        canvas.onKeyPressed { key ->
            if (key.text == " ") {
                game = fireShip(game)
            }
        }
    }
}
