fun whoAmI(value: Any): String {
    return value::class.simpleName ?: "Unknown"
}

fun main() {
    println(whoAmI(2))
    println(whoAmI("Ayubowan"))
    println(whoAmI(3.14))
    println(whoAmI(true))
}
