package bg.java.rpg.entities;

import bg.java.rpg.core.Hero;
import java.util.Random;

/**
 * Warrior - подклас на Hero.
 * Демонстрира Наследяване и пренаписване на методи (Override).
 */
public class Warrior extends Hero {
    private int armor;
    private Random random = new Random();

    public Warrior(String name, int strength, int armor) {
        super(name, strength);
        this.armor = Math.max(0, armor);
    }

    @Override
    public int attack() {
        int baseDamage = getStrength();
        if (random.nextBoolean()) {
            System.out.println(getName() + " прави размазващ удар!");
            return baseDamage * 2;
        }
        return baseDamage;
    }

    @Override
    public void takeDamage(int damage) {
        int reducedDamage = Math.max(0, damage - (armor / 2));
        super.takeDamage(reducedDamage);
    }
}
