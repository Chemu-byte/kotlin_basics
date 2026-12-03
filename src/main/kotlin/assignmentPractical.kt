fun main() {
    // Instantiating (creating) student objects
    val student1 = Student("June Wanjiku", "CS/001/2024", "Computer Science", 21, 78)
    val student2 = Student("Jin Ray", "IT/014/2024", "Information Technology", 22, 64)
    val student3 = Student("Nina Okafor", "CS/027/2024", "Computer Science", 20, 45)

    // Using the objects
    student1.displayInfo()
    student2.displayInfo()
    student3.displayInfo()

    // Changing an object's data
    student3.updateMarks(58)
    println("${student3.name}'s new grade: ${student3.grade()}")
}


// Student class: a blueprint for student objects
class Student(
    val name: String,
    val regNumber: String,
    val course: String,
    var age: Int,
    var marks: Int
) {
    // Method: print the student's details
    fun displayInfo() {
        println("Name: $name")
        println("Reg No: $regNumber")
        println("Course: $course")
        println("Age: $age")
        println("Marks: $marks")
        println("Grade: ${grade()}")
        println("------------------")
    }

    // Method: work out the grade from the marks
    fun grade(): String {
        return when (marks) {
            in 70..100 -> "A"
            in 60..69 -> "B"
            in 50..59 -> "C"
            in 40..49 -> "D"
            else -> "Fail"
        }
    }

    // Method: change the student's marks
    fun updateMarks(newMarks: Int) {
        marks = newMarks
        println("$name's marks updated to $marks")
    }
}

