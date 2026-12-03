

/*
Data types in Kotlin:
Integers (Byte, Short, Int, Long) - whole numbers
Floating point (Float, Double)    - decimal numbers
Booleans (Boolean)                - true or false
Characters (Char)                 - one character, single quotes
Strings (String)                  - text, double quotes
Arrays                            - a collection of values of the same type
*/

fun main() {
    integers()
    floatingPoint()
    booleans()
    characters()
    strings()
    typeInference()
    conversions()
    //arrays()
}

// INTEGERS: whole numbers, divided by size
fun integers() {
    println("--- Integers ---")
    val myByte: Byte = 100
    val myShort: Short = 5000
    val myInt: Int = 2000000
    val myLong: Long = 8_000_000_000L
    println(myByte)
    println(myShort)
    println(myInt)
    println(myLong)
}

// FLOATING POINT: numbers with decimals
fun floatingPoint() {
    println("--- Floating point ---")
    val myFloat: Float = 49.99F
    val myDouble: Double = 3.14159265359
    println(myFloat)
    println(myDouble)
}

// BOOLEANS: only true or false
// comparisons give Booleans: true
fun booleans() {
    println("--- Booleans ---")
    val isStudent: Boolean = true
    val hasPaid: Boolean = false
    println(isStudent)
    println(hasPaid)
    println(10 > 5)
}

// CHARACTERS: a single character in single quotes
fun characters() {
    println("--- Characters ---")
    val grade: Char = 'A'
    val symbol: Char = '$'
    println(grade)
    println(symbol)
}

// STRINGS: text in double quotes
fun strings() {
    println("--- Strings ---")
    val name: String = "June Wanjiku"
    println(name)
    println(name.length)
    println(name.uppercase())
    println("Hello, $name")
}

// TYPE INFERENCE: Kotlin works out the type by itself
fun typeInference() {
    println("--- Type inference ---")
    val a = 21
    val b = 49.99
    val c = "Kotlin"
    val d = true
    val e = 'K'
    //Int
    println("$a is ${a::class.simpleName}")
    // Double
    println("$b is ${b::class.simpleName}")
    // String
    println("$c is ${c::class.simpleName}")
    // Boolean
    println("$d is ${d::class.simpleName}")
    // Char
    println("$e is ${e::class.simpleName}")   // Char
}

// CONVERSIONS: changing one type into another
fun conversions() {
    println("--- Conversions ---")
    val born = "2004"
    val bornYear = born.toInt()
    println("Age in 2026: ${2026 - bornYear}")

    val x = 7
    println(x / 2)
    println(x.toDouble() / 2)
    println(9.8.toInt())
    println(100.toString() + "%")
}

// ARRAYS: several values of the same type
/*fun arrays() {
    println("--- Arrays ---")
    val marks = arrayOf(78, 64, 45)
    println(marks[0])
    println(marks[2])
    println(marks.size)
    marks[2] = 58
    println(marks.joinToString())   */