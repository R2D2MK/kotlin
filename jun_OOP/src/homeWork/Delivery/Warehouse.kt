package homeWork.Delivery

class Warehouse() {
    fun getPack(deliveryObject: DeliveryObject): Pack {
        // 1. ЧИТАЮ поля входного объекта:   deliveryObject.length
        // 2. ВЫЧИСЛЯЮ новые значения:        length + 1
        // 3. СОЗДАЮ и ВОЗВРАЩАЮ новый объект: return Pack(...)
        return Pack(
            length = deliveryObject.length + 1,
            width = deliveryObject.width + 1,
            height = deliveryObject.height + 1,
            weight = 0.3,

            )
    }

    fun packCargo(deliveryObject: DeliveryObject): Cargo {
        val pack = getPack(deliveryObject)
        return Cargo(
            length = pack.length,
            width = pack.width,
            height = pack.height,
            typePackaging = pack.type,
            netWeight = deliveryObject.weight,
            grossWeight = pack.weight + deliveryObject.weight,
        )
    }
}

fun main() {
    val input = readln().split(" ")
    val length: Int = input[0].toInt()
    val width: Int = input[1].toInt()
    val height: Int = input[2].toInt()
    val weight: Double = input[3].toDouble()
    val deliveryObject = DeliveryObject(length, width, height, weight)
    Warehouse().packCargo(deliveryObject).printInfo()
}