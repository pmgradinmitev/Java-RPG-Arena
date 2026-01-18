package bg.java.rpg.systems;

import java.lang.reflect.Field;

/**
 * Демонстрира Рефлексия (Reflection).
 */
public class DiscoverySystem {
    /**
     * Използва рефлексия, за да анализира обекти по време на изпълнение.
     */
    public static void inspectHero(Object obj) {
        System.out.println("--- АНАЛИЗ НА ГЕРОЙ (РЕФЛЕКСИЯ) ---");
        Class<?> clazz = obj.getClass();
        System.out.println("Клас: " + clazz.getSimpleName());

        Field[] fields = clazz.getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true);
            try {
                System.out.println("Атрибут: " + field.getName() + " = " + field.get(obj));
            } catch (IllegalAccessException e) {
                System.out.println("Не мога да достъпя " + field.getName());
            }
        }
        System.out.println("-----------------------------------");
    }
}
