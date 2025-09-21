
package WarriorType;

import MeleeWarrior.Paladdin;
import RangeWarrior.Priest;
import WarriorInterface.Melee;
import WarriorInterface.Ranged;
import factoryInterface.Warrior;

public class LightWarriors implements Warrior {

    @Override
    public Melee createMelee() {
        return new Paladdin();
    }

    @Override
    public Ranged createRanged() {
        return new Priest();
    }
}
