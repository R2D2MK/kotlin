package homeWork.powerTool

class ChainSaw(
    val chainSawTireLength: Int, // длина шины
    val chainLinksCount: Int, // кол-во звеньев цепи
    val chainStep: Double, // шаг цепи
    brand: String, // марка
    model: String, // модель
    power: Int, // мощность
    weight: Double, // вес
    cableLength: Int, // длина кабеля
    price: Price, // цена
    voltage: Int, // напряжение
) : PowerTool(brand, model, power, weight, cableLength, price, voltage){
    override fun turnOn() {
        println("Цепная пила пилит")
    }
}