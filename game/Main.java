package game;

import battlelogic.Battle;
import battlelogic.TeamBattle;
import droids.*;
import utils.FileManager;
import java.util.*;

/**
 * Головний клас гри «Битва дроїдів».
 * <p>
 * Реалізує консольне меню для керування грою, що дозволяє створювати дроїдів,
 * проводити бої 1 на 1 та між командами, а також зберігати і відтворювати логи боїв.
 * </p>
 *
 * <p>Основні функції гри:</p>
 * <ul>
 *     <li>Створення різних типів дроїдів (Attack, Medic, Tank);</li>
 *     <li>Вивід списку створених дроїдів;</li>
 *     <li>Бій «1 на 1» між двома дроїдами;</li>
 *     <li>Командний бій між двома групами дроїдів;</li>
 *     <li>Запис результатів бою у файл;</li>
 *     <li>Відтворення збереженого бою з файлу.</li>
 * </ul>
 *
 * @author
 * @version 1.0
 */
public class Main {

    /** Сканер для введення даних користувачем */
    private static final Scanner sc = new Scanner(System.in);

    /** Список усіх створених дроїдів */
    private static final List<Droid> allDroids = new ArrayList<>();

    /**
     * Основний метод запуску гри. Виводить меню та обробляє вибір користувача.
     *
     * @param args стандартний масив аргументів командного рядка (не використовується)
     */
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== МЕНЮ ГРИ 'БИТВА ДРОЇДІВ' ===");
            System.out.println("1. Створити дроїда");
            System.out.println("2. Показати список дроїдів");
            System.out.println("3. Бій 1 на 1");
            System.out.println("4. Командний бій");
            System.out.println("5. Записати бій у файл");
            System.out.println("6. Відтворити бій");
            System.out.println("7. Вихід");
            System.out.print("Вибір: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> createDroid();
                case 2 -> showDroids();
                case 3 -> fightOneOnOne();
                case 4 -> fightTeams();
                case 5 -> {
                    String log = Battle.getBattleLog();
                    FileManager.saveBattle(log);
                }
                case 6 -> FileManager.loadBattle();
                case 7 -> System.exit(0);
                default -> System.out.println("Некоректний вибір! Спробуйте знову.");
            }
        }
    }

    /**
     * Створює нового дроїда заданого типу і додає його в глобальний список.
     * <p>
     * Тип дроїда вибирається користувачем: Attack, Medic або Tank.
     * Кожен тип має унікальні характеристики та спеціальну дію.
     * </p>
     */
    private static void createDroid() {
        System.out.println("Види дроїдів:");
        System.out.println("1 - Attack Droid, 2 - Medic Droid, 3 - Tank Droid");
        int type = sc.nextInt();
        sc.nextLine();
        System.out.print("Введіть ім’я: ");
        String name = sc.nextLine();

        Droid d = switch (type) {
            case 1 -> new AttackDroid(name);
            case 2 -> new MedicDroid(name);
            case 3 -> new TankDroid(name);
            default -> null;
        };
        if (d != null) {
            allDroids.add(d);
            System.out.println("Створено: " + d);
        } else {
            System.out.println("Невірний вибір типу дроїда!");
        }
    }

    /**
     * Виводить на екран усіх створених дроїдів із їхніми характеристиками.
     */
    private static void showDroids() {
        if (allDroids.isEmpty()) {
            System.out.println("Список дроїдів порожній!");
            return;
        }
        for (int i = 0; i < allDroids.size(); i++) {
            System.out.println((i + 1) + ": " + allDroids.get(i));
        }
    }

    /**
     * Пропонує гравцю вирішити, чи використовувати у поточному ході спеціальну здібність дроїда.
     *
     * @param current поточний дроїд, який атакує
     * @param opponent суперник, по якому буде здійснено атаку
     */
    private static void askAndUseAbility(Droid current, Droid opponent) {
        System.out.println(current.getName() + " атакує. Використати спеціальну здібність? (1 — так, 0 — ні):");
        int use = sc.nextInt();
        if (use == 1) {
            current.specialAction(current);
        }
        current.attack(opponent);
    }

    /**
     * Реалізує поєдинок «1 на 1» між двома дроїдами.
     * <p>Після завершення бою лог автоматично записується у файл.</p>
     */

    private static void fightOneOnOne() {
        if (allDroids.size() < 2) {
            System.out.println("Недостатньо дроїдів!");
            return;
        }

        System.out.println("Виберіть двох дроїдів:");
        showDroids();
        System.out.print("Введіть номер першого дроїда: ");
        int first = sc.nextInt() - 1;
        System.out.print("Введіть номер другого дроїда: ");
        int second = sc.nextInt() - 1;

        if (first < 0 || second < 0 || first >= allDroids.size() || second >= allDroids.size() || first == second) {
            System.out.println("Некоректний вибір!");
            return;
        }

        Droid d1 = allDroids.get(first);
        Droid d2 = allDroids.get(second);

        // створюємо лог бою
        StringBuilder log = new StringBuilder();
        log.append("Початок бою: ").append(d1.getName()).append(" проти ").append(d2.getName()).append("\n");

        while (d1.isAlive() && d2.isAlive()) {

            System.out.println(d1.getName() + " атакує. Використати спеціальну здібність? (1 — так, 0 — ні):");
            int use1 = sc.nextInt();
            if (use1 == 1) {
                d1.specialAction(d1);
                log.append(d1.getName()).append(" використав спеціальну здібність!\n");
            }
            attackWithLog(d1, d2, log);
            if (!d2.isAlive()) break;

            System.out.println(d2.getName() + " атакує. Використати спеціальну здібність? (1 — так, 0 — ні):");
            int use2 = sc.nextInt();
            if (use2 == 1) {
                d2.specialAction(d2);
                log.append(d2.getName()).append(" використав спеціальну здібність!\n");
            }
            attackWithLog(d2, d1, log);
        }

        String winner = d1.isAlive() ? d1.getName() : d2.getName();
        System.out.println(winner + " виграв бій!");
        log.append(winner).append(" виграв бій!\n");

        // збереження у файл
        FileManager.saveBattle(log.toString());
    }

    /**
     * Метод атакує суперника та записує результат у лог.
     */
    private static void attackWithLog(Droid attacker, Droid defender, StringBuilder log) {
        Random rand = new Random();
        if (rand.nextDouble() <= attacker.getAccuracy()) {
            defender.takeDamage(attacker.getDamage());
            System.out.println(attacker.getName() + " влучив у " + defender.getName() + " і наніс " + attacker.getDamage() + " шкоди!");
            log.append(attacker.getName()).append(" влучив у ").append(defender.getName())
                    .append(" і наніс ").append(attacker.getDamage()).append(" шкоди.\n");
        } else {
            System.out.println(attacker.getName() + " промахнувся!");
            log.append(attacker.getName()).append(" промахнувся!\n");
        }
    }

    /**
     * Реалізує командний бій між двома командами гравців.
     * <p>
     * Гравець самостійно обирає назви команд і які дроїди до них входять.
     * Після бою результат зберігається у файл.
     * </p>
     */
    private static void fightTeams() {
        if (allDroids.size() < 4) {
            System.out.println("Недостатньо дроїдів для командного бою!");
            return;
        }

        System.out.print("Введіть назву першої команди: ");
        String name1 = sc.nextLine();
        System.out.print("Введіть назву другої команди: ");
        String name2 = sc.nextLine();

        System.out.println("Виберіть номери дроїдів для команди \"" + name1 + "\" (через пробіл, наприклад '1 2'):");
        showDroids();
        String[] team1Input = sc.nextLine().split(" ");
        List<Droid> team1 = new ArrayList<>();
        for (String s : team1Input) {
            int idx = Integer.parseInt(s.trim()) - 1;
            if (idx >= 0 && idx < allDroids.size()) team1.add(allDroids.get(idx));
        }

        System.out.println("Виберіть номери дроїдів для команди \"" + name2 + "\" (через пробіл, наприклад '3 4'):");
        String[] team2Input = sc.nextLine().split(" ");
        List<Droid> team2 = new ArrayList<>();
        for (String s : team2Input) {
            int idx = Integer.parseInt(s.trim()) - 1;
            if (idx >= 0 && idx < allDroids.size()) team2.add(allDroids.get(idx));
        }

        team.Team t1 = new team.Team(name1, team1);
        team.Team t2 = new team.Team(name2, team2);

        TeamBattle.teamVsTeam(t1, t2);
        String log = TeamBattle.getTeamBattleLog();
        FileManager.saveBattle(log);
    }
}

