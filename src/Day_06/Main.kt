package Day_06

// If / Else Statements
fun main() {

    // Store the student's name.
    val studentName: String = "Chuan"

    // Store the student's examination score.
    val score: Int = 66

    // Initialize an empty String to store the student's grade.
    // The grade will be assigned later based on the score.
    var grade: String = ""

    // Initialize an empty String to store the student's pass/fail result.
    // The result will be determined after checking the score.
    var result: String = ""


    // ==========================================
    // Part 1: Determine Student Grade
    // ==========================================

    // Check whether the score is greater than or equal to 90.
    // If true, assign Grade A to the grade variable.
    if (score >= 90) {
        grade = "A"

        // If the previous condition is false, check whether the score is at least 80.
    } else if (score >= 80) {
        grade = "B"

        // Check whether the score is at least 70.
    } else if (score >= 70) {
        grade = "C"

        // Check whether the score is at least 60.
    } else if (score >= 60) {
        grade = "D"

        // Check whether the score is at least 50.
    } else if (score >= 50) {
        grade = "E"

        // If none of the previous conditions are true, assign Grade F.
    } else {
        grade = "F"
    }

    // Kotlin checks the conditions from top to bottom.
    // Once a condition is true, its code block executes.
    // The remaining else-if and else branches are skipped.


    // ==========================================
    // Part 2: Determine Pass or Fail
    // ==========================================

    // Check whether the student's score is at least 50.
    // A score of 50 or above is considered a passing score.
    if (score >= 50) {

        // Assign "Pass" if the condition is true.
        result = "Pass"

    } else {

        // Assign "Fail" if the score is below 50.
        result = "Fail"
    }


    // ==========================================
    // Part 3: Display Student Information
    // ==========================================

    // Display the student's name, score, grade and final result.
    // String templates ($variable) insert variable values into the output.
    println("$studentName -> Score: $score -> Grade: $grade -> Result: $result")
}
