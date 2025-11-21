package mx.edu.utng.arg.runner.data

sealed class ObstacleType(
    val emoji: String,
    val name: String,
    val description: String
) {
    /**
     * Representa la comida chatarra y mala alimentación.
     * EJEMPLO: Comer pizza y hamburguesas todos los días en vez de comida balanceada
     */
    object JunkFood : ObstacleType(
        emoji = "🍔",
        name = "Comida Chatarra",
        description = "La mala alimentación afecta tu rendimiento académico"
    )

    /**
     * Representa el consumo de alcohol.
     * EJEMPLO: Las fiestas excesivas que te hacen perder clases y concentración
     */
    object Alcohol : ObstacleType(
        emoji = "🍺",
        name = "Alcohol",
        description = "El alcohol daña tu cerebro y tu futuro"
    )

    /**
     * Representa las drogas.
     * EJEMPLO: Cualquier sustancia que destruye tu salud y vida universitaria
     */
    object Drugs : ObstacleType(
        emoji = "\uD83D\uDEAC",
        name = "Drogas",
        description = "Las drogas destruyen tu vida y sueños"
    )

    companion object {
        /**
         * Función que devuelve un obstáculo aleatorio.
         *
         * ANALOGÍA: Es como girar una ruleta de tentaciones.
         * A veces te toca uno, a veces otro.
         *
         * @return Un tipo de obstáculo seleccionado aleatoriamente
         */
        fun random(): ObstacleType {
            return when ((0..2).random()) {
                0 -> JunkFood
                1 -> Alcohol
                else -> Drugs
            }
        }
    }
}