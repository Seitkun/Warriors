
package MeleeWarrior;

import WarriorInterface.Melee;

public class Paladdin implements Melee {

    @Override
    public void attack(){
        System.out.println("Lightforce Attack");
    }
}
