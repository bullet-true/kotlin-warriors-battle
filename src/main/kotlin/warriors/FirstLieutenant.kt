package warriors
import weapons.Weapons

class FirstLieutenant : AbstractWarrior(
    maxHealth = 600,
    dodgeChance = 40,
    accuracy = 75,
    weapon = Weapons.createMp5()
) {
    override val name = "FirstLieutenant"
}