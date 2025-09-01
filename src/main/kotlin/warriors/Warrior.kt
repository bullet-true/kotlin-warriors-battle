package warriors

interface Warrior {
    val isKilled: Boolean
    val dodgeChance: Int
    val name: String // чтобы видеть в логах имена противников

    fun attack(enemy: Warrior)
    fun takeDamage(damage: Int)
}