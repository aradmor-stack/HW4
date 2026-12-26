package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/*
 * A stealth cruiser: a fighter that also has a cloaking device.
 */
public class StealthCruiser extends Fighter {
	private static final int CLOAKING_DEVICE_COST_PER_SHIP = 50;
	private static final String DEFAULT_WEAPON_NAME = "Laser Cannons";
	private static final int DEFAULT_WEAPON_FIRE_POWER = 10;
	private static final int DEFAULT_WEAPON_COST = 100;

	private static int numberOfStealthCruisers = 0;

	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		numberOfStealthCruisers++;
	}

	// Creates a stealth cruiser with the standard weapons (see the assignment document)
	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers) {
		this(name, commissionYear, maximalSpeed, crewMembers, defaultWeapons());
	}

	private static List<Weapon> defaultWeapons() {
		List<Weapon> weapons = new ArrayList<>();
		weapons.add(new Weapon(DEFAULT_WEAPON_NAME, DEFAULT_WEAPON_FIRE_POWER, DEFAULT_WEAPON_COST));
		return weapons;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return super.getAnnualMaintenanceCost() + CLOAKING_DEVICE_COST_PER_SHIP * numberOfStealthCruisers;
	}
}
