package com.muneab.start

fun main(){
    val number = listOf("one","two","Three","Four","five","Six")
    println(number.slice(1..3))
    println(number.slice(0..4 step 2))
    println(number.slice(setOf(3,5,0)))

    println("" +
            "")

    println(number.take(3))
    println(number.takeLast(3))
    println(number.drop(1))
    println(number.dropLast(5))

    println("" +
            "")

    println(number.takeWhile { !it.startsWith("f") })
    println(number.takeLastWhile { it != "three" })
    println(number.dropWhile { it.length==3 })
    println(number.dropLastWhile { it.contains("i") })

    println("" +
            "")

val number1 = (0..13).toList()
    println(number1.chunked(3))
    println(number1.chunked(3){it.sum()})

    println("" +
            "")

        val number2 = listOf(1,2,4,5,67,8)
    println("The Sum is ${number2.sum()}")
    println("The Count is ${number2.count()}")
    println("The Avg is ${number2.average()}")
    println("The Maxx Value is ${number2.maxOrNull()}")
    println("The Min value is ${number2.minOrNull()}")


}