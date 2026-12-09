package game

// Estado completo do jogo
data class Game(
    val area: Area,
    val alienShots: List<Shot>,
    val ship: SpaceShip,
    val shipShot: Shot?,
    val over: Boolean,
    val win: Boolean,
    val frames: Int,
    val Points: Int,
    val ListaAliens: List<Alien>
)

// Cria o estado inicial do jogo
fun createGame(): Game {
    val area = Area()

    val ship = SpaceShip(
        x = (area.width - SHIP_WIDTH) / 2,
        y = SHIP_Y
    )

    return Game(
        area = area,
        alienShots = emptyList(),
        ship = ship,
        shipShot = null,
        over = false,
        win = false,
        frames = 0,
        Points = 0,
        ListaAliens = buildList {add(Alien(56, 50,10,10,
            TypeAlien.ALIEN_YELLOW,0))}
    )
}