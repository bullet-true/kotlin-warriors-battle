package warriors
import weapons.Weapons

class LieutenantGeneral : AbstractWarrior(
    maxHealth = 1200,
    dodgeChance = 25,
    accuracy = 80,
    weapon = Weapons.createM110()
) {
    override val name = "LieutenantGeneral"
}