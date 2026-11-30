package homeWork.CourseAI

import kotlin.random.Random


class Spaceship {
    val lasersCount: Int
    val shieldsPower: Int
    val enginesCount: Int
    val crewCapacity: Int
    val cargoCapacity: Int

    constructor(lasersCount: Int, shieldsPower: Int, enginesCount: Int, crewCapacity: Int, cargoCapacity: Int) {
        this.lasersCount = lasersCount
        this.shieldsPower = shieldsPower
        this.enginesCount = enginesCount
        this.crewCapacity = crewCapacity
        this.cargoCapacity = cargoCapacity
    }

    constructor(baseStat: Int) : this(
        lasersCount = baseStat, shieldsPower = baseStat,
        enginesCount = baseStat, crewCapacity = baseStat, cargoCapacity = baseStat
    )

    constructor() : this(
        Random.nextInt(10, 100),
        Random.nextInt(10, 100),
        Random.nextInt(10, 100),
        Random.nextInt(10, 100),
        Random.nextInt(10, 100),
    )

    fun printInfo() {
        println("Лазеры: $lasersCount")
        println("Щиты: $shieldsPower")
        println("Двигателей: $enginesCount")
        println("Вместимость экипажа: $crewCapacity")
        println("Грузоподъемность: $cargoCapacity")
    }

}

fun main() {
    val input = readln().split(" ")
    val lasersCount = input[0].toInt()
    val shieldsPower = input[1].toInt()
    val enginesCount = input[2].toInt()
    val crewCapacity = input[3].toInt()
    val cargoCapacity = input[4].toInt()

    val myShip = Spaceship(lasersCount, shieldsPower, enginesCount, crewCapacity, cargoCapacity)
    myShip.printInfo()

}