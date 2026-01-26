package bg.java.rpg.entities;

import bg.java.rpg.core.Hero;

/**
 * Mage - подклас на Hero.
 * Използва магическа енергия за атака.
 */
public class Mage extends Hero {
    private int mana;

    public Mage(String name, int strength, int mana) {
        super(name, strength);
        this.mana = Math.max(0, mana);
    }

    @Override
    public int attack() {
        if (mana >= 10) {
            mana -= 10;
            System.out.println(getName() + " изстрелва Огнена топка! (Мана: " + mana + ")");
            return getStrength() * 3;
        } else {
            System.out.println(getName() + " е изтощен и атакува слабо с бастуна си.");
            return getStrength() / 2;
        }
    }
}
