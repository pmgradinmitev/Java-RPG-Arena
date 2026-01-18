package bg.java.rpg.core;

/**
 * Основен клас за всички герои в играта. 
 * Демонстрира Атрибути, Методи и Капсулация.
 */
public abstract class Hero {
    private String name;
    private int health;
    private int strength;
    private int level;

    public Hero(String name, int strength) {
        this.name = name;
        this.strength = strength;
        this.health = 100; // Базово здраве
        this.level = 1;
    }

    // Капсулация: Getters и Setters
    public String getName() { return name; }
    
    public int getHealth() { return health; }
    
    // Метод с логика за сигурност (не може да е под 0)
    protected void setHealth(int health) {
        this.health = Math.max(0, health);
    }

    public int getStrength() { return strength; }
    public int getLevel() { return level; }

    /**
     * Всеки герой има различен начин на атака.
     * Демонстрира Полиморфизъм.
     */
    public abstract int attack();

    public void takeDamage(int damage) {
        setHealth(this.health - damage);
        System.out.println(name + " пое " + damage + " щети! Остават: " + health + " HP.");
    }

    public boolean isAlive() {
        return health > 0;
    }

    @Override
    public String toString() {
        return String.format("[%s] Level: %d, HP: %d, Str: %d", name, level, health, strength);
    }
}
