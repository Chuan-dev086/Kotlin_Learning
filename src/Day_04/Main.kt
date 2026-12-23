//! comparison operators
package Day_04

/*
* Definition:
* Used to compare two values in size or equality, always returning a Boolean
* result (true or false).
*
* The 6 Basic Operators:
*  (==)  (Equal to): Checks if both values are equal.
*  (!=)  (Not equal to): Checks if both values are not equal.
*  (>)   (Greater than): Checks if the left value is greater than the right.
*  (<)   (Less than): Checks if the left value is less than the right.
*  (>=)  (Greater than or equal to): Checks if the left value is greater than or equal to the right.
* (<=)  (Less than or equal to): Checks if the left value is less than or equal to the right.
* */

// Common Use Cases:
// Primarily used in conditional statements (if/when), loop conditions (while),
// and filtering data in collections.

// Key Kotlin Notes:
// * '=' vs '==':
//   '='  is an assignment operator that stores a value into a variable.
//   '==' is a comparison operator that checks whether two values match.
// * '==' vs '===':
//   '=='  checks structural equality (compares content/values via .equals() under the hood; safe for Strings).
//   '===' checks referential equality (checks whether two variables point to the exact same object in memory).

fun main() {
    val studentScore: Int = 75
    val isPassed: Boolean = studentScore >= 50
    println(isPassed)   //! Output : true

    print("---------------------------------------------------\n")
    val newStudentScore: Int = 75
    val passingScore: Int = 50
    val isEqual: Boolean = newStudentScore == passingScore
    println("Equal: $isEqual")
    val isNotEqual: Boolean = newStudentScore != passingScore
    println("Not Equal: $isNotEqual")
    val isScoreGt: Boolean = newStudentScore > passingScore
    println("Greater Than: $isScoreGt")
    val isScoreLt: Boolean = newStudentScore < passingScore
    println("Less Than: $isScoreLt")
    val isScoreGte: Boolean = newStudentScore >= passingScore
    println("Greater Than or Equal: $isScoreGte")
    val isScoreLte: Boolean = newStudentScore <= passingScore
    println("Less Than or Equal: $isScoreLte")

    val score1: Int = 50
    val pass1: Int = 50

    println("===========================")
    println("${score1 > pass1}")
    println(score1 >= pass1)
    println("${score1 == pass1}")
    println("${score1 != pass1}")


}

