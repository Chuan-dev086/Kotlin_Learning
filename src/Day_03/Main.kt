package Day_03

// Assignment Operators
/*
    Assignment Operators are used to assign or update values in variables.

    (=)  Assignment            Example: a = b
    (+=) Addition assignment   Example: a += b -> a = a + b
    (-=) Subtraction assignment Example: a -= b -> a = a - b
    (*=) Multiplication assignment Example: a *= b -> a = a * b
    (/=) Division assignment  Example: a /= b -> a = a / b
    (%=) Modulus assignment   Example: a %= b -> a = a % b
*/

fun main() {
    /*
    * val scoreImmune : Int = 99
      scoreImmune = 66  <- will cause error cause val cannot reassign the value
    * */

    var newScore: Int = 85
    newScore %= 20
    println(newScore)   // output: 5

    // Declare a mutable variable and assign its initial value.
    var score: Int = 100

    println(score) // Output: 100

    // Reassign the existing variable with a new value.
    score = 90

    println(score) // Output: 90

    println("================================")

    // Initialize the player's score.
    var playerScore: Int = 100

    println("Initial Score: $playerScore")

    // Add 50 bonus points.
    playerScore += 50
    println("After Bonus: $playerScore")

    // Deduct 20 points.
    playerScore -= 20
    println("After Penalty: $playerScore")

    // Double the current score.
    playerScore *= 2
    println("After Double Score: $playerScore")

    // Divide the current score by 2.
    playerScore /= 2
    println("After Division: $playerScore")

    // Calculate the remainder after division by 30.
    playerScore %= 30
    println("After Modulus: $playerScore")

}
