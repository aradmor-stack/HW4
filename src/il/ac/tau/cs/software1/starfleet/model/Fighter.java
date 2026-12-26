package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A fighter: a small and fast battleship.
 */
public class Fighter extends myAbstractBattleShip {
	private static final int BASE_MAINTENANCE_COST = 2500;
	private static final int ENGINE_COST_FACTOR = 1000;

	public Fighter(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return BASE_MAINTENANCE_COST + getWeaponsMaintenanceCost()
				+ (int) (ENGINE_COST_FACTOR * getMaximalSpeed());
	}
}
