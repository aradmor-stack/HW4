package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;
import java.util.Set;

public abstract class myAbstractSpaceShip implements Spaceship {
    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private static final int BASE_FIRE_POWER = 10;
    private Set<? extends CrewMember> crewMembers;

    protected myAbstractSpaceShip(String name, int commissionYear, float maximalSpeed,
            Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

    public String getName() {
        return this.name;
    }

    // The year in which the ship was commissioned, in Earth years (for example,
    // 2371)
    public int getCommissionYear() {
        return this.commissionYear;
    }

    // The maximal speed of the ship, between 0 and 10
    public float getMaximalSpeed() {
        return this.maximalSpeed;
    }

    // The crew members of the ship
    public Set<? extends CrewMember> getCrewMembers() {
        return this.crewMembers;
    }

    public int getFirePower() {
        return BASE_FIRE_POWER;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof Spaceship))
            return false;
        Spaceship other = (Spaceship) obj;
        return Objects.equals(this.name, other.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.getClass().getSimpleName())
                .append("\n\tName=").append(getName())
                .append("\n\tCommissionYear=").append(getCommissionYear())
                .append("\n\tMaximalSpeed=").append(getMaximalSpeed())
                .append("\n\tFirePower=").append(getFirePower())
                .append("\n\tCrewMembers=").append(getCrewMembers().size())
                .append("\n\tAnnualMaintenanceCost=").append(getAnnualMaintenanceCost());
        return sb.toString();
    }
}