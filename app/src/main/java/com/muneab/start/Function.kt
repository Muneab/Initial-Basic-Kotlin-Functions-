package com.muneab.start

fun main(){
    Name(", Hi", 22)

    val hasInternetConnection = false
    if (hasInternetConnection){
        getData("connected")
    }else{
        showMsg()
    }

    getNum(7,10)

    val max = getMax(5,9, 10)
    println("$max")

    sendMessage(name = "Muneab")
}

fun Name(hi:String, age:Int){
    println("My name is Muneab, $hi, My age is $age")
}
fun getData(data:String){
    println("Your net is $data")
}
fun showMsg(){
    println("Your internet is not connected")
}


// fun k bad wala "Int" specify kar raha k is type return show ho ga
// -----> function overriding <-----

fun getMax(a: Int, b: Int): Int {
    if (a>b) {
        return a
    } else  {
        return b}
}
fun getMax(a: Double,  b:Double): Double{
    if (a>b){
        return a
    } else {
        return b
    }
}
fun getMax(a: Int, b: Int, c:Int): Int{
    if (a>=b && a>=c){
        return a
    } else if (b>=a && b>=c){
        return b
    }else{
        return c
    }
}

fun getNum(d: Int, e: Int) {


    if (d > e) println(d) else println(e)
}

fun sendMessage(name: String, message: String= sendText()){
    println("Name is :$name and the message is $message")
}

fun sendText():String{
    return "Ghag jao"
}
