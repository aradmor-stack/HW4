package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A bomber: a large and heavy battleship, with technicians that maintain its weapons.
 */
public class Bomber extends myAbstractBattleShip {
	private static final int BASE_MAINTENANCE_COST = 5000;
	private static final int DISCOUNT_SCALE = 10;

	private int numberOfTechnicians;

	public Bomber(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers,
			List<Weapon> weapons, int numberOfTechnicians) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		this.numberOfTechnicians = numberOfTechnicians;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return BASE_MAINTENANCE_COST
				+ getWeaponsMaintenanceCost() * (DISCOUNT_SCALE - this.numberOfTechnicians) / DISCOUNT_SCALE;
	}

	// The number of technicians on the ship (between 0 and 5)
	public int getNumberOfTechnicians() {
		return this.numberOfTechnicians;
	}

	@Override
	public String toString() {
		return super.toString() + "\n\tNumberOfTechnicians=" + this.numberOfTechnicians;
	}
}
