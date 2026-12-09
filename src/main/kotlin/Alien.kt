package game

// aqui eu criei as classe para o alien

enum class TypeAlien(val numAlien:Int, val pontosAlien:Int ){
    ALIEN_YELLOW(0,30),
    ALIEN_BLUE(1, 20),
    ALIEN_GREEN(2, 10),
}

data class Alien(val width:Int, val height:Int, val x:Int, val y:Int, val type: TypeAlien,
                 val sprite:Int = 0)