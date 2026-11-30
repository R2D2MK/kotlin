package homeWork.powerTool

open class PowerTool(
   val brand: String, // марка
   val model: String, // модель
   val power: Int, // мощность
   val weight: Double, // вес
   val cableLength: Int, // длина кабеля
   val price: Price, // цена
   val voltage: Int, // напряжение
) {
   open fun turnOn(){

   }
}
