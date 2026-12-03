//operators are symbols that perform an action on values like adding,comparing or combining them

fun main() {
    sum()
    sub()
    mult()
    div()
    mod()
    inc()
    dec()
    eql()
    nt()
    grt()
    less()
    greaterOrEqual()
    lessOrEqual()
    logicalAnd()
    logicalOr()
    logicalNot()
}
                // ARITHMETIC OPERATORS
   //Assignment operators
//Addition +
        fun sum() {
            var x = 10 + 23
            println(x)
            var y =78
            y +=2
            println(y)
        }
//Subtraction -
fun sub() {
    var z=8
    z -=5
    println(z)
}

//Multiplication *
fun mult() {
    var x= 3
    x *= 3
    println(x)
}
//Division /
fun div() {
    var x=8
    x /=2
    println(x)
}
//Modulus% - returns division remainder
fun mod() {
    var z = 13
    z %= 6
    println(z)
}

//Increment (Increases value by 1)++
fun inc(){
     var b=7
    b ++
    println(b)
}
//Decrement(Decreases value by 1) --
fun dec(){
    var q =10
    q --
    println(q)
}
     //Comparison operators
//Equal to ==
     fun eql(){
         val x = 4
         val y =7
         println(x == y)
     }
//Not equal !=
fun nt() {
    val x =4
    val y = 9
    println( x != y)
}
//Greater than >
fun grt() {
    val o=9
    val k=5
    println(o >k)
}
//Less than
fun less() {
    val t =4
    val h =1
    println(t < h)
}
//Greater than or equal to >=
fun greaterOrEqual() {
    val x =7
    val y =9
    println(x >= y)
}
//Less than or equal to <=
fun lessOrEqual() {
    val s =6
    val g=9
    println(s <= g)
}


   //Logical operators: Combine tru/false conditions
//&& logical and. Returns true only if both statements are true
   fun logicalAnd() {
       val x = 3
       println(x <5 && x > 1)
   }
//Logical or:|| True if atleast one condition is true
fun logicalOr() {
    val z =9
    println(z >=4 || z <=10)
}
//Logical not!: Flips the result
fun logicalNot() {
    val p =7
    println(!(p >5 && p<4))
}