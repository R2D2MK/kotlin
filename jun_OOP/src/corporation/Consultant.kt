package corporation

import kotlin.random.Random

class Consultant(
    name: String,
    age: Int = 0,
) : Worker(name = name, age = age) {
    override fun work() {
        serveCustomers()
    }

    fun sayHello() {
        print("Hello! My name is $name.")
        if (age > 0) {
            print("I am $age years old\n")
        }
    }

    fun serveCustomers(): Int {
        val count = Random.nextInt(0, 101)
        repeat(count) {
            print("Client is service...")
        }
        println()
        return count
    }
}