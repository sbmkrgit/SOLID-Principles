package com.example.solidpractice

import com.example.solidpractice.singleResponsibilityPrinciple.badCode.UserManager

fun main(){
    val userManager = UserManager()
    userManager.createUser(name = "Shubham", email = "sbmkr122000@gmail.com", password = "Sbm@999888")
}