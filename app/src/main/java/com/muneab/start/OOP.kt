package com.muneab.start

fun main(){
    val car1 = Car("BMW       ","M3",700,4)

    /*  we dont need this now Q k hum na constructor k through kiya ha class k agy parameter define
    kar k
  car1.name= "BMW"
    car1.model= "M3"
    car1.HP = 700
    car1.door= 4*/

    println("Name: =${car1.name}")
    println("Model: =${car1.model}")
    println("HP: =${car1.HP}")
    println("Doors: =${car1.door}")

    car1.move()
    car1.stop()

    println("" +
            "")

    val car2 = Car("Mercedes","G class", 500, 4)
    /* Same for this
    car2.name= "Mercedes"
    car2.model="G Class"
    car2.HP= 500
    car2.door= 4*/

    println("Name: ${car2.name}")
    println("Model: ${car2.model}")
    println("HP: ${car2.HP}")
    print("Doors: ${car2.door}")

    car2.move()
    car2.stop()

}
//primary constructor
class Car( name: String, var model: String, var HP: Int, doors:Int) {
    var name = name.trim()      // agr hum oper class ka agy define kar dyn ga to assign karny sa pahly koi validation apply nahi ho gi
    // jesy spacing khatam kani ya upper case ka dehan rakhna
    var door = doors


    // oper class k ander b define kar k var likh sakty hn or nichy jesy b ^

    fun move() {
        println("Car $name is moving")
    }

    fun stop(){
        println("Car $name is stop")
    }

}