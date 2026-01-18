import bg.java.rpg.entities.Mage;
import bg.java.rpg.entities.Warrior;
import bg.java.rpg.logic.BattleArena;
import bg.java.rpg.systems.DiscoverySystem;
import bg.java.rpg.systems.SaveSystem;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== ДОБРЕ ДОШЛИ В RPG АРЕНАТА ===");

        // 1. Създаване на герои (OOP, Inheritance)
        Warrior conan = new Warrior("Konan Barbarian", 20, 15);
        Mage gandalf = new Mage("Gandalf the Grey", 15, 50);

        // 2. Рефлексия (Reflection) - "Магическо" сканиране на героите
        DiscoverySystem.inspectHero(conan);
        DiscoverySystem.inspectHero(gandalf);

        // 3. Арена (Logic, Comparators, Polymorphism)
        BattleArena arena = new BattleArena();
        arena.addFighter(conan);
        arena.addFighter(gandalf);

        arena.sortFightersByStrength();
        arena.startTournament();

        // 4. Записване на резултата (File I/O)
        String battleResult = String.format("Битка между %s и %s", conan.getName(), gandalf.getName());
        SaveSystem.saveResult(battleResult);

        // Показване на историята
        System.out.println("\nПредишни битки:");
        List<String> history = SaveSystem.loadHistory();
        history.forEach(System.out::println);
    }
}
