package weapons
import Stack

abstract class AbstractWeapon {
    abstract val maxCapacity: Int
    abstract val fireType: FireType
    abstract val ammo: Ammo
    private val ammoMagazine: Stack<Ammo> = Stack()
    val isAmmoMagazineEmpty: Boolean
        get() = ammoMagazine.isEmpty()

    private fun createAmmo(): Ammo = ammo

    fun reload() {
        repeat(maxCapacity) {
            ammoMagazine.push(createAmmo())
        }
    }

    fun getAmmoForShot(): List<Ammo> {
        val shotList = mutableListOf<Ammo>()
        repeat(fireType.numberOfShots) {
            val ammo: Ammo? = ammoMagazine.pop()
            if (ammo != null) shotList.add(ammo)
        }
        return shotList
    }
}