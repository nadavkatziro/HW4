package il.ac.tau.cs.software1.starfleet.model;

public abstract class myAbstractCrewMember implements CrewMember {
    final int age;
	final int yearsInService;
	final String name;

    public myAbstractCrewMember(int age, int yearsInService, String name){
		this.age = age;
		this.yearsInService = yearsInService;
		this.name = name;
    }

    @Override
    public String getName() {
		return this.name;
	}

    @Override
	public int getAge() {
		return this.age;
	}

    @Override
	public int getYearsInService() {
		return this.yearsInService;
	}

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof myAbstractCrewMember)) {
            return false;
        }
        myAbstractCrewMember other = (myAbstractCrewMember) obj;
        return java.util.Objects.equals(this.name, other.name);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(this.name);
    }
}
