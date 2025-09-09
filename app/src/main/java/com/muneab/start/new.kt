package com.muneab.start

//val data1: String = "Hello "+ "world"
//
//val data2: String= """
//
//    Muneab
//    Shahid
//
//    $data1
//""".trimIndent()




fun main(args: Array<String>) {

//    var array= arrayOf(1, "one", true)
//    println("${array[0]}....${array[1]}.....${array[2]}")
//    println("size:${array.size}..${array.get(0)}..${array.get(2)}")
//
//    var array2 = arrayOfNulls<Any>(3)
//    array2[0]= 1
//    array2[1]= "Muneab"
//    array2[2]= true
//    println("${array2[0]}   ${array2[1]}  ${array2[2]}")



//    EmptyArray()
//    new(args)
//    new2(5,100)

    print("Enter a value: ")
    val input = readLine()  // Read user input

    val args: Any = when {
        input?.toIntOrNull() != null -> input.toInt()  // Convert to Int if possible
        else -> input ?: ""  // Keep as String if not a number
    }

    test(args)  // Call function with user input


    val list= listOf<String>("Muneab", "Bilal", "Nouman")
    for ((indexx,valuee) in list.withIndex()){
        println("indexx : $indexx, valuee: $valuee ")
    }

    val obj  =user()
    obj.data


}
 class user {
     val data : String by lazy {
         println("Muneab")
         "Shahid"
     }
 }


class EmptyArray {

    var emptyArray = Array<String>(3) { "" }  // Create an empty array with 3 elements

    init {
        emptyArray[0] = "Muneab"
        emptyArray[1] = "Bilal"
        emptyArray[2] = "Nouman"

        println("${emptyArray[0]}   ${emptyArray[1]}   ${emptyArray[2]}")
    }
}

fun new (args: Array<String>): Unit {
    var array3 = arrayOfNulls<Any>(3)
    array3[0]= 1
    array3[1]= "Muneab"
    array3[2]= true
    println("${array3[0]}   ${array3[1]}  ${array3[2]}")

    var list = listOf<Int>(10,20)
    list.forEach { println(it) }
    // list.add(50)   not allowed in immutable list

    var mutableList = mutableListOf<Int>(50,70)
    mutableList.add(100)
    mutableList.forEach { println(it) }


}
// jo b chiz ha fun ya class osy mmain fun ma zaror call karna ha.

fun new2(a:Int, b:Int)= println(a+b) // single expression fun


fun test(args: Any){
    when(args){
        1 -> println("Args is 1")
        10 , 20 -> println("Args is 10 and 20")
        30 ->{
            val result = args as Int * 10
            println("Args is 30, reuslt is $result")
        }
        "hello" -> println("Args is hello")
        is Int-> println("Args is int but not 1 10 30 and 20")
        is String -> println("Args is string but not hellow")
        else -> println("unknow data")

    }
}