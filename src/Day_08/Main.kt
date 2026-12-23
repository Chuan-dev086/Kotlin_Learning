package Day_08

// When Expression
fun main() {

    // Store the player's name and menu selection.
    val playerName: String = "Chuan"
    val choice: Int = 2

    // Use a when expression to check the player's choice.
    // Each matching branch returns a String and assigns it to action.
    val action = when (choice) {

        // Execute this branch when choice is 1.
        1 -> "Start Game"

        // Execute this branch when choice is 2.
        2 -> "Load Game"

        // Execute this branch when choice is 3.
        3 -> "Settings"

        // Execute this branch when choice is 4.
        4 -> "Exit Game"

        // Execute this branch when none of the above conditions match.
        else -> "Invalid Choice"
    }

    // Display the player's name.
    println("===== GAME MENU =====")
    println("Player: $playerName")

    // Display the action returned by the when expression.
    println("Selected: $action")
}