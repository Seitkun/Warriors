
package WarriorType;

import MeleeWarrior.DeathKnight;
import RangeWarrior.Heretic;
import WarriorInterface.Melee;
import WarriorInterface.Ranged;
import factoryInterface.Warrior;

public class DarkWarriors implements Warrior {

    @Override
    public Melee createMelee() {
        return new DeathKnight();
    }

    @Override
    public Ranged createRanged() {
        return new Heretic();
    }
}
