package com.muneab.start


fun main() {
    val user1 = User("Muneab", "Shahid", 23)
    val user2 = User("Mohid", "Shahid", 25)

    println("Name: ${user1.name}")
    println("Name: ${user2.name}")
}

class User(name: String, var lastName: String, var Age: Int) {
    var name: String  // Correct initialization

    init {
        if (name.lowercase().startsWith("m")) {
            this.name = name
        }
        else {
            this.name = "User"
            println("Name doesn't start with M or m")
        }
    }
}
