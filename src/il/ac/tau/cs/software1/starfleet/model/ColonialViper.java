package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;


public class ColonialViper extends myAbstractBattleship {

	public ColonialViper(String name, int commissionYear, float maximalSpeed, Set<CrewWoman> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		}
		

	@Override
	public int getAnnualMaintenanceCost() {
		return 4000 + getWeaponsCost() + 500 * crew.size() + (int) (500 * Max_V);
	}

}
