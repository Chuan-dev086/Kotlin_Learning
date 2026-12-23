package Day_05

//! Logical Operators

fun main() {

    // ==========================================
    // Example 1: Game Login System
    // ==========================================

    // Store the login information using Boolean variables.
    // Each variable represents whether a specific condition is satisfied.
    val isUsernameCorrect: Boolean = true
    val isPasswordCorrect: Boolean = true
    val isBanned: Boolean = false

    // Use the AND (&&) operator to check whether all login conditions are satisfied.
    // Use the NOT (!) operator to ensure that the account is not banned.
    // All three conditions must be true for the login process to succeed.
    val canLogin = isUsernameCorrect && isPasswordCorrect && !isBanned

    // Display the final login result.
    println("Login Successful: $canLogin")


    // ==========================================
    // Exercise: Game Access System
    // ==========================================

    println("=========== Exercise ===========")

    // Store the player's age.
    // The player must be at least 18 years old to enter the game.
    val playerAge: Int = 20

    // Store the player's membership status.
    // A member is allowed to enter the game.
    val isMember: Boolean = true

    // Store whether the player owns a Game Pass.
    // A player without membership can still enter if they own a Game Pass.
    val hasGamePass: Boolean = false

    // Store the player's ban status.
    // A banned player is not allowed to enter the game.
    val isBanned2: Boolean = false

    // Check all game access requirements using logical operators.
    // 1. The player must be at least 18 years old (>=).
    // 2. The player must be a member OR own a Game Pass (||).
    // 3. The player must not be banned (!).
    // The AND (&&) operator ensures that all three main conditions are satisfied.
    // Parentheses ensure that the membership and Game Pass conditions are evaluated together.
    val canEnter = playerAge >= 18 &&
            (isMember || hasGamePass) &&
            !isBanned2

    // Display the final game access result.
    println("Can Enter Game: $canEnter")
}
