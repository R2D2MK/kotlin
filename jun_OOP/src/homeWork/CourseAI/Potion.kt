package CourseAI

import kotlin.random.Random


class Potion {
    val healthRestore: Int
    val manaRestore: Int
    val buffDuration: Int
    val toxicity: Int
    val price: Int

    constructor(healthRestore: Int, manaRestore: Int, buffDuration: Int,toxicity: Int,price: Int) {
        this.healthRestore = healthRestore
        this.manaRestore = manaRestore
        this.buffDuration = buffDuration
        this.toxicity = toxicity
        this.price = price
    }

    constructor(power: Int) : this(healthRestore = power, manaRestore = power,buffDuration = power,toxicity = power,price = power)

    constructor() : this(
        Random.nextInt(1, 50),
        Random.nextInt(1, 50),
        Random.nextInt(1, 50),
        Random.nextInt(1, 50),
        Random.nextInt(1, 50)

    )

    fun printInfo() {
        println("Восстановление здоровья: $healthRestore")
        println("Восстановление маны: $manaRestore")
        println("Длительность эффекта   : $buffDuration")
        println("Токсичность: $toxicity")
        println("Цена: $price")
    }

}

fun main() {
    val potion1 = Potion(healthRestore = 100, manaRestore = 20, buffDuration = 30, toxicity = 11, price = 10_000)

    val potion2 = Potion(power = 15)

    val potion3 = Potion()

    potion1.printInfo()
    println()
    potion2.printInfo()
    println()
    potion3.printInfo()


}