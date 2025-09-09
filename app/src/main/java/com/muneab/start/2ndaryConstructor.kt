package com.muneab.start



fun main() {
    val user1 = UserSecondary("Muneab")
    val user2 = UserSecondary("Mohid", "Shahid")

    println("Name: ${user1.name}")
    println("LastName: ${user1.lastName}")
    println("Age: ${user1.Age}")

    println("" +
            "")

    println("Name: ${user2.name}")
    println("LastName: ${user2.lastName}")
    println("Age: ${user2.Age}")
}

class UserSecondary(var name: String, var lastName: String, var Age: Int) {
    constructor(name: String):this(name,"LastName",0){
        println("Frist Obj using this constructor")
    }
    constructor(name: String, lastName: String): this(name, lastName, 0){
        println("2nd obh is using this constructor")
    }

}
