package battlelogic;

import droids.Droid;
import java.util.Random;

/**
 * Клас відповідає за логіку бою 1 на 1 між двома дроїдами.
 * У процесі бою дроїди по черзі атакують один одного, доки один не загине.
 * Усі дії записуються в текстовий лог, який можна зберегти у файл.
 */
public class Battle {

    /** Рядковий буфер для збереження текстового логу бою */
    private static StringBuilder battleLog = new StringBuilder();

    /**
     * Повертає повний лог останнього бою.
     *
     * @return лог бою у вигляді тексту
     */
    public static String getBattleLog() {
        return battleLog.toString();
    }

    /**
     * Запускає симуляцію бою між двома дроїдами (1 на 1).
     * Визначає переможця та записує перебіг бою у лог.
     *
     * @param d1 перший дроїд
     * @param d2 другий дроїд
     */
    public static void oneVsOne(Droid d1, Droid d2) {
        battleLog.setLength(0); // очищення попереднього логу
        battleLog.append("Початок бою: ").append(d1.getName()).append(" проти ").append(d2.getName()).append("\n");

        // Основний цикл бою
        while (d1.isAlive() && d2.isAlive()) {
            if (attackWithLog(d1, d2)) break;
            if (attackWithLog(d2, d1)) break;
        }

        // Визначення переможця
        String winner = d1.isAlive() ? d1.getName() : d2.getName();
        battleLog.append(winner).append(" виграв бій!\n");

        // Виведення логу бою
        System.out.print(battleLog.toString());
    }

    /**
     * Виконує одну атаку з логуванням результату.
     * Імовірність влучання визначається випадково.
     *
     * @param attacker дроїд, який атакує
     * @param defender дроїд, що захищається
     * @return true — якщо захисник загинув після атаки, інакше false
     */
    private static boolean attackWithLog(Droid attacker, Droid defender) {
        Random rand = new Random();
        // 80% шанс на влучання
        if (rand.nextDouble() <= 0.8) {
            defender.takeDamage(attacker.getDamage());
            battleLog.append(attacker.getName()).append(" влучив у ").append(defender.getName())
                    .append(" і наніс ").append(attacker.getDamage()).append(" шкоди.\n");
        } else {
            battleLog.append(attacker.getName()).append(" промахнувся!\n");
        }

        return !defender.isAlive();
    }
}

