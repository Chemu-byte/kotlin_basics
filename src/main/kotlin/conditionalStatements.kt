/*conditional statements let programs make decisions,running different
 code depending on whether a condition is true or false.
 */

fun main() {
    adult()
    ifElse()
    grades()
    degrees()
    ifExpressions()
    wHen()
}
//if runs code only if the condition is true
fun adult(){
    val age=18
    if (age >=18){
        println("You are an adult")
    }
}
//if...else. Has two paths,one for true and another for false
fun ifElse(){
    val marks =50
    if(marks >= 50){
        println("You passed")
    }
    else{
        println("You failed")
    }
}
fun grades() {
    val grade= 49
    if (grade >=60){
        println("Good")
    }
    else{
        println("Minimum")
    }
}
//else if to specify a new condition if the first one is false
fun degrees(){
    val degree =37
    if(degree < 21){
        println("Cold day")
    }
    else if (degree < 25){
        println("Good warm day")
    }
    else{
        println("Very hot day")
    }
}
//if as an expression. If can give you back a value that you store in a variable
fun ifExpressions() {
    val age = 20
    val status= if (age < 21){
        "Go home"
    }
    else{
        "Go to work"
    }
    println(status)
}
//when
fun wHen() {
    val marks = 70
    when(marks) {
        in 70..100 -> println("A")
        in 60..69 -> println("B")
        in 50..59 -> println("C")
        else -> println("Fail")
    }

}