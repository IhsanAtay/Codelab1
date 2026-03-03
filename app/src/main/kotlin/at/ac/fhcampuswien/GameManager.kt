package at.ac.fhcampuswien

import kotlin.system.exitProcess

object GameManager {
    private val gameLogic = GameLogic()

    fun start() {
        println("========================================")
        println("Welcome to the Number Guessing Game!")
        println("Rules: Guess a ${gameLogic.digitsToGuess}-digit number.")
        println("Digits are 1-9 and do not repeat.")
        println("Type 'exit' to quit the game at any time.")
        println("========================================")

        var gameFinished = false

        while (!gameFinished) {
            val userGuess = getUserGuess() ?: continue // Handle null from readLine

            if (gameLogic.isValidGuess(userGuess)) {

                val result = gameLogic.evaluateGuess(userGuess)

                println("Result: $result")

                if (gameLogic.isWinningGuess(result)) {
                    println("Congratulations! You've guessed the correct number!")
                    gameFinished = true

                    print("Play again? (y/n): ")
                    val choice = readlnOrNull()?.lowercase()
                    if (choice == "y") {
                        println("Restarting with a new game instance...")
                        start()
                    } else {
                        println("Thanks for playing! Goodbye.")
                    }
                }
            } else {
                println("Invalid input! Ensure it's ${gameLogic.digitsToGuess} unique digits between 1-9.")
            }
        }
    }

    private fun getUserGuess(): String? {
        print("Enter your guess: ")
        val input = readlnOrNull()

        if (input?.lowercase() == "exit") {
            println("Exiting game... Goodbye!")
            exitProcess(0)
        }
        return input
    }
}