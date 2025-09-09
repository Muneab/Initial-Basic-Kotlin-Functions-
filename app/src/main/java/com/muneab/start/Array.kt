package com.muneab.start

fun main() {
    /*val name = arrayOf("Muneab","Ali","BBilal","Nouman")
    val diffElement= arrayOf(2,3,5,78,"Hammad 1","R")

    name[0]= "Shahid"
    println("First element of array is : ${name[0]}")
    println("First element of array is : ${name.size}")

    // 2nd wali ma sa bas string agr print karwany

    for (i in name){
        println(i)
    }
    // agar sary karwany hn
    println("printing all array")
    for (i in diffElement){
        println(i)
    }

    println("only numbers in array are printed")

    for (i in diffElement){
        if (i is Int){
            println(i)
        }
    }*/

   /* val max = findMax(arrayOf(3,5,1,8,6,9,10))
    val min = findMin(arrayOf(65,26,9,1,3,7,100,6548))
    println("Max value is : $max")
    println("Min value is : $min")*/

    val max= findMinAndMax(arrayOf(20,40,60,85,95,100),true)
    val min= findMinAndMax(arrayOf(20,40,60,85,95,100),false)
    println("The Max value is = $max")
    println("The Min value is = $min")
}

fun findMax(numbers:Array<Int>):Int{
    var max = numbers[0]
    for (i in numbers){
        if (i>max){
            max=i
        }
    }
    return max
}

fun findMin(numbers:Array<Int>):Int{
    var min = numbers[0]
    for (i in numbers){
        if (i<min){
            min=i
        }
    }
    return min }


    fun findMinAndMax(numbers: Array<Int>, searchMax:Boolean):Int{
        var max= numbers[0]
        var min = max
        if (searchMax){
            for (i in numbers){
                if (i > max){
                    max=i
                }
            }
            return max
        }
        else{
            for (i in numbers){
                if (i<min){
                    min=i
                }
            }
            return min
        }
    }

