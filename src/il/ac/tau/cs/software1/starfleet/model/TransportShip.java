package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

/*
 * A transport ship: carries cargo and passengers between space stations.
 */
public class TransportShip extends myAbstractSpaceShip {
	private static final int BASE_MAINTENANCE_COST = 3000;
	private static final int COST_PER_MEGATON = 5;
	private static final int COST_PER_PASSENGER = 3;

	private int cargoCapacity;
	private int passengerCapacity;

	public TransportShip(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers,
			int cargoCapacity, int passengerCapacity) {
		super(name, commissionYear, maximalSpeed, crewMembers);
		this.cargoCapacity = cargoCapacity;
		this.passengerCapacity = passengerCapacity;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return BASE_MAINTENANCE_COST + COST_PER_MEGATON * this.cargoCapacity
				+ COST_PER_PASSENGER * this.passengerCapacity;
	}

	// How much cargo the ship can carry, in megatons
	public int getCargoCapacity() {
		return this.cargoCapacity;
	}

	// How many passengers the ship can carry
	public int getPassengerCapacity() {
		return this.passengerCapacity;
	}

	@Override
	public String toString() {
		return super.toString()
				+ "\n\tCargoCapacity=" + this.cargoCapacity
				+ "\n\tPassengerCapacity=" + this.passengerCapacity;
	}
}
