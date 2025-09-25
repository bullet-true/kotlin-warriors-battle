import battle.Battle
import battle.Team
import kotlin.random.Random

fun main() {
    println("Введите количество воинов в каждой команде")
    var userInput: Int? = readln().toIntOrNull()
    while (userInput == null || userInput <= 0) {
        println("Введите натуральное число больше нуля!")
        userInput = readln().toIntOrNull()
    }

    Battle(Team("First", userInput), Team("Second", userInput)).battle()
}

fun Int.isCritical(): Boolean {
    return this < Random.nextInt(100)
}