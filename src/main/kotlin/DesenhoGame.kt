package game

import pt.isel.canvas.*

private const val SPRITE_WIDTH = 112
private const val SPRITE_HEIGHT = 80
const val SIZE_WIDTH = 56
const val SIZE_HEIGHT = 50

// esta função desenha a imagem do alien
fun Canvas.drawAlien(alien: Alien) {
    val x = SPRITE_WIDTH * alien.sprite // quando muda o sprite para um, ele muda de animação
    val y = SPRITE_HEIGHT * alien.type.numAlien
    val pedacoImage = "$x,$y,$SPRITE_WIDTH,$SPRITE_HEIGHT"
    drawImage("invaders|$pedacoImage", alien.x,alien.y, SIZE_WIDTH, SIZE_HEIGHT)
}


// desenha a imagem da nave
fun Canvas.drawSpaceShip(ship: SpaceShip) {
    drawImage("spaceship", ship.x, ship.y, SHIP_WIDTH, SHIP_HEIGHT)
}

// Desenha um projétil com a cor indicada.
fun Canvas.drawDisparo(shot: Shot, color: Int) {
    drawRect(shot.x, shot.y, SHOT_WIDTH, SHOT_HEIGHT, color)
}

// Desenha a pontuação.
fun Canvas.drawPoints(points: Int) {
    drawText(15, 485, points.toString(), WHITE, 24)
}

// Desenha todos os elementos correspondentes ao estado atual do jogo.
fun Canvas.draw(game: Game) {
    drawPoints(game.Points)
    drawSpaceShip(game.ship)

    for (alien in game.ListaAliens) {
        drawAlien(alien)
    }

    for (shot in game.alienShots) {
        drawDisparo(shot, RED)
    }

    game.shipShot?.let { drawDisparo(it, WHITE) }

    if (game.win) {
        drawText(width / 2 - 70, height / 2, "YOU WIN", GREEN, 24)
    }

    if (game.over) {
        drawText(width / 2 - 70, height / 2, "GAME OVER", RED, 24)
    }
}
