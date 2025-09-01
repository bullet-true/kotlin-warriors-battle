package warriors

import weapons.AbstractWeapon
import kotlin.random.Random

abstract class AbstractWarrior(
    private val maxHealth: Int,
    override val dodgeChance: Int,
    private val accuracy: Int,
    val weapon: AbstractWeapon
) : Warrior {
    var currentHealth: Int = maxHealth
    override val isKilled: Boolean
        get() = currentHealth <= 0

    override fun attack(enemy: Warrior) {
        var damage = 0

        if (weapon.isAmmoMagazineEmpty) { // если магазин пуст - то перезарядка и пропуск хода
            weapon.reload()
            println("There is no ammo. Reload and skip the attack \uD83D\uDCCC.")
        } else if (!weapon.isAmmoMagazineEmpty) { // иначе атака противника
            val shotList = weapon.getAmmoForShot()
            shotList.forEachIndexed { num, ammo ->
                if (Random.nextInt(accuracy) > Random.nextInt(enemy.dodgeChance)) {
                    damage += ammo.getCurrentDamage(weapon.ammo)
                    println("⚔ ${num + 1}-shot hits the enemy ⚔")
                } else {
                    println("⛨ The enemy dodged ${num + 1}-shot ⛨")
                }
            }
            enemy.takeDamage(damage)
            println("$name deals $damage damage to the enemy ${enemy.name}")
            println(if (enemy.isKilled) "\uD83D\uDC80 The enemy ${enemy.name} is dead \uD83D\uDC80." else "The enemy ${enemy.name} is alive.")
        }
    }

    override fun takeDamage(damage: Int) {
        currentHealth -= damage
        if (isKilled) currentHealth = 0
    }
}