package game

import pt.isel.canvas.*

// Desenha a nave espacial.
fun Canvas.draw(ship: SpaceShip) {
    drawRect(
        ship.x,
        ship.y,
        SHIP_WIDTH,
        SHIP_HEIGHT,
        GREEN
    )

    drawRect(
        ship.x + (SHIP_WIDTH - DETAIL_WIDTH) / 2,
        ship.y - DETAIL_HEIGHT,
        DETAIL_WIDTH,
        DETAIL_HEIGHT,
        YELLOW
    )
}

// Desenha um disparo.
fun Canvas.draw(shot: Shot, color: Int) {
    drawRect(
        shot.x,
        shot.y,
        SHOT_WIDTH,
        SHOT_HEIGHT,
        color
    )
}

// Desenha o estado completo do jogo.
fun Canvas.draw(game: Game) {
    draw(game.ship)

    for (shot in game.alienShots) {
        draw(shot, RED)
    }

    val shipShot = game.shipShot
    if (shipShot != null) {
        draw(shipShot, WHITE)
    }
/*
    if (game.over) {
        drawText(
            "GAME OVER",
            width / 2 - 70,
            height / 2,
            WHITE,
            24
        )
    }

 */
}