package battle
import warriors.AbstractWarrior
import warriors.*
import kotlin.random.Random

class Team (val name: String, numberOfWarriors: Int){  // на входе количество воинов, введенных пользователем
    val warriorsList = createTeam(numberOfWarriors)

    private fun createTeam (number: Int) : MutableList<AbstractWarrior> {
        val teamList = mutableListOf<AbstractWarrior>()
        repeat(number) {
            when (Random.nextInt(100)) {
                in 0..2 -> teamList.add(LieutenantGeneral())
                in 0..7 -> teamList.add(Colonel())
                in 0..15 -> teamList.add(Major())
                in 0..25 -> teamList.add(FirstLieutenant())
                in 0..40 -> teamList.add(Sergeant())
                else -> teamList.add(Private())
            }
        }
        return teamList
    }
}