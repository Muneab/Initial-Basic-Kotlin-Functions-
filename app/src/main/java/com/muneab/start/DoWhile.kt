package com.muneab.start

fun main(){

//    var number = 0
//    while (number > 10){
//        println(number)
//        number++
//    }

//    var number = 10
//    do {
//        println(number)
//    }
//        while (number>10)
//
//    var number = 0
//    while (number < 10){
//        number++
//        if (number == 7) // (number >2 && number <8)  (number in 1..3) ()
//        {
//            continue // agar yahan "break" ho ga to code agy nahi chaly ga but agr continoue ho ga to code current ko skip
//            // kar k agy chala jay ga
//        }
//        println(number)
//    }

    var  number = 0
    outer@ while (number<5){
        number++
        println(number)
        var i =0
//loop ko break kar da ga start sa jahan pahla outer ha
while (i<5)  break@outer
{
    i++
    println("***$i")
}
}

//even number print karwany ka tarika
    //nichy jo comment hoa hn agr onhy chalyn ga to b same result ay ga
    // both if statments are true
    var num = 1
    var lastNumber= 20
    var evenNumberCount= 0

    while (num <= lastNumber) {
        num++
//        if (!isEvenNumber(num)){
//            continue
//        }

        if ((num % 2)!=0){
            continue
        }
        evenNumberCount++
        println(num)
    }

    print("print now using for loop")
    for (i in 1..20 ){
        if ((i % 2) !=0){
            continue
        }
        evenNumberCount++
        println(i)
    }
    println("Total even are = $evenNumberCount")

}
//fun isEvenNumber(num: Int):Boolean{
//    return (num % 2)==0
//}