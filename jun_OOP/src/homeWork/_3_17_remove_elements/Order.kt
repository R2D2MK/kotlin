package homeWork._3_17_remove_elements

data class Order(
    val id: Int,
    val status: String,
    val type: String
)

fun removeCompletedOrders(orders: List<Order>, typeToRemove: String): List<Order> {
    val actualOrders = orders.filterNot { order ->
        order.status == "completed" && order.type == typeToRemove
    }
    return actualOrders
}

