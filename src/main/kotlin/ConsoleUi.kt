/** Terminal input and output. "Pemain 2" is the human player, "Pemain 1" the computer. */
class ConsoleUi(private val game: SuitGame) {

    fun run() {
        printHeader()
        println("Masukan Pilihan anda Antara (Gunting,Batu, Kertas) ")
        print("Input : ")

        val input = readLine().orEmpty()
        val choice = Choice.fromInput(input)
        if (choice == null) {
            println("Pilihan tidak valid. Masukan Gunting, Batu, atau Kertas.")
            return
        }
        printResult(input, game.play(choice))
    }

    private fun printResult(input: String, result: GameResult) {
        val computer = result.computer.label
        when (result.outcome) {
            GameResult.Outcome.DRAW -> {
                println("Draw")
                println(" $computer dengan $input")
            }
            GameResult.Outcome.PLAYER_WINS -> {
                printHeader()
                println("Pemain 2 Menang !")
                println("$input mengalahkan $computer")
            }
            GameResult.Outcome.COMPUTER_WINS -> {
                printHeader()
                println("Pemain 1 Menang!")
                println("$computer mengalahkan $input")
            }
        }
    }

    private fun printHeader() {
        println("=====================")
        println("GAME SUIT TERMINAL VERSION")
        println("=====================")
    }
}
