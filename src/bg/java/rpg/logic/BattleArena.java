package bg.java.rpg.logic;

import bg.java.rpg.core.Hero;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Управлява битките в арената.
 * Демонстрира Компаратори и Вътрешни класове.
 */
public class BattleArena {
    private List<Hero> fighters = new ArrayList<>();

    /**
     * Статичен вътрешен клас за статус на битката.
     * Демонстрира "Вътрешни класове".
     */
    public static class BattleReport {
        private String winnerName;
        private int rounds;

        public BattleReport(String winnerName, int rounds) {
            this.winnerName = winnerName;
            this.rounds = rounds;
        }

        public void print() {
            System.out.println("--- ОТЧЕТ ОТ БИТКАТА ---");
            System.out.println("Победител: " + winnerName);
            System.out.println("Продължителност: " + rounds + " рунда.");
            System.out.println("------------------------");
        }
    }

    public void addFighter(Hero hero) {
        fighters.add(hero);
    }

    /**
     * Сортира бойците по сила.
     * Демонстрира "Компаратори".
     */
    public void sortFightersByStrength() {
        fighters.sort(new Comparator<Hero>() {
            @Override
            public int compare(Hero h1, Hero h2) {
                return Integer.compare(h2.getStrength(), h1.getStrength());
            }
        });
        System.out.println("Бойците са сортирани по сила.");
    }

    public void startTournament() {
        if (fighters.size() < 2) {
            System.out.println("Няма достатъчно бойци за турнир!");
            return;
        }

        System.out.println("Турнирът започва!");
        fighters.forEach(System.out::println);
        
        // Опростена логика за елиминации (първия срещу втория)
        Hero h1 = fighters.get(0);
        Hero h2 = fighters.get(1);
        
        int rounds = 0;
        while (h1.isAlive() && h2.isAlive()) {
            rounds++;
            h2.takeDamage(h1.attack());
            if (h2.isAlive()) {
                h1.takeDamage(h2.attack());
            }
        }

        Hero winner = h1.isAlive() ? h1 : h2;
        new BattleStatus(winner.getName(), rounds).print();
    }

    /**
     * Не-статичен вътрешен клас (Inner Class).
     */
    private class BattleStatus extends BattleReport {
        public BattleStatus(String winnerName, int rounds) {
            super(winnerName, rounds);
        }
    }
}
