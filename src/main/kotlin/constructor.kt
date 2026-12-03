fun main() {
    //car object
    val cr1= Car("Mazda","Atenza",2016)
    println("${cr1.name} ${cr1.model} ${cr1.year}")

    val s = Student1("June", 22)
    s.introduce()
    s.haveBirthday()
    s.introduce()

    val book=Book("Things Fall Apart", "Chinua Achebe")
    book.borrow()
    book.borrow()


}
//Passing value straight in when creating an object
class Car (val name: String, val model: String, val year: Int)

//functions inside a class
class Student1(val name: String,var age: Int){
    fun introduce() {
        println("Hey I'm $name and I'm $age years old")
    }
    fun haveBirthday() {
        age++
    }
}
//Everything together
class Book(val name: String, val author: String, var available: Boolean=true){
    fun borrow() {
        if (available) {
            available = false
            println("You borrowed $name")
            }
        else{
            println("$name already borrowed out")
        }
    }
}
