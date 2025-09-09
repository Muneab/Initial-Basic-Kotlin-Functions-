package com.muneab.start

fun main() {
    val age = 15
    if (age >23){
        println("Muneab is older then 23")
    }
    else if(age<20 && age==23) // && means jab dono conditions same ho gi tab ya work kary gi
    {
        println("Muneab is younger")
    }
    else{
        println("muneab is baby")
    }


    val eat = true
    val drink = true
    if (eat || !drink){
        println("He got the food") // || ka matlab ha k koi ak b sahi hoi to kam chal jay ga
    }
    else if (!eat || drink){
        println("He got drink")
    }
    else{
        println("He is hungry")
    }

    val num1 = -3
    val num2 = -5
    val text = if (num1>=0 || num2<=0)
        "condition is true"
    else
        "condition is false"
    println("$text")

//    --------------------------> When statment <-------------------------------- //
    val muneab = 13

    val year = when {
                    muneab == 10 || muneab== 25 || muneab== 23 -> "Muneab age is $muneab"
        //10, 25, 23 -> "Muneab age is $muneab"

        muneab >=10 && muneab <= 23 -> "muneab age is $muneab"
         //   in 10..25 -> "Age btw 10 to 25"


        else -> "He is not in the required age. User's age is $muneab"
    }

    println(year)


}
