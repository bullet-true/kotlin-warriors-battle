package warriors
import weapons.Weapons

class Colonel : AbstractWarrior(
    maxHealth = 1000,
    dodgeChance = 30,
    accuracy = 80,
    weapon = Weapons.createM16()
) {
    override val name = "Colonel"
}