package homeWork.Enum.AI


fun action(light: TrafficLight) {
    println(light.title)
}

fun main() {
    for (light in TrafficLight.entries) {
        action(light)
    }
}