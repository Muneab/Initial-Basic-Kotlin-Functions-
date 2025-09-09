package com.muneab.start

fun main() {

    var text: String? = "Muneab"
    text= "Ali"

    // ?. tell to compiler variable is may be null or not null " its null safty call"
    println(text?.length)


    //both are same but different method

    var name:String?
    name= null
    if (name != null){
        println(name.length)
    }
    else{
        println("variable is null")
    }

    // !! tell to the compiler the variable is not null if it will be null its give an error

    var text2: String? = null
    text2= "Bilal"
    println(text2!!.length)

    // Elvis operator shorter way
    var txt:String? = null
    txt = "txt is not null"
    var txt2 = txt ?: "txt is null variable"
    println(txt2)

        // ?: means if the first one is null means txt then show next msg if not then show txt msg
    // this is called Elvis operator

// Elvis operator longer way

    var txt4:String? = null
   // txt4 = "txt4 Not null variable"
    var txt5 = ""
    if (txt4 != null){
        txt5 = txt4
    }else{
        txt5="txt4 is null variable"

    }
    println(txt5)
}