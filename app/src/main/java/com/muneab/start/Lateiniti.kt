package com.muneab.start

fun  main(){
    val user= Usernew("Muneab", "Shahid", 23)
        user.favouritFood= "Biryani"
    println(user.favouritFood)
}

class Usernew(var firstname: String, Lastname: String, var Age:Int){

    lateinit var favouritFood: String
}