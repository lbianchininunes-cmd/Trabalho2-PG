package game

// Define os tipos de aliens e a respetiva pontuação.
enum class TypeAlien(val numAlien: Int, val pontosAlien: Int) {
    ALIEN_YELLOW(0, 30), // Squid
    ALIEN_BLUE(1, 20),   // Crab
    ALIEN_GREEN(2, 10)   // Octopus
}

// Representa um alien no canvas.
data class Alien(
    val width: Int = ALIEN_WIDTH,
    val height: Int = ALIEN_HEIGHT,
    val x: Int,
    val y: Int,
    val type: TypeAlien,
    val sprite: Int = 0
)

// Dimensões de cada alien no canvas.
const val ALIEN_WIDTH = 56
const val ALIEN_HEIGHT = 50

// Parâmetros da formação de aliens.
const val ALIEN_COLUMNS = 11
const val ALIEN_START_Y = 40
const val ALIEN_HORIZONTAL_GAP = 4
const val ALIEN_VERTICAL_GAP = 4
const val ALIEN_SPEED = 4
const val ALIEN_DESCENT = 20

// Representa a formação de aliens e o seu sentido de movimento.
data class AlienFormation(
    val aliens: List<Alien>,
    val direction: Int
)

// Cria as 55 unidades: duas linhas Squid, duas Crab e uma Octopus.
fun createAliens(): AlienFormation {
    val types = listOf(
        TypeAlien.ALIEN_YELLOW,
        TypeAlien.ALIEN_YELLOW,
        TypeAlien.ALIEN_BLUE,
        TypeAlien.ALIEN_BLUE,
        TypeAlien.ALIEN_GREEN
    )

    val formationWidth =
        ALIEN_COLUMNS * ALIEN_WIDTH + (ALIEN_COLUMNS - 1) * ALIEN_HORIZONTAL_GAP
    val startX = (GAME_WIDTH - formationWidth) / 2

    val aliens = buildList {
        for (row in 0..4) {
            for (column in 0 until ALIEN_COLUMNS) {
                add(
                    Alien(
                        x = startX + column * (ALIEN_WIDTH + ALIEN_HORIZONTAL_GAP),
                        y = ALIEN_START_Y + row * (ALIEN_HEIGHT + ALIEN_VERTICAL_GAP),
                        type = types[row]
                    )
                )
            }
        }
    }

    return AlienFormation(aliens, 1)
}

// Remove um alien da formação.
fun removeAlien(formation: AlienFormation, alien: Alien): AlienFormation =
    formation.copy(aliens = formation.aliens.filterNot { it == alien })

// Move todos os aliens e troca a animação em cada movimento.
fun moveAliens(formation: AlienFormation, area: Area): AlienFormation {
    if (formation.aliens.isEmpty()) return formation

    val reachedLimit = formation.aliens.any { alien ->
        val nextX = alien.x + formation.direction * ALIEN_SPEED
        nextX < 0 || nextX + alien.width > area.width
    }

    val nextAliens = formation.aliens.map { alien ->
        if (reachedLimit) {
            alien.copy(
                y = alien.y + ALIEN_DESCENT,
                sprite = 1 - alien.sprite
            )
        } else {
            alien.copy(
                x = alien.x + formation.direction * ALIEN_SPEED,
                sprite = 1 - alien.sprite
            )
        }
    }

    return AlienFormation(
        nextAliens,
        if (reachedLimit) -formation.direction else formation.direction
    )
}
