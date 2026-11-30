package corporation

open class ProductCard(
    val name: String = "noName",
    val brand: String = "noBrand",
    val price: Int = 0
) {

    open fun printInfo() {
        print("Name: ${this.name} Brand: ${this.brand} Price: ${this.price} ")
    }
}