package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

public abstract class myAbstractSpaceShip implements Spaceship{
    final String name;
    final int commissionYear;
	final float Max_V;
	final Set<? extends CrewMember> crew;
    final int firePower = 10;

    public myAbstractSpaceShip(String name, int commissionYear, float Max_V, Set<? extends CrewMember> crew){
		this.name = name;
        this.commissionYear = commissionYear;
		this.Max_V = Max_V;
        this.crew = crew;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
	public int getCommissionYear() {
        return this.commissionYear;
    }

    @Override
    public float getMaximalSpeed() {
        return this.Max_V;
    }

	@Override
	public int getFirePower() {
        return this.firePower;
    }

    @Override
	public Set<? extends CrewMember> getCrewMembers() {
        return this.crew;
    }

}
