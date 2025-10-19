package droids;

import java.util.Random;

/**
 * Абстрактний базовий клас, що описує узагальнену модель бойового дроїда.
 * <p>
 * Кожен дроїд має такі характеристики:
 * <ul>
 *     <li>ім’я;</li>
 *     <li>рівень здоров’я (health);</li>
 *     <li>силу атаки (damage);</li>
 *     <li>запас енергії (energy);</li>
 *     <li>точність атаки (accuracy).</li>
 * </ul>
 * Цей клас є основою для всіх типів дроїдів, від яких вони наслідують базові методи та атрибути.
 * </p>
 */
public abstract class Droid {
    protected String name;
    protected int health;
    protected int damage;
    protected int energy;
    protected double accuracy;

    /**
     * Конструктор створює об’єкт дроїда з основними характеристиками.
     */
    public Droid(String name, int health, int damage, int energy, double accuracy) {
        this.name = name;
        this.health = health;
        this.damage = damage;
        this.energy = energy;
        this.accuracy = accuracy;
    }

    /**
     * Повертає базове значення сили атаки.
     *
     * @return значення damage
     */
    public int getDamage() {
        return damage;
    }

    /**
     * Перевіряє, чи живий дроїд (health > 0).
     *
     * @return true — якщо дроїд живий, false — якщо загинув
     */
    public boolean isAlive() {
        return health > 0;
    }

    /**
     * Зменшує здоров’я дроїда на певну кількість одиниць шкоди.
     * Якщо здоров’я падає нижче нуля — воно обнуляється.
     *
     * @param dmg кількість завданої шкоди
     */
    public void takeDamage(int dmg) {
        health -= dmg;
        if (health < 0) health = 0;
    }

    /**
     * Абстрактний метод спеціальної здібності дроїда.
     * Має бути реалізований у кожному підкласі.
     *
     * @param ally союзник, на якого може бути застосована дія (якщо застосовно)
     */
    public abstract void specialAction(Droid ally);

    /**
     * Атака іншого дроїда з урахуванням ймовірності влучання.
     * При успішному влучанні цілі завдається шкода, визначена полем damage.
     *
     * @param other дроїд, який приймає атаку
     */
    public void attack(Droid other) {
        Random rand = new Random();
        if (rand.nextDouble() <= accuracy) {
            other.takeDamage(damage);
            System.out.println(name + " влучив у " + other.name + " і наніс " + damage + " шкоди!");
        } else {
            System.out.println(name + " промахнувся!");
        }
    }

    /**
     * Повертає ім’я дроїда.
     *
     * @return ім’я дроїда
     */
    public String getName() {
        return name;
    }

    /**
     * Повертає поточний рівень здоров’я дроїда.
     *
     * @return значення health
     */
    public int getHealth() {
        return health;
    }

    /**
     * Повертає текстове представлення об’єкта дроїда (для виводу на екран).
     *
     * @return відформатований рядок із характеристиками дроїда
     */
    public String toString() {
        return name + " [Здоров’я: " + health + ", Урон: " + damage + ", Енергія: " + energy + "]";
    }

    /**
     * Повертає точність атаки дроїда.
     *
     * @return значення accuracy
     */
    public double getAccuracy() {
        return accuracy;
    }
}
