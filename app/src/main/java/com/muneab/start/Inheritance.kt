package com.muneab.start


fun main() {
    val view= View()
    val button= Button("login", "Center")
    val roundButton= RoundButton("sign up", "center", 38)

    view.draw()
    button.draw()
    roundButton.draw()
}

open class View(){
    open fun draw(){
        println("Draw the View")
    }
}

open class Button(val text:String, val orientation:String):View(){
    override fun draw() {
        println("Draw the button")
        super.draw()
    }
}

class RoundButton(text: String, orientation: String, val corner: Int):Button(text,orientation){
    override fun draw() {
        println("Draw the round button")
    }
}