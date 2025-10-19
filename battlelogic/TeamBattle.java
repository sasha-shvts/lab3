package battlelogic;

import droids.Droid;
import team.Team;
import java.util.Random;

/**
 * Клас для симуляції командного бою між двома командами дроїдів.
 * Логує перебіг бою і дозволяє вибір спеціальних здібностей для кожного дроїда.
 */
public class TeamBattle {
    /** StringBuilder для зберігання логу командного бою */
    private static StringBuilder teamBattleLog = new StringBuilder();

    /**
     * Повертає поточний лог командного бою у вигляді рядка.
     * @return лог бою
     */
    public static String getTeamBattleLog() {
        return teamBattleLog.toString();
    }

    /**
     * Запитує, чи бажає гравець використати спеціальну здібність для дроїда у команді.
     * Для MedicDroid дозволяє вибирати союзника для лікування.
     *
     * @param current Дроїд, який здійснює хід
     * @param team Команда, в якій знаходиться цей дроїд
     */
    private static void askAndUseAbilityForTeam(Droid current, java.util.List<Droid> team) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println(current.getName() + " атакує. Використати спеціальну здібність? (1 — так, 0 — ні):");
        int use = sc.nextInt();

        if (use == 1) {
            if (current instanceof droids.MedicDroid) {
                System.out.println("Оберіть союзника для лікування:");
                for (int i = 0; i < team.size(); i++) {
                    Droid ally = team.get(i);
                    if (ally.isAlive())
                        System.out.println((i + 1) + ": " + ally.getName() + " (Здоров’я: " + ally.getHealth() + ")");
                }
                int idx = sc.nextInt() - 1;
                if (idx >= 0 && idx < team.size() && team.get(idx).isAlive()) {
                    current.specialAction(team.get(idx));
                    teamBattleLog.append(current.getName())
                            .append(" лікує ")
                            .append(team.get(idx).getName())
                            .append(".\n");
                }
            } else {
                current.specialAction(current);
                teamBattleLog.append(current.getName())
                        .append(" використав спеціальну здібність!\n");
            }
        }
    }

    /**
     * Запускає бій між двома командами дроїдів до визначення переможної команди.
     * У кожного дроїда є можливість використати спеціальну здібність перед атакою.
     *
     * @param t1 Перша команда
     * @param t2 Друга команда
     */
    public static void teamVsTeam(Team t1, Team t2) {
        teamBattleLog.setLength(0);

        teamBattleLog.append("Команда \"").append(t1.getName()).append("\" VS Команда \"").append(t2.getName()).append("\"\n");

        Random rand = new Random();
        while (
                t1.getDroids().stream().anyMatch(Droid::isAlive) &&
                        t2.getDroids().stream().anyMatch(Droid::isAlive)
        ) {
            Droid d1 = getRandomAlive(t1.getDroids(), rand);
            Droid d2 = getRandomAlive(t2.getDroids(), rand);

            if (d1 != null && d2 != null) {
                askAndUseAbilityForTeam(d1, t1.getDroids());
                attackWithLog(d1, d2);
                if (d2.isAlive()) {
                    askAndUseAbilityForTeam(d2, t2.getDroids());
                    attackWithLog(d2, d1);
                }
            }
        }

        boolean team1Alive = t1.getDroids().stream().anyMatch(Droid::isAlive);
        boolean team2Alive = t2.getDroids().stream().anyMatch(Droid::isAlive);

        String winner;
        if (team1Alive && !team2Alive) {
            winner = t1.getName();
        } else if (!team1Alive && team2Alive) {
            winner = t2.getName();
        } else if (!team1Alive && !team2Alive) {
            winner = "Нічия";
        } else {
            winner = "Невідомо";
        }

        teamBattleLog.append("Перемогла команда: ").append(winner).append("\n");
        System.out.println("[DEBUG] Бій завершено, переможець : " + winner);
    }


    /**
     * Допоміжний метод: отримує випадкового живого дроїда з команди.
     *
     * @param droids Список дроїдів
     * @param rand Об'єкт Random для генерації випадкового числа
     * @return Випадковий живий дроїд або null
     */
    private static Droid getRandomAlive(java.util.List<Droid> droids, Random rand) {
        java.util.List<Droid> alive = droids.stream().filter(Droid::isAlive).toList();
        if (alive.isEmpty()) return null;
        return alive.get(rand.nextInt(alive.size()));
    }

    /**
     * Атакує droid defender дроїдом attacker та додає відповідний текст у лог.
     *
     * @param attacker Той, хто атакує
     * @param defender Той, кого атакують
     */
    private static void attackWithLog(Droid attacker, Droid defender) {
        Random rand = new Random();
        if (rand.nextDouble() <= attacker.getAccuracy()) {
            defender.takeDamage(attacker.getDamage());
            teamBattleLog.append(attacker.getName()).append(" влучив у ").append(defender.getName())
                    .append(" і наніс ").append(attacker.getDamage()).append(" шкоди.\n");
        } else {
            teamBattleLog.append(attacker.getName()).append(" промахнувся!\n");
        }
    }
}
