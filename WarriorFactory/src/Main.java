
import WarriorInterface.Ranged;
import WarriorType.LightWarriors;
import factoryInterface.Warrior;

import java.util.Scanner;

import static WarriorType.LightWarriors.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Warrior lightWarriors = new LightWarriors();
        Ranged ranged = lightWarriors.createRanged();
        ranged.shoot();
    }
}
