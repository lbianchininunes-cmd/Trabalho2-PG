package game

// Número de frames entre tentativas de criar disparos dos aliens.
const val ALIEN_SHOT_INTERVAL = 18
const val SHIP_SHOT_SPEED = 4

// Atualiza a posição da nave com a posição horizontal do rato.
fun updateShip(game: Game, mouseX: Int): SpaceShip {
    return moveShip(game.ship, mouseX, game.area)
}

// Cria um disparo da nave, se não existir outro disparo ativo.
fun fireShip(game: Game): Game {
    if (game.over || game.win) return game
    if (game.shipShot != null) return game

    val shotX = game.ship.x + (SHIP_WIDTH - SHOT_WIDTH) / 2
    val shotY = game.ship.y - SHOT_HEIGHT

    val shot = Shot(
        x = shotX,
        y = shotY,
        speed = SHIP_SHOT_SPEED
    )

    return game.copy(shipShot = shot)
}

// Cria um disparo dos aliens com 50% de probabilidade.
// O disparo parte de um alien escolhido aleatoriamente.
fun createAlienShot(game: Game): List<Shot> {
    if (game.ListaAliens.isEmpty()) return game.alienShots
    if (Math.random() >= 0.5) return game.alienShots

    val alien = game.ListaAliens.random()
    val shotX = alien.x + alien.width / 2 - SHOT_WIDTH / 2
    val shotSpeed = (Math.random() * 4).toInt() + 1

    val shot = Shot(
        x = shotX,
        y = alien.y + alien.height,
        speed = shotSpeed
    )

    return game.alienShots + shot
}

// Verifica se um disparo ainda está dentro da área do jogo.
fun isShotInside(shot: Shot, area: Area): Boolean {
    return shot.y + SHOT_HEIGHT > 0 && shot.y < area.height
}

// Move os disparos dos aliens e remove os que saíram da área.
fun moveAlienShots(game: Game): List<Shot> {
    val movedShots = game.alienShots.map { moveShotDown(it) }
    return movedShots.filter { isShotInside(it, game.area) }
}

// Move o disparo da nave, se existir.
fun moveShipShot(game: Game): Shot? {
    val shot = game.shipShot ?: return null
    val movedShot = moveShotUp(shot)
    return if (isShotInside(movedShot, game.area)) movedShot else null
}

// Remove os disparos dos aliens atingidos pelo disparo da nave.
fun removeCollisions(alienShots: List<Shot>, shipShot: Shot?): List<Shot> {
    if (shipShot == null) return alienShots
    return alienShots.filterNot { shotsCollide(it, shipShot) }
}

// Verifica se algum alien chegou à linha da nave.
private fun aliensReachedShip(aliens: List<Alien>): Boolean {
    return aliens.any { it.y + it.height >= SHIP_Y }
}

// Trata o disparo da nave quando este atinge um alien.
fun destroyHitAlien(game: Game): Game {
    val shot = game.shipShot ?: return game

    val hitAlien = game.ListaAliens.firstOrNull { alien ->
        shotHitsAlien(shot, alien)
    } ?: return game

    val remainingAliens = game.ListaAliens.filterNot { it == hitAlien }
    val newPoints = game.Points + hitAlien.type.pontosAlien

    return game.copy(
        ListaAliens = remainingAliens,
        shipShot = null,
        Points = newPoints,
        win = remainingAliens.isEmpty()
    )
}

// Atualiza o estado completo do jogo.
fun updateGame(game: Game, mouseX: Int): Game {
    if (game.over || game.win) return game

    val newFrames = game.frames + 1
    val newShip = updateShip(game, mouseX)

    // Os aliens movem-se uma vez por segundo.
    val formation = if (newFrames % FPS == 0) {
        moveAliens(
            AlienFormation(game.ListaAliens, game.alienDirection),
            game.area
        )
    } else {
        AlienFormation(game.ListaAliens, game.alienDirection)
    }

    // Move os disparos que já estavam no ecrã.
    val movedAlienShots = moveAlienShots(game)
    val movedShipShot = moveShipShot(game)

    // Verifica se o disparo da nave atingiu um disparo inimigo.
    val collision = movedShipShot != null &&
            movedAlienShots.any { shotsCollide(it, movedShipShot) }

    val remainingAlienShots = removeCollisions(
        movedAlienShots,
        if (collision) movedShipShot else null
    )

    // Cada disparo inimigo anulado vale um ponto.
    val cancelledShots = movedAlienShots.size - remainingAlienShots.size
    val remainingShipShot = if (collision) null else movedShipShot

    // Atualiza o estado antes de verificar se a nave foi atingida.
    var updatedGame = game.copy(
        ship = newShip,
        alienShots = remainingAlienShots,
        shipShot = remainingShipShot,
        frames = newFrames,
        Points = game.Points + cancelledShots,
        ListaAliens = formation.aliens,
        alienDirection = formation.direction
    )

    // Tenta criar um disparo inimigo no intervalo definido.
    if (newFrames % ALIEN_SHOT_INTERVAL == 0) {
        updatedGame = updatedGame.copy(
            alienShots = createAlienShot(updatedGame)
        )
    }

    // Verifica se o disparo da nave atingiu um alien e atribui os pontos.
    updatedGame = destroyHitAlien(updatedGame)

    // Verifica se algum disparo inimigo atingiu a nave.
    val shipHit = updatedGame.alienShots.any {
        shotHitsShip(it, updatedGame.ship)
    }

    // O jogo também termina se os aliens chegarem à linha da nave.
    val alienReachedShip = aliensReachedShip(updatedGame.ListaAliens)

    return updatedGame.copy(
        over = shipHit || alienReachedShip,
        win = updatedGame.ListaAliens.isEmpty() && !shipHit && !alienReachedShip
    )
}
