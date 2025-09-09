package com.muneab.start

fun main(){

    val numbers = listOf("One", "two", "Three", "Four")
    val longerThen = numbers.filter { it.length > 3 }
    println(longerThen)

    val numberMap = mapOf("key 1" to 1,"key 2" to 2,"key 3" to 3,"key 101" to 101,)
    val filterdMap = numberMap.filter { it.key.endsWith("1")&& it.value >100 }
    println(filterdMap)

    val filterIndex = numbers.filterIndexed { index, value -> (index!=0)&&(value.length < 5)  }
    val filterNot =numbers.filterNot { it.length<=3 }
    println(filterIndex)
    println(filterNot)


    val mixedList = listOf(1,2,3,4,"A","B","C","D","Hi Muneab"," U can",false)
    mixedList.filterIsInstance<Boolean>().forEach {
        println(it)  }
        mixedList.filterIsInstance<String>().forEach {
            println(it)
        }
            mixedList.filterIsInstance<Char>().forEach {
                println(it)
            }
                mixedList.filterIsInstance<Int>().forEach {
                    println(it)
    }



    val (match, rest) = numbers.partition { it.length >3 }
    println(match)
    println(rest)

    println(numbers.any{it.endsWith("e")})
    println(numbers.none{it.endsWith("m")})
    println(numbers.all{it.length >1})

    println("/n")

    val numbers2 = mutableListOf(1,2,3,4,5)
    val pluslist= numbers2 + 6
    val minuslist = numbers2 - mutableListOf(2,4)
    println(pluslist)
    println(minuslist)


}