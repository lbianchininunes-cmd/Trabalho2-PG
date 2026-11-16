package game

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class GameTest {

    // --- 1. ESTADO INICIAL ---

    @Test
    fun `createGame inicia com valores padrao corretos`() {
        val game = createGame()

        assertEquals(0, game.hits)
        assertEquals(0, game.frames)
        assertFalse(game.over)
        assertNull(game.shipShot)
        assertTrue(game.alienShots.isEmpty())
        assertEquals((game.area.width - SHIP_WIDTH) / 2, game.ship.x)
        assertEquals(SHIP_Y, game.ship.y)
    }

    // --- 2. MOVIMENTO DA NAVE ---

    @Test
    fun `moveShip centra a nave na posicao do rato`() {
        val area = Area()
        val ship = SpaceShip(x = 100, y = SHIP_Y)

        val moved = moveShip(ship, mouseX = 350, area = area)

        assertEquals(350 - SHIP_WIDTH / 2, moved.x)
        assertEquals(SHIP_Y, moved.y)
    }

    @Test
    fun `moveShip nao ultrapassa o limite esquerdo da area`() {
        val area = Area()
        val ship = SpaceShip(x = 100, y = SHIP_Y)

        val moved = moveShip(ship, mouseX = 0, area = area)

        assertEquals(0, moved.x)
    }

    @Test
    fun `moveShip nao ultrapassa o limite direito da area`() {
        val area = Area()
        val ship = SpaceShip(x = 100, y = SHIP_Y)

        val moved = moveShip(ship, mouseX = area.width + 100, area = area)

        assertEquals(area.width - SHIP_WIDTH, moved.x)
    }

    // --- 3. PROGRESSÃO E DISPAROS ---

    @Test
    fun `updateGame incrementa o contador de frames`() {
        val initial = createGame()
        val updated = updateGame(initial, mouseX = initial.ship.x)

        assertEquals(1, updated.frames)
    }

    @Test
    fun `shipShot desaparece quando sai pelo topo do ecra`() {
        val initial = createGame()
        val shotAtTop = Shot(x = 300, y = -50, speed = -5)
        val gameWithShot = initial.copy(shipShot = shotAtTop)

        val updated = updateGame(gameWithShot, mouseX = initial.ship.x)

        assertNull(updated.shipShot)
    }

    // --- 4. GAME OVER E ACERTOS ---

    @Test
    fun `jogo termina quando um alienShot atinge a nave`() {
        val initial = createGame()
        val lethalShot = Shot(
            x = initial.ship.x + SHIP_WIDTH / 2,
            y = initial.ship.y,
            speed = 5
        )
        val gameUnderFire = initial.copy(alienShots = listOf(lethalShot))

        val updated = updateGame(gameUnderFire, mouseX = initial.ship.x + SHIP_WIDTH / 2)

        assertTrue(updated.over)
    }

    @Test
    fun `hits mantem-se a zero quando nao ha colisao`() {
        val initial = createGame()
        val updated = updateGame(initial, mouseX = initial.ship.x)

        assertEquals(0, updated.hits)
    }
}