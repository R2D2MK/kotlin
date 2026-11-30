    package homeWork.CourseAI

class Geometry {
    fun area(rect: Rectangle): Int{
        return rect.width * rect.height
    }
    fun perimeter(rect: Rectangle): Int{
        return 2 * (rect.height + rect.width)
    }
    fun printRectangle(rect: Rectangle){
        println("Площадь: ${area(rect)}")
        println("Периметр: ${perimeter(rect)}")

    }
}

    fun main() {
        val rectangle = Rectangle(5, 3)
        Geometry().printRectangle(rectangle)
    }