package com.muneab.start

fun main(){

    var x = 5
    val y = 3.0
    println("x + y = ${x+y}")
    println("x - y = ${x-y}")
    println("x * y = ${x*y}")
    println("x / y = ${x/y}")
    println("x % y = ${x%y}")

    var result = x + y
      result += 2
    println("result is : $result")

    println("3+4+5*6: ${(3+4+5)*6}")

    x = 0
    println("x = ${x++}") // x++ ka matlab ha k pahly humy x ki value show karway ga bad ma increment ho ga
    println("x= ${++x}") // ++x ka matlab ha k pahly increment ho ga bad ma value show ho gi

    println("x = ${x--}")
    println("x= ${--x}")




}