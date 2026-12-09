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
        val canvas = Canvas(GAME_WIDTH, GAME_HEIGHT, 0x060317)
        var game = createGame()
        canvas.draw(game)

        // atualiza o jogo a cada intervalo de tempo
        canvas.onTimeProgress(1000 / FPS) {

            // atualiza o estado do jogo enquanto não terminar
            if (!game.over) {
                game = updateGame(game, canvas.mouse.x)
            }

            // apaga o desenho anterior e desenha o estado atualizado
            canvas.erase()
            canvas.draw(game)
        }

        // quando o jogador clica no mouse, dispara um tiro
        canvas.onMouseDown {
            game = fireShip(game)
        }
    }

    // executado quando o jogo acaba
    onFinish {
    }
}
