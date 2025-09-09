package com.muneab.start

fun main(){
    val numbers= mutableListOf<Int>(2,3,5,76,67,33,99,8,9)
    numbers.sorted().forEach { println(it) }

    val  laptops= mutableListOf(
        Laptop("Dell",2021,4),
        Laptop("Apple",2025,16),
        Laptop("Acer",1990,5)
    )

    laptops.sortedBy { it.brand }.forEach { println(it) }
    println("\n")
    laptops.sortedBy { it.year }.forEach { println(it) }
    println("\n")
    laptops.sortedBy { it.ram }.forEach { println(it) }
    println("\n")

    laptops.sortedWith(compareBy { it.brand }).forEach { println(it) }
    println("\n")
    laptops.sortedWith(compareBy { it.year }).forEach { println(it) }
    println("\n")
    laptops.sortedWith(compareBy { it.ram }).forEach { println(it) }



}

data class Laptop(val brand: String, val year:Int,val ram:Int)