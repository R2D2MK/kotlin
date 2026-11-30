package homeWork

class Car {
    val brand: String
    val model: String
    val enginePower: Int
    val bodyColor: String

    constructor(brand: String, model: String, enginePower: Int, bodyColor: String) {
        this.brand = brand
        this.model = model
        this.enginePower = enginePower
        this.bodyColor = bodyColor
    }

    fun printInfo() {
        println("$brand $model $enginePower л.с. $bodyColor")
    }

    fun drive() {
        if (this.enginePower >= 120) {
            println("Еду быстро, но недалеко на ${this.brand} ${this.model}")
        } else
            println("Еду далеко, но небыстро на ${this.brand} ${this.model}")

    }

    fun refuel(nameFuelStation: String, brandFuel: String, countLiters: Int) {
        println(
            "Произведена заправка на АЗС \"$nameFuelStation\"\n" +
                    "Марка бензина: $brandFuel\n" +
                    "Кол-во литров: $countLiters"
        )
    }
    
}

fun main() { //в задаче было fun task
    val input = readln().split(" ")
    val brand = input[0]
    val model = input[1]
    val enginePower = input[2].toInt()
    val bodyColor = input[3]


    val myCar = Car(brand, model, enginePower, bodyColor)
    myCar.printInfo()

}