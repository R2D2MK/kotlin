package homeWork._3_16_serialize_deserialize


class Car(
    val make: String,
    val model: String,
    val year: Int,
    val vin: String,
    val color: String,
) {
    override fun toString(): String =
        "Car(make=$make, model=$model, year=$year, vin=$vin, color=$color)"
}

fun serialize(car: Car): String {
    return "${car.make}%${car.model}%${car.year}%${car.vin}%${car.color}"
}

fun deserialize(carAsString: String): Car {
    val properties = carAsString.split("%")
    return Car(make = properties[0], model = properties[1], year = properties[2].toInt(), vin = properties[3], color = properties.last())
}

fun main() {
    val audi = Car("German", model = "Q5", year = 1990, vin = "A1234BC", color = "BLACK")
    val audiAsString = serialize(audi)
    println(serialize(audi))
    println(deserialize(audiAsString))

}