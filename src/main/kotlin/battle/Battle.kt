package battle

class Battle(private val firstTeam: Team, private val secondTeam: Team) {

    private val isBattleOver: Boolean
        get() = firstTeam.warriorsList.all { it.isKilled } || secondTeam.warriorsList.all { it.isKilled }

    private fun getBattleState(): BattleState {
        val firstTeamHP = firstTeam.warriorsList.sumOf { it.currentHealth }
        val secondTeamHP = secondTeam.warriorsList.sumOf { it.currentHealth }
        val firstTeamCount = firstTeam.warriorsList.count { !it.isKilled }
        val secondTeamCount = secondTeam.warriorsList.count { !it.isKilled }
        val firstTeamInfo: String =
            firstTeam.warriorsList.joinToString(" ") { if (it.isKilled) "\uD83D\uDC80" else "\uD83D\uDE20" }
        val secondTeamInfo: String =
            secondTeam.warriorsList.joinToString(" ") { if (it.isKilled) "\uD83D\uDC80" else "\uD83D\uDE20" }

        return when {
            firstTeamHP > 0 && secondTeamHP > 0 -> BattleState.Progress(
                firstTeamHP,
                secondTeamHP,
                firstTeamCount,
                secondTeamCount,
                firstTeamInfo,
                secondTeamInfo
            )

            firstTeamHP > 0 -> BattleState.FirstTeamWin
            secondTeamHP > 0 -> BattleState.SecondTeamWin
            else -> BattleState.Draw
        }
    }

    fun battle() {
        // перед началом воины двух команд перемешиваются
        firstTeam.warriorsList.shuffle()
        secondTeam.warriorsList.shuffle()
        // перед началом перезарядка оружия у всех воинов
        firstTeam.warriorsList.forEach {
            it.weapon.reload()
        }
        secondTeam.warriorsList.forEach {
            it.weapon.reload()
        }

        while (!isBattleOver) {
            println(getBattleState().message)
            for (i in 0 until firstTeam.warriorsList.size) { // воины каждой команды по очереди атакуют
                // первая команда атакует
                if (!firstTeam.warriorsList[i].isKilled && !isBattleOver) { // если воин не мертв и битва не закончена
                    println("******************** ${firstTeam.name} team attack! ********************")
                    println("Number [${i + 1}] warrior attacks random enemy.")
                    firstTeam.warriorsList[i].attack(secondTeam.warriorsList.filter { !it.isKilled }.random())
                    println(getBattleState().message)
                } else if (!isBattleOver) { // если пришла очередь атаки воина, который мертв, то атакует рандомный живой воин
                    println("******************** ${firstTeam.name} team attack! ********************")
                    println("Number [${i + 1}] warrior is killed. Random warrior attacks!")
                    firstTeam.warriorsList.filter { !it.isKilled }.random()
                        .attack(secondTeam.warriorsList.filter { !it.isKilled }.random())
                    println(getBattleState().message)
                }
                Thread.sleep(200)

                // то же самое для второй команды
                if (!secondTeam.warriorsList[i].isKilled && !isBattleOver) {
                    println("******************** ${secondTeam.name} team attack! ********************")
                    println("Number [${i + 1}] warrior attacks random enemy.")
                    secondTeam.warriorsList[i].attack(firstTeam.warriorsList.filter { !it.isKilled }.random())
                    println(getBattleState().message)
                } else if (!isBattleOver) {
                    println("******************** ${secondTeam.name} team attack! ********************")
                    println("Number [${i + 1}] warrior is killed. Random warrior attacks!")
                    secondTeam.warriorsList.filter { !it.isKilled }.random()
                        .attack(firstTeam.warriorsList.filter { !it.isKilled }.random())
                    println(getBattleState().message)
                }
                Thread.sleep(200)
            }
            println("First team  " + firstTeam.warriorsList.joinToString(" ") { if (it.isKilled) "\uD83D\uDC80" else "\uD83D\uDE20" })
            println("Second team " +secondTeam.warriorsList.joinToString(" ") { if (it.isKilled) "\uD83D\uDC80" else "\uD83D\uDE20" })
        }
    }
}