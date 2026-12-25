/** A hand in the game, named after the word the player types. */
enum class Choice {
    GUNTING,
    BATU,
    KERTAS;

    val label: String get() = name.lowercase()

    infix fun beats(other: Choice): Boolean = when (this) {
        GUNTING -> other == KERTAS
        BATU -> other == GUNTING
        KERTAS -> other == BATU
    }

    companion object {
        /** Case-insensitive lookup; returns null for anything that is not a choice. */
        fun fromInput(input: String): Choice? = values().firstOrNull { it.label == input.lowercase() }
    }
}
