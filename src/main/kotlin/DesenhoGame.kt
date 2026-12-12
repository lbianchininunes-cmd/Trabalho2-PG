package game

import pt.isel.canvas.*

// Desenha um alien, selecionando a imagem ao tipo e à animação.
fun Canvas.drawAlien(alien: Alien) {
    val spriteX = 112 * alien.sprite
    val spriteY = 80 * alien.type.numAlien
    val imagePart = "$spriteX,$spriteY,112,80"
    drawImage("invaders|$imagePart", alien.x, alien.y, ALIEN_WIDTH, ALIEN_HEIGHT)
}

// Desenha a nave do jogador.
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
