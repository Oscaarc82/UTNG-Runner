package mx.edu.utng.arg.runner.data

data class GameState(
    val playerY: Float = 0f,           // 0f = en el suelo, >0 = en el aire
    val playerVelocity: Float = 0f,  // ← NUEVO
    val obstacles: List<Obstacle> = emptyList(),
    val score: Int = 0,
    val isGameOver: Boolean = false,
    val isJumping: Boolean = false,
    val gameSpeed: Float = 5f          // Píxeles por frame
) {
    companion object {
        /**
         * Altura máxima que puede alcanzar el jugador al saltar.
         *
         * ANALOGÍA: Es como la altura que puedes alcanzar al saltar
         * en la vida real. No puedes saltar hasta el techo, hay un límite.
         */
        const val MAX_JUMP_HEIGHT = 300f

        /**
         * Velocidad inicial de salto (pixeles por frame).
         *
         * CONCEPTO: Una velocidad negativa significa "hacia arriba" en pantalla.
         * En Android, Y=0 está arriba, y Y aumenta hacia abajo.
         */
        const val JUMP_VELOCITY = -22f

        /**
         * Gravedad aplicada al jugador (pixeles por frame).
         *
         * CONCEPTO: La gravedad es siempre positiva (tira hacia abajo).
         * Es la fuerza que te hace volver al suelo después de saltar.
         */
        const val GRAVITY = 0.9f
    }
}

/**
 * Obstacle representa un obstáculo individual en el juego.
 *
 * ANALOGÍA: Es como una persona u objeto que te encuentras en tu camino.
 * Tiene una posición (dónde está) y un tipo (qué es).
 *
 * @property x Posición horizontal del obstáculo (de derecha a izquierda)
 * @property type Tipo de obstáculo (JunkFood, Alcohol, o Drugs)
 */
data class Obstacle(
    val x: Float,                      // Posición en el eje X
    val type: ObstacleType            // Qué tipo de obstáculo es
) {
    companion object {
        /**
         * Ancho visual del obstáculo en píxeles.
         * Usado para detectar colisiones.
         */
        const val WIDTH = 80f

        /**
         * Alto visual del obstáculo en píxeles.
         * Usado para detectar colisiones.
         */
        const val HEIGHT = 80f
    }
}