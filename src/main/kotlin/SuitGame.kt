import kotlin.random.Random

/** Game rules and the computer's choice. */
class SuitGame(private val random: Random = Random.Default) {

    fun play(player: Choice): GameResult {
        val computer = Choice.values().random(random)
        val outcome = when {
            player == computer -> GameResult.Outcome.DRAW
            player beats computer -> GameResult.Outcome.PLAYER_WINS
            else -> GameResult.Outcome.COMPUTER_WINS
        }
        return GameResult(player, computer, outcome)
    }
}
