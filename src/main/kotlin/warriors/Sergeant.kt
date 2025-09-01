package warriors
import weapons.Weapons

class Sergeant : AbstractWarrior(
    maxHealth = 400,
    dodgeChance = 60,
    accuracy = 70,
    weapon = Weapons.createBeretta92()
) {
    override val name = "Sergeant"
}