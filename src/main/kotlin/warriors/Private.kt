package warriors
import weapons.Weapons

class Private : AbstractWarrior(
    maxHealth = 300,
    dodgeChance = 70,
    accuracy = 70,
    weapon = Weapons.createBeretta92()
) {
    override val name = "Private"
}