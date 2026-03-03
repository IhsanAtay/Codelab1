package at.ac.fhcampuswien

// TODO write a data class that represents the result of a guess
data class GuessResult(
    internal val correctDigits : Int, internal val correctPositions : Int
){
    override fun toString(): String {
        return "Correct Digits: $correctDigits: Correct Positions: $correctPositions"
    }

}
