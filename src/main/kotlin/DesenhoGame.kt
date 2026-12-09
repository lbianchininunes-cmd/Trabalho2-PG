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

// ddesenha o disparo com a cor indicada
fun Canvas.drawDisparo(shot: Shot, color: Int) {
    drawRect(
        shot.x,
        shot.y,
        SHOT_WIDTH,
        SHOT_HEIGHT,
        color
    )
}

// essa função desenha os pontos
fun Canvas.drawPoints(points:Int) {
    drawText(
        15,
        485,
        points.toString(),
        WHITE,
        24)
}

fun Canvas.draw(game: Game) {

    drawPoints(game.Points)

    drawSpaceShip(game.ship)

    for (Alien in game.ListaAliens){
        drawAlien(Alien)
    }

    // percorre a lista de disparos dos aliens e desenha cada um a vermelho
    for (shot in game.alienShots) {
        drawDisparo(shot, RED)
    }

    // verifica se a nave do jogador tem algum disparo
    val shipShot = game.shipShot

    if (shipShot != null) {
        // ao existir um disparo, faz a branco
        drawDisparo(shipShot, WHITE)
    }

    if (game.win){
        //QUANDO A PESSOA GANHA
        drawText(
            width / 2 - 70,
            height / 2,
            "YOU WIN",
            GREEN,
            24
        )
    }

    if (game.over) {
        // mostra a mensagem GAME OVER no centro do ecra
        drawText(
            width / 2 - 70,
            height / 2,
            "GAME OVER",
            RED,
            24
        )
    }
}
