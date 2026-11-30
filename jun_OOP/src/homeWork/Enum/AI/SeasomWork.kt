package homeWork.Enum.AI

fun main() {
    val seasons = Season.entries
    print("Выберите сезон. ")
    for ((index, season) in seasons.withIndex()) {
        print("$index - ${season.title}")
        if (index < seasons.size - 1) {
            print(", ")
        } else print(": ")
    }
    val seasonIndex  = readln().toInt()
    val finishSeason = seasons[seasonIndex]
    println("Вы выбрали: ${finishSeason.title}")
}
