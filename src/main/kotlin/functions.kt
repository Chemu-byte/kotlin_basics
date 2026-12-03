//A function is a block of code that does one job. You write it once and run it
// whenever you call it.

fun main() {
    greet()
    greet1("June")
    println(add(5,6))
    println(square(4))
    welcome()
    welcome("Jin")
    println(grade(75))
}
// 1. basic function with no input
fun greet() {
    println("Hello")
}

// 2. Parameters. Parameters are specified after the function name and are inside the parantheses
//Multiple parameters are separated with a comma. You must specify the type of
//parameter. (Int,String)

fun greet1( name:String){
    println("Hello $name")

}
// 3. With a return value(output)
fun add(a:Int,b:Int): Int{
    return a+b
}

// 4. Single-expression (short form)
fun square(n: Int) = n * n

// 5. Default parameter value
fun welcome(name: String = "friend") {
    println("Welcome, $name")
}

// 6. Using if/when inside a function
fun grade(marks: Int): String {
    return when (marks) {
        in 70..100 -> "A"
        in 50..69 -> "Pass"
        else -> "Fail"
    }
}
