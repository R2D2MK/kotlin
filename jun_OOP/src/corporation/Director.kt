package corporation

class Director(
    name: String,
    age: Int,
) : Worker(name = name, age = age) {
    override fun work() {
        println("I'm drinking coffee...")
    }

    fun takeCoffee(assistant: Assistant) {
        assistant.bringCoffee()
        val drinkName = assistant.bringCoffee()
        println("Thank you ${assistant.name}! The $drinkName is very tasty :)")

    }

    fun getConsultantWork(consultant: Consultant) {
        val count = consultant.serveCustomers()
        println("corporation.Consultant ${consultant.name} served $count customers")
    }

}