package Day_07

// Nested If / Else Statements
fun main() {

    // Store the player's basic information and account status.
    val playerAge: Int = 20
    val hasAccount: Boolean = true
    val isMember: Boolean = true
    val isBanned: Boolean = false


    // ==========================================
    // Level 1: Age Verification
    // ==========================================

    // Check whether the player is at least 18 years old.
    // The player must pass this condition before proceeding to the next verification.
    if (playerAge >= 18) {

        // Display a success message when the age requirement is satisfied.
        println("Age Verification Passed")


        // ==========================================
        // Level 2: Account Verification
        // ==========================================

        // Check whether the player has an existing account.
        // This condition is only checked if the age verification succeeds.
        if (hasAccount) {

            // Display a success message when the player has an account.
            println("Account Verification Passed")


            // ==========================================
            // Level 3: Ban Verification
            // ==========================================

            // Use the NOT (!) operator to check whether the account is not banned.
            // If isBanned is false, !isBanned becomes true.
            if (!isBanned) {

                // Display a success message when the account is not banned.
                println("Ban Verification Passed")


                // ==========================================
                // Level 4: Membership Verification
                // ==========================================

                // Check whether the player has VIP membership.
                if (isMember) {

                    // Display the VIP welcome message if the player is a member.
                    println("Welcome VIP Player")

                } else {

                    // Display the normal player message if the player is not a member.
                    println("Welcome Normal Player")
                }

            } else {

                // This block executes when the player's account is banned.
                // The player cannot proceed to membership verification.
                println("Access Denied: Account Banned")
            }

        } else {

            // This block executes when the player does not have an account.
            // The remaining verification steps will be skipped.
            println("Access Denied: No Account")
        }

    } else {

        // This block executes when the player's age is below 18.
        // The player cannot proceed to any further verification.
        println("Access Denied: Underage")
    }
}
