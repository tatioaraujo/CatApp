fun main() {
    val flathead = Cat("Flathead", 7, 10)
    val cupra = Cat("Cupra", 2, 7)
    flathead.eat()
    flathead.eat()

    println(flathead)

    repeat (4) {cupra.walk() }

    println(cupra)
}
