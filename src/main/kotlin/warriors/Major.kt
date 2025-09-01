package warriors
import weapons.Weapons

class Major : AbstractWarrior(
    maxHealth = 800,
    dodgeChance = 35,
    accuracy = 75,
    weapon = Weapons.createM16()
) {
    override val name = "Major"
}