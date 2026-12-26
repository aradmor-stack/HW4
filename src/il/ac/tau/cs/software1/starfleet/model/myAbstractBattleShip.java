package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;
import java.util.List;

public abstract class myAbstractBattleShip extends myAbstractSpaceShip {

    private List<Weapon> weapons;

    protected myAbstractBattleShip(String name, int commissionYear, float maximalSpeed,
            Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    public List<Weapon> getWeapon() {
        return this.weapons;
    }

    @Override
    public int getFirePower() {
        int weaponsFirePower = 0;
        for (Weapon weapon : this.weapons) {
            weaponsFirePower += weapon.getFirePower();
        }
        return super.getFirePower() + weaponsFirePower;
    }

    protected int getWeaponsMaintenanceCost() {
        int totalCost = 0;
        for (Weapon weapon : this.weapons) {
            totalCost += weapon.getAnnualMaintenanceCost();
        }
        return totalCost;
    }

    @Override
    public String toString() {
        return super.toString() + "\n\tWeaponArray=" + this.weapons;
    }

}
