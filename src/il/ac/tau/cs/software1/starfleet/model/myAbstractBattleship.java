package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceShip {
    final List<Weapon> Weapons;

    public myAbstractBattleship(String name, int commissionYear, float Max_V, Set<? extends CrewMember> crew, List<Weapon> Weapons){
        super(name, commissionYear, Max_V, crew);
        this.Weapons = Weapons;
    }


    public List<Weapon> getWeapon() {
        return this.Weapons;
    }

    @Override
    public int getFirePower() {
        int total = 10;
        for(Weapon w:Weapons) {
            total += w.getFirePower();
        }
        return total;
    }

    protected int getWeaponsCost() {
    int total = 0;
    for(Weapon w:Weapons) {
        total += w.getAnnualMaintenanceCost();
    }
    return total;
    }

    @Override
    public String toString() {
    return super.toString() + "\n" +
           "\tWeaponArray=" + this.Weapons;
}
    
}
