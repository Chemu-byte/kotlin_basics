/* class is a blueprint and an object is a real thing built from the
blueprint
*/
fun main() {
    val emp1 =Employee()
    emp1.name="Henry"
    emp1.age=43
    emp1.salary=90000

    val f1 = Fruit()
    f1.name = "Banana"
    f1.colour = "Yellow"
    f1.amount = 7
    println("${emp1.name} earns ${emp1.salary}")
    println("${f1.name} is good especially when eaten if ${f1.colour}")


}
class Employee{
    var name = ""
    var age = 0
    var salary = 0
}
class Fruit {
    var name = ""
    var colour = ""
    var amount = 0


}