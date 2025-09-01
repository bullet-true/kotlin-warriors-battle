package weapons

sealed class FireType(val numberOfShots: Int) {
    object SingleShot : FireType(1)
    data class Bursts(val number: Int) : FireType(number)
}