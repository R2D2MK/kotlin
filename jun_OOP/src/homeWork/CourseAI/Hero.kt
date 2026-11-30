package CourseAI

import kotlin.random.Random


class Hero {
    val strength: Int
    val agility: Int
    val intelligence: Int
    val stamina: Int
    val charisma: Int

    constructor(strength: Int, agility: Int, intelligence: Int,stamina: Int,charisma: Int) {
        this.strength = strength
        this.agility = agility
        this.intelligence = intelligence
        this.stamina = stamina
        this.charisma = charisma
    }

    constructor(allStats: Int) : this(strength = allStats, agility = allStats,intelligence = allStats,stamina = allStats,charisma = allStats)

    constructor() : this(
        Random.nextInt(1, 20),
        Random.nextInt(1, 20),
        Random.nextInt(1, 20),
        Random.nextInt(1, 20),
        Random.nextInt(1, 20)

    )

    fun printInfo() {
        println("Сила: $strength")
        println("Ловкость: $agility")
        println("Интеллект: $intelligence")
        println("Выносливость: $stamina")
        println("Харизма: $charisma")
    }

}

fun main() {
    val input = readln().toInt()

    val myHero = Hero(input)
    myHero.printInfo()


}