package homeWork.Delivery

class Cargo(
    val length: Int = 91,
    val width: Int = 81,
    val height: Int = 46,
    val typePackaging: String,
    val netWeight: Double,
    val grossWeight: Double
) {
    fun printInfo() {
        println("Длина: $length")
        println("Ширина: $width")
        println("Высота: $height")
        println("Тип упаковки: $typePackaging")
        println("Вес нетто: $netWeight")
        println("Вес брутто: $grossWeight")
    }
}