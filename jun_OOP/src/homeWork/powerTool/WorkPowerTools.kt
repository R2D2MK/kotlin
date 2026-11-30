package homeWork.powerTool

open class HowePowerTool(
    val brand: String,
    val model: String,
) {
    open fun turnOn() {
        println("Электроинструмент включен")
    }
}
class HomeDrill(
    brand: String,
    model: String,
    val drillChuckDiameter: Int,
): HowePowerTool(brand, model) {
    override fun turnOn() {
        println("Дрель сверлит")
    }
}
class HomeAngleGrinder(
    brand: String,
    model: String,
    val discDiameter: Int,
): HowePowerTool(brand, model) {
    override fun turnOn() {
        println("УШМ режет")
    }
}

class HomeChainSaw(
    brand: String,
    model: String,
    val chainSawTireLength: Int,
): HowePowerTool(brand, model) {
    override fun turnOn() {
        println("Цепная пила пилит")
    }
}
fun main() {
    val drill = HomeDrill("Bosch", "PSB 500", 13)
    val angleGrinder = HomeAngleGrinder("Makita", "GA 4030", 125)
    val chainSaw = HomeChainSaw("Denzel", "CS-45", 20)

    // создайте здесь коллекцию инструментов и в цикле вызовите у них метод turnOn()
    val powerTools = listOf<HowePowerTool>(drill, angleGrinder, chainSaw)
    for (tool in powerTools) {
        tool.turnOn()
    }
}