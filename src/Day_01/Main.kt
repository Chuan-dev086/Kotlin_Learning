package Day_01

fun main() {

    // ==========================================
    // 1. Variable Declaration
    // ==========================================

    // Declare a variable to store the student's name.
    // String is used because the value contains text.
    // val means this variable cannot be reassigned.
    val studentName: String = "Chuan"


    // Declare a variable to store the student's age.
    // Int is used because the age is a whole number.
    // var allows us to change the value later.
    var studentAge: Int = 22


    // Declare a variable to store the student's GPA.
    // Double is used to store decimal numbers.
    // val is suitable because we do not plan to change this value.
    val studentGPA: Double = 3.35


    // Declare a variable to store the discount rate.
    // Float is used to store a decimal number.
    // The letter 'f' indicates that the value is a Float.
    val discountRate: Float = 0.15f


    // Declare a variable to store the student's graduation status.
    // Boolean can only store true or false.
    // false means the student has not graduated.
    val isGraduated: Boolean = false


    // Declare a variable to store the student's grade.
    // Char is used to store a single character.
    // Single quotation marks are used for Char values.
    val studentGrade: Char = 'A'


    // ==========================================
    // 2. Display Variable Values
    // ==========================================

    // Display the student's name in the console.
    println(studentName)

    // Display the student's original age.
    println(studentAge)


    // ==========================================
    // 3. Modify Variable Value
    // ==========================================

    // Update the student's age from 22 to 23.
    // This is possible because studentAge was declared using var.
    studentAge = 23

    // Display the updated age.
    // The output will now be 23 instead of 22.
    println(studentAge)


    // ==========================================
    // 4. Display Remaining Information
    // ==========================================

    // Display the student's GPA.
    println(studentGPA)

    // Display the discount rate.
    println(discountRate)

    // Display the student's graduation status.
    println(isGraduated)

    // Display the student's grade.
    println(studentGrade)
}