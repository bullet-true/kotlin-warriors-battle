package battle

sealed class BattleState(val message: String) {
    data class Progress(
        val firstTeamHP: Int,
        val secondTeamHP: Int,
        val firstTeamCount: Int,
        val secondTeamCount: Int,
        val firstTeamInfo: String,
        val secondTeamInfo: String
    ) : BattleState(
        "---------------------------------------------------------------------------\n" +
                "PROGRESS: First team total HP is $firstTeamHP, Second team total HP is $secondTeamHP.\n" +
                "The number of surviving warriors: First team - $firstTeamCount, Second team - $secondTeamCount.\n" +
                "First team  $firstTeamInfo \n" +
                "Second team $secondTeamInfo \n" +
                "---------------------------------------------------------------------------"
    )

    object FirstTeamWin : BattleState("\uD83D\uDD25First team won!\uD83D\uDD25")
    object SecondTeamWin : BattleState("\uD83D\uDD25Second team won!\uD83D\uDD25")
    object Draw : BattleState("Draw")
}