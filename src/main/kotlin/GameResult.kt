/** The outcome of one round. */
data class GameResult(
    val player: Choice,
    val computer: Choice,
    val outcome: Outcome
) {
    enum class Outcome { PLAYER_WINS, COMPUTER_WINS, DRAW }
}
