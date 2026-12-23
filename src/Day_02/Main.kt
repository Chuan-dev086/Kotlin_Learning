package Day_02

// Operators
/*
    Arithmetic Operators:
    (+) Addition       - Adds two numbers.
    (-) Subtraction    - Subtracts the second number from the first.
    (*) Multiplication - Multiplies two numbers.
    (/) Division       - Divides the first number by the second.
    (%) Modulus        - Returns the remainder after division.
                         Example: 10 % 3 = 1
*/

fun main() {

    // Declare two integer variables for arithmetic calculations.
    val number1 = 20
    val number2 = 6

    // Perform arithmetic operations using the two numbers.
    val sum2Num = number1 + number2
    val minus2Num = number1 - number2
    val multiply2Num = number1 * number2
    val divide2Num = number1 / number2
    val modulus2Num = number1 % number2

    // Display the results of the arithmetic operations.
    println("Addition: $sum2Num")
    println("Subtraction: $minus2Num")
    println("Multiplication: $multiply2Num")
    println("Division: $divide2Num")
    println("Modulus: $modulus2Num")

    // Print a separator to distinguish the next calculation section.
    println("--------------------------------\n")

    // Declare the total number of minutes.
    val totalMinutes = 135

    // Calculate the number of complete hours.
    // Integer division removes the decimal part.
    val inHours = totalMinutes / 60

    // Calculate the remaining minutes after converting to hours.
    val remainMinutes = totalMinutes % 60

    // Display the converted hours and remaining minutes.
    println("Hours: $inHours")
    println("Minutes: $remainMinutes")
}
