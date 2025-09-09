package com.muneab.start

fun main() {
     var age = 22
    var maxnumber = Int.MAX_VALUE
    var minnumber = Int.MIN_VALUE
    age = 10

    val age2: Byte = 100

var Floattno = 2.5f
    var Doubleno = 2.3

    println("My age is: $age")
    println("The max number is : $maxnumber")
    println("The min number is: $minnumber")
    println("The Float number is: $Floattno and the double is $Doubleno")

    val muneab = 20
    if (muneab < 9){
        println("number is under 10")
    }
    else if (muneab>10){
        println("Number greater then 10")
    } else {
        println("Number equal 10")
    }

    val age1 = 19
    val height = 5.9
    if (age1>=20 && height >= 5.9){
        println("this person is Quilfied")
    }
    else
    {
        println("Not Quilfied")
    }

    // Print using with variable in If then else
    val age3 = 20
    val lenght = 5.5
    val result = if (age3>=20 || lenght >=6){
        println(" He or She is Eligible")
        "Passed"
    } else {
        println(" Not Eligible")
        "Failed"
    }
    println("$result")

    val wali = 1
    when (wali){
        in 1..10 -> println("Ranged number")
        9 -> println("Wali age is $wali")
        10 -> println("Wali age is $wali")
        13 -> println("Wali age is $wali")
        else -> println("Wali age is $wali")
    }

}