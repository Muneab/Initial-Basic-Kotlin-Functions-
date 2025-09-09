package com.muneab.start

fun main(){
    println(sum(2,5,4,45,57,84,1,3,69,7,4,1,85,852,32,1,5,5))
    println(sum2(2,5,4,45,57,84,1,3,69,7,4,1,85,852,32,1,5,5))

    for (i in 1..10){
        println(i)
    }

    for (i in 1 until 10){
        println(i)
    }
    for (i in 10 downTo 1){
        println(i)
    }
    for (i in 1..10 step 2){
        println(i)
    }



}

fun sum(vararg numbers: Int): Int{
    var result = 0
    for (number in numbers){
        result +=  number
    }
    return result
}

fun sum2(vararg digits:Int){
    digits.forEach { println(it) }
}