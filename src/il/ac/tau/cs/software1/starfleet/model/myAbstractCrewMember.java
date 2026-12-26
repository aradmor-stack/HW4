package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

public abstract class myAbstractCrewMember implements CrewMember {
    private int age;
    private int yearsInService;
    private String name;

    protected myAbstractCrewMember(int age, int yearsInService, String name) {
        this.age = age;
        this.yearsInService = yearsInService;
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    // The age of the crew member, in Earth years
    public int getAge() {
        return this.age;
    }

    // The number of years that the crew member has served in the fleet, in Earth
    // years
    public int getYearsInService() {
        return this.yearsInService;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof CrewMember))
            return false;
        CrewMember other = (CrewMember) obj;
       return Objects.equals(this.name, other.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.name);
    }
}