package game

import pt.isel.canvas.*

// desenha a nave espacial no ecra
fun Canvas.draw(ship: SpaceShip) {
    drawRect(
        ship.x,
        ship.y,
        SHIP_WIDTH,
        SHIP_HEIGHT,
        GREEN
    )

    // desenha o quadradinho amarelo na parte superior da nave
    // posição é calculada para ficar centrado no retangulo (nave)
    drawRect(
        ship.x + (SHIP_WIDTH - DETAIL_WIDTH) / 2,
        ship.y - DETAIL_HEIGHT,
        DETAIL_WIDTH,
        DETAIL_HEIGHT,
        YELLOW
    )
}

// ddesenha o disparo com a cor indicada
fun Canvas.draw(shot: Shot, color: Int) {
    drawRect(
        shot.x,
        shot.y,
        SHOT_WIDTH,
        SHOT_HEIGHT,
        color
    )
}

fun Canvas.draw(game: Game) {

    draw(game.ship)

    // percorre a lista de disparos dos aliens e desenha cada um a vermelho
    for (shot in game.alienShots) {
        draw(shot, RED)
    }

    // verifica se a nave do jogador tem algum disparo
    val shipShot = game.shipShot

    if (shipShot != null) {
        // ao existir um disparo, faz a branco
        draw(shipShot, WHITE)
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
