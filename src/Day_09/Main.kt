package Day_09

// When with Multiple Conditions & Ranges
fun main() {

    // Store the student's name and test score.
    val studentName: String = "Chuan"
    val score: Int = 85

    // Use a when expression with ranges to determine the student's grade.
    // The 'in' keyword checks whether the score belongs to a specific range.
    val grade: String = when (score) {

        // Scores from 90 to 100 receive Grade A.
        in 90..100 -> "A"

        // Scores from 80 to 89 receive Grade B.
        in 80..89 -> "B"

        // Scores from 70 to 79 receive Grade C.
        in 70..79 -> "C"

        // Scores from 60 to 69 receive Grade D.
        in 60..69 -> "D"

        // Scores from 50 to 59 receive Grade E.
        in 50..59 -> "E"

        // Scores from 0 to 49 receive Grade F.
        in 0..49 -> "F"

        // Handle scores outside the valid range of 0 to 100.
        else -> "Invalid"
    }

    // Use another when expression to determine the result based on the grade.
    // Multiple values can share the same branch by separating them with commas.
    val result: String = when (grade) {

        // Grade A or B is classified as Excellent.
        "A", "B" -> "Excellent"

        // Grade C or D is classified as Good.
        "C", "D" -> "Good"

        // Grade E is classified as Pass.
        "E" -> "Pass"

        // Grade F is classified as Fail.
        "F" -> "Fail"

        // Handle grades that do not match any valid category.
        else -> "Invalid Result"
    }

    // Display the student's grade report.
    println("===== STUDENT GRADE SYSTEM =====")
    println("Student: $studentName")
    println("Score: $score")
    println("Grade: $grade")
    println("Result: $result")
}