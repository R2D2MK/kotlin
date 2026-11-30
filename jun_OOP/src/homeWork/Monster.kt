package homeWork

import kotlin.random.Random

class Monster {
    val pawsCount: Int //Кол-во лап
    val eyesCount: Int //Кол-во глаз
    val fangsCount: Int //Кол-во клыков
    val clawsCount: Int //Кол-во когтей
    val tentaclesCount: Int //Кол-во щупалец

    constructor(pawsCount: Int, eyesCount: Int, fangsCount: Int, clawsCount: Int, tentaclesCount: Int) {
        this.pawsCount = pawsCount
        this.eyesCount = eyesCount
        this.fangsCount = fangsCount
        this.clawsCount = clawsCount
        this.tentaclesCount = tentaclesCount
    }

    constructor(count: Int) : this(count, count, count, count, count)
    constructor() : this(
        pawsCount = Random.nextInt(1, 10),
        eyesCount = Random.nextInt(1, 10),
        fangsCount = Random.nextInt(1, 10),
        clawsCount = Random.nextInt(1, 10),
        tentaclesCount = Random.nextInt(1, 10),
    )

    fun printInfo() {
        println("Кол-во лап: $pawsCount")
        println("Кол-во глаз: $eyesCount")
        println("Кол-во клыков: $fangsCount")
        println("Кол-во когтей: $clawsCount")
        println("Кол-во щупалец: $tentaclesCount")
    }

}

fun main(){ //в задаче было fun task
    val input = readln().split(" ")
    val pawsCount = input[0].toInt()
    val eyesCount = input[1].toInt()
    val fangsCount = input[2].toInt()
    val clawsCount = input[3].toInt()
    val tentaclesCount = input[4].toInt()


    val monster = Monster(pawsCount, eyesCount, fangsCount, clawsCount, tentaclesCount)
    monster.printInfo()
}