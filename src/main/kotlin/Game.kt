package game

// Guarda toda a informação necessária para representar o estado do jogo.
data class Game(
    val area: Area,
    val alienShots: List<Shot>,
    val ship: SpaceShip,
    val shipShot: Shot?,
    val over: Boolean,
    val win: Boolean,
    val frames: Int,
    val Points: Int,
    val ListaAliens: List<Alien>,
    val alienDirection: Int
)

// Cria o estado inicial do jogo.
fun createGame(): Game {
    val area = Area()
    val ship = SpaceShip(
        x = (area.width - SHIP_WIDTH) / 2,
        y = SHIP_Y
    )
    val formation = createAliens()

    return Game(
        area = area,
        alienShots = emptyList(),
        ship = ship,
        shipShot = null,
        over = false,
        win = false,
        frames = 0,
        Points = 0,
        ListaAliens = formation.aliens,
        alienDirection = formation.direction
    )
}
