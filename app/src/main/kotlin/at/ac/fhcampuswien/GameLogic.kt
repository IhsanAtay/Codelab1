package at.ac.fhcampuswien

import at.ac.fhcampuswien.GuessResult

class GameLogic(initialDigitsToGuess: Int = DEFAULT_DIGITS) {

    var digitsToGuess = initialDigitsToGuess
        get() = field // not needed here as public getter is default, but for learning purposes
        private set

    companion object GameLogicConstants {
        const val DEFAULT_DIGITS : Int = 4
        fun generateRandomNumber(digits: Int) : List<Int> {
            require(digits in 1..9) {
                "Digits must be between 1 and 9"
            }
            return(1..9)
                .shuffled()
                .take(digits)
        }

    }
    val targetNumber : List<Int> = generateRandomNumber(digitsToGuess)

    val evaluateGuess: (String) -> GuessResult = { userGuess ->
        val guessList = userGuess.map { it.digitToInt() }

        val correctPositions = guessList.zip(targetNumber).count { (guess, target) ->
            guess == target
        }

        val correctDigits = guessList.count { it in targetNumber }

        GuessResult(correctDigits, correctPositions)
    }
    val isValidGuess: (String?) -> Boolean = { userGuess ->
        if (userGuess == null || userGuess.length != digitsToGuess) {
            false
        } else {
            val onlyValidDigits = userGuess.all { it in '1'..'9' }

            val noRepeats = userGuess.toSet().size == userGuess.length

            onlyValidDigits && noRepeats
        }
    }
    fun isWinningGuess(result: GuessResult): Boolean = result.correctPositions == digitsToGuess


}

