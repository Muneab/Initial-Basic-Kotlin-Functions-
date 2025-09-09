package com.muneab.start

fun main(){
    val number = setOf(1,2,3,4,5)
    println(number.map { if (it == 3)it *100 else it * 10 })
    println(number.mapIndexedNotNull { index, value -> if (index==0)null else index * value   })
    val numbersMap = mapOf("key 1" to 1,"key 2" to 2,"key 3" to 3,"key 4" to 4 )
    println(numbersMap.mapKeys { it.key.uppercase() })
    println(numbersMap.mapValues { it.value + it.key.length })

    println("" +
            "")

    val colors = listOf("red","blue","Green", "black")
    val animals = listOf("Snake", "dolphine", "parrot","panguin")
    println(colors zip animals)
    println(colors.zip(animals){colors, animal -> "The ${animal.replaceFirstChar { it.uppercase() }}is $colors"})

    println("" +
            "")

    val numberPairs= listOf("one" to 1, "two" to 2, "three" to 3, "four" to 4)
    println(numberPairs)
    println(numberPairs.unzip())

    println("" +
            "")

val number1 = listOf("one", "two", "Three", "four")
    println(number1.associateWith { it.length })
    println(number1.associateBy { it.first().uppercase() })
    println(number1.associateBy (keySelector = {it.first().uppercase()}, valueTransform = {it.length}))
println("" +
        " ")
    // joinTo function

    val numberString = listOf("Muneab","Bilal","Nouman","Nabeel")
    println(numberString)
    println(numberString.joinToString())

    val listSting = StringBuffer("The list of name is:")
    println(numberString.joinTo(listSting))

    println(numberString.joinToString(separator = "->", prefix = "Start:", postfix = " End."))

    val numberNew = (1..100).toList()
    println(numberNew.joinToString(limit = 15, truncated = ".... And So on"))

    println(numberString.joinToString { "Name: ${it.uppercase()}" })

    //Filtering in kotlin



}