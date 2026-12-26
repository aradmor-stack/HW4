package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A Cylon raider: a fast battleship whose crew members are all Cylons.
 */
public class CylonRaider extends myAbstractBattleShip {
	private static final int BASE_MAINTENANCE_COST = 3500;
	private static final int COST_PER_CREW_MEMBER = 500;
	private static final int ENGINE_COST_FACTOR = 1200;

	public CylonRaider(String name, int commissionYear, float maximalSpeed, Set<Cylon> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return BASE_MAINTENANCE_COST + getWeaponsMaintenanceCost()
				+ COST_PER_CREW_MEMBER * getCrewMembers().size()
				+ (int) (ENGINE_COST_FACTOR * getMaximalSpeed());
	}
}
