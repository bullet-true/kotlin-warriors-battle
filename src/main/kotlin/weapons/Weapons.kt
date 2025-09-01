package weapons

object Weapons {
    fun createBeretta92(): AbstractWeapon {
        return object : AbstractWeapon() {
            override val maxCapacity = 15
            override val fireType = FireType.SingleShot
            override val ammo = Ammo.LIGHT
        }
    }

    fun createMp5(): AbstractWeapon {
        return object : AbstractWeapon() {
            override val maxCapacity = 30
            override val fireType = FireType.Bursts(3)
            override val ammo = Ammo.LIGHT
        }
    }

    fun createM16(): AbstractWeapon {
        return object : AbstractWeapon() {
            override val maxCapacity = 30
            override val fireType = FireType.Bursts(3)
            override val ammo = Ammo.MEDIUM
        }
    }

    fun createM110(): AbstractWeapon {
        return object : AbstractWeapon() {
            override val maxCapacity = 10
            override val fireType = FireType.SingleShot
            override val ammo = Ammo.HARD
        }
    }
}