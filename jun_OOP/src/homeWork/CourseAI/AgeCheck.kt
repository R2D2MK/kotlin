package homeWork.CourseAI

class Person(val name: String, val age: Int) {

}

class Guard() {
    fun canEnter(person: Person): Boolean {
        if (person.age >= 18) {
            return true
        }
        return false
    }

    fun printUserGuard(person: Person) {
        println(
            "${person.name} может войти: ${canEnter(person)}"
        )
    }

}


fun main() {
    val userAnna = Person("Anna", 19)
    val userTim = Person("Tim", 11)
    Guard().printUserGuard(userAnna)
    Guard().printUserGuard(userTim)
}