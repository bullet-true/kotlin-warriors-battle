package weapons
import isCritical

enum class Ammo(
    private val damage: Int,
    private val criticalChance: Int,
    private val criticalDamage: Int
) {
    LIGHT(40, 30, 2),
    MEDIUM(60, 10, 3),
    HARD(100, 5, 4);

    fun getCurrentDamage(ammo: Ammo): Int {
        return if (ammo.criticalChance.isCritical()) damage * criticalDamage else damage
    }
}