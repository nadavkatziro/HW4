package il.ac.tau.cs.software1.starfleet.model;


import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {
		
		List<Spaceship> lst = new ArrayList<>(fleet);
		
		Collections.sort(lst, (s1, s2) -> {
		if(s1.getFirePower() != s2.getFirePower()) {
			return Integer.compare(s2.getFirePower(), s1.getFirePower());
		}
		
		else if (s1.getCommissionYear() != s2.getCommissionYear()) {
        return Integer.compare(s2.getCommissionYear(), s1.getCommissionYear());
    	}

		return s1.getName().compareTo(s2.getName());
		});

		List<String> res = new ArrayList<>();
		for (Spaceship s : lst) {
    	res.add(s.toString());
		}
		return res;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> res = new HashMap<>();
		for(Spaceship s:fleet) {
			String className = s.getClass().getSimpleName();
			res.put(className, res.getOrDefault(className, 0) + 1);
		}
		return res;
	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int total = 0;
		for(Spaceship s : fleet) {
			total += s.getAnnualMaintenanceCost();
		}
		return total;
	}


	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> res = new HashSet<>();

		for(Spaceship s : fleet) {
			if(s instanceof myAbstractBattleship b) {
				for(Weapon w : b.getWeapon()) {
					res.add(w.getName());
				}
			}
		}
		return res;
	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return (float) sumOfAges / numberOfOfficers;
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer, Spaceship> res = new HashMap<>();
		for(Spaceship s : fleet) {
			Set<? extends CrewMember> crew = s.getCrewMembers();
			Officer highrank = null;
			for(CrewMember c : crew) {
				if( c instanceof Officer o) {
					if(highrank == null || o.getRank().compareTo(highrank.getRank()) > 0) {
						highrank = o;
					}
				}
			}
		if(highrank != null) {
			res.put(highrank, s);
		} }
		return res;
	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {
		Map<OfficerRank, Integer> res = new HashMap<>();
		for(Spaceship s : fleet) {
			Set<? extends CrewMember> crew = s.getCrewMembers();
			for(CrewMember c : crew) {
				if(c instanceof Officer o) {
					if(!(res.containsKey(o.getRank()))) {
						res.put(o.getRank(), 1);
					}
					else {
						res.put(o.getRank(), res.get(o.getRank()) + 1);
					}}}}

				List<Map.Entry<OfficerRank, Integer>> sorted = new ArrayList<>(res.entrySet());
				Collections.sort(sorted, new Comparator<Map.Entry<OfficerRank, Integer>>() {
   					@Override
					public int compare(Map.Entry<OfficerRank, Integer> e1, Map.Entry<OfficerRank, Integer> e2) {
						int cmp = e1.getValue().compareTo(e2.getValue());
						if (cmp != 0) {
							return cmp;
						}
						return e1.getKey().compareTo(e2.getKey());
					}
				});
				return sorted;
				}
			}
		