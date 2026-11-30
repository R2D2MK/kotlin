package homeWork.powerTool

class AngleGrinder(
    val discDiameter: Int, //диаметр диска
    val isSmoothStart: Boolean, //наличие системы плавного пуска
    val isDustProtection: Boolean, //наличие защиты от пыли
    brand: String, // марка
    model: String, // модель
    power: Int, // мощность
    weight: Double, // вес
    cableLength: Int, // длина кабеля
    price: Price, // цена
    voltage: Int, // напряжение
): PowerTool(brand, model, power, weight, cableLength, price, voltage){
    override fun turnOn() {
        println("УШМ режет")
    }
}