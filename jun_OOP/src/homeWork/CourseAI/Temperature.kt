package homeWork.CourseAI

class Celsius(val value: Double)

class Fahrenheit(val value: Double)

class Converter(){
    fun toFahrenheit(c: Celsius): Fahrenheit {
        val value : Double = c.value * 9 / 5 + 32
        return Fahrenheit(value)
    }
    fun toCelsius(f: Fahrenheit): Celsius {
        val value : Double = (f.value - 32) * 5 / 9
        return Celsius(value)
    }

    fun printTemperature(c: Celsius,f: Fahrenheit) {
        println("Температура в цельсиях = ${c.value}")
        println("Температура в фаренгейтах = ${f.value}")
    }
}


fun main() {
    val converter = Converter()

    // Шаг 1: Создаем 100 градусов Цельсия
    val startCelsius = Celsius(100.0)

    // Шаг 2: Переводим в Фаренгейты
    val convertedFahrenheit = converter.toFahrenheit(startCelsius)

    // Шаг 3: Переводим полученные Фаренгейты ОБРАТНО в Цельсии
    val convertedCelsius = converter.toCelsius(convertedFahrenheit)
    converter.printTemperature(convertedCelsius,convertedFahrenheit)
}