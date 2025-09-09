package com.muneab.start


fun main() {
    val user1 = DefaultConsPara("Muneab")
    val user2 = DefaultConsPara("Mohid", "Shahid")
    val user3 = DefaultConsPara(Age=7, firstName= "Ahad", lastName= "Zohiab" )

    println("Name: ${user1.firstName}")
    println("LastName: ${user1.lastName}")
    println("Age: ${user1.Age}")

    println("" +
            "")

    println("Name: ${user2.firstName}")
    println("LastName: ${user2.lastName}")
    println("Age: ${user2.Age}")

    println("" +
            "")

    println("Age: ${user3.Age}")
    println("Name: ${user3.firstName}")
    println("LastName: ${user3.lastName}")

}

class DefaultConsPara(var firstName: String, var lastName: String= "LastName", var Age: Int= 0) {

}