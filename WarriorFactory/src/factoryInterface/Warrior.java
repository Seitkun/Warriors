package factoryInterface;

import WarriorInterface.Melee;
import WarriorInterface.Ranged;

public interface Warrior {

    Ranged createRanged();
    Melee createMelee();
}
