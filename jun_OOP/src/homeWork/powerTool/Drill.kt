package homeWork.powerTool

class Drill(
    val drillChuckDiameter: Int, // диаметр сверлильного патрона
    val minRotationSpeed: Int, // минимальная скорость вращения
    val maxRotationSpeed: Int, // максимальная скорость вращения
    brand: String, // марка
    model: String, // модель
    power: Int, // мощность
    weight: Double, // вес
    cableLength: Int, // длина кабеля
    price: Price, // цена
    voltage: Int, // напряжение
): PowerTool(brand, model, power, weight, cableLength, price, voltage){
    override fun turnOn() {
        println("Дрель сверлит")
    }
}