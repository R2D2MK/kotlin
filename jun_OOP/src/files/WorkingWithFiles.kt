package files

import java.io.File

fun main() {
    val operationCodes = files.OperationCode.entries
    val file = File("todo_list.txt")

    fun showTasks() {
        val content = file.readText().trim()
        val items = content.split("\n")
        for ((index, task) in items.withIndex()) {
            println("$index - $task")
        }
    }

    fun registerTask() {
        print("Enter a new item: ")
        val item = readln()
        file.appendText("$item\n")
    }


    while (true) {
        print("Enter the operation code. ")
        for ((index, code) in operationCodes.withIndex()) {
            print("$index - ${code.title}")
            if (index < operationCodes.size - 1) {
                print(", ")
            } else {
                print(": ")
            }
        }
        val operationIndex = readln().toInt()
        val operationCode = operationCodes[operationIndex]
        when (operationCode) {
            files.OperationCode.EXIT -> break
            files.OperationCode.REGISTER_NEW_ITEM -> registerTask()
            files.OperationCode.SHOW_ALL_ITEMS -> showTasks()
        }
    }
}