//variables are named containers tht store data by using the = sign
//variables are assigned to either val or var
//val is unchanged and can be used later in the program just as it is
//var ca be changed
fun main () {
    student()
    employee()
    employee2()
    employee3()
    employee4()
}
fun student() {
    var name = "June"
    val born = 2004
    var age = 2026 - born
    var new = age + 1
    //$ in kotlin means "insert the value of this variable here". It is called a string template.
    println("$name is $age years old")
    println("Next year $name will be $new years old")
    println(name)
    println(born)
}
fun employee() {
    var name = "Henry"
    val salary = 20000
    println("$name earns $salary")
}

//variables have types like integers and string. It is not a must for them to be defined,but
//you can if you want to.
fun employee2() {
    var name: String ="Judy"
    val age: Int = 34
    println("$name is $age years old")
}
//it is possible not to assign a value to a variable and do that later on,but then it means you MUST
//specify the type of variable
fun employee3(){
    var name:String
    name ="Cavil"
    val born : Int
    born = 1983
    println("$name was born in $born")
}
//to show how val is unchangeable
fun employee4() {
    /*changing var has no issue
     */
    var name = "Jimin"
    name = "Jin"
    /*val age = 31
    age =28
    brings an error because of the attempt to changed val. It should be:
     */
    val age = 31
    //what will be printed is the new replaced variable
    println("$name is $age years old")

}