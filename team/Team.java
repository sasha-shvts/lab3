package team;

import droids.Droid;
import java.util.List;

/**
 * Клас Team представляє команду дроїдів із певною назвою.
 * Використовується для організації командних боїв.
 */
public class Team {

    /** Назва команди */
    private String name;

    /** Список дроїдів у команді */
    private List<Droid> droids;

    /**
     * Створює команду з назвою та списком дроїдів.
     *
     * @param name назва команди
     * @param droids список дроїдів, які входять у команду
     */
    public Team(String name, List<Droid> droids) {
        this.name = name;
        this.droids = droids;
    }

    /** Повертає назву команди. */
    public String getName() {
        return name;
    }

    /** Повертає список дроїдів команди. */
    public List<Droid> getDroids() {
        return droids;
    }
}
