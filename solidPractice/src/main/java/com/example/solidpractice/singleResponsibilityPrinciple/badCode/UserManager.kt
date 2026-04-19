package com.example.solidpractice.singleResponsibilityPrinciple.badCode

import com.example.solidpractice.singleResponsibilityPrinciple.User

class UserManager {
    fun createUser(name: String, email: String, password: String){
        // 1. Validation logic
        if(name.isEmpty()){
            println("Name cannot be empty")
            return
        }
        if(!email.contains("@")){
            println("Invalid email")
            return
        }
        if(password.length < 8){
            println("Password is too short")
            return
        }

        // 2. Business logic (creating user)
        val user = User(name = name, email = email, password = password)

        // 3. Database logic
        saveToDatabase(user)

        // 4. External service (email)
        sendWelcomeEmail(user.email)

        println("User created successfully")

    }

    private fun saveToDatabase(user: User) {
        println("Saving user to database: $user")
        // Imagine DB code here
    }

    private fun sendWelcomeEmail(email: String) {
        println("Sending welcome email to $email")
        // Imagine email API call here
    }
}