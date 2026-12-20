package module02.part1;

import common.ConsoleInput;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Класс «Страна» (задание 3).
 * Хранит название страны и континента, количество жителей, телефонный код,
 * название столицы и список названий городов страны.
 */
public class Country {

    private String name;
    private String continent;
    private long population;
    private String phoneCode;
    private String capital;
    private List<String> cities;

    public Country() {
        this.cities = new ArrayList<String>();
    }

    public Country(String name, String continent, long population,
                   String phoneCode, String capital, List<String> cities) {
        this();
        setName(name);
        setContinent(continent);
        setPopulation(population);
        setPhoneCode(phoneCode);
        setCapital(capital);
        setCities(cities);
    }

    // ---------- Ввод и вывод данных ----------

    /** Считывает все поля страны с клавиатуры. Города вводятся через запятую. */
    public void read(ConsoleInput in) {
        setName(in.readNonEmptyLine("Название страны: "));
        setContinent(in.readNonEmptyLine("Название континента: "));
        while (true) {
            long value = in.readLong("Количество жителей: ");
            if (value >= 0) {
                setPopulation(value);
                break;
            }
            in.out().println("Ошибка: количество жителей не может быть отрицательным. Повторите ввод.");
        }
        setPhoneCode(in.readNonEmptyLine("Телефонный код страны: "));
        setCapital(in.readNonEmptyLine("Название столицы: "));
        String line = in.readLine("Названия городов страны через запятую: ");
        setCities(parseCities(line));
    }

    /** Создаёт страну, считав все поля с клавиатуры. */
    public static Country readFromConsole(ConsoleInput in) {
        Country country = new Country();
        country.read(in);
        return country;
    }

    /** Разбирает строку «Москва, Казань, Самара» в список названий городов. */
    public static List<String> parseCities(String line) {
        List<String> result = new ArrayList<String>();
        if (line == null) {
            return result;
        }
        String[] parts = line.split(",");
        for (String part : parts) {
            String trimmed = part.trim();
            if (!trimmed.isEmpty()) {
                result.add(trimmed);
            }
        }
        return result;
    }

    /** Выводит данные страны в указанный поток. */
    public void print(PrintStream out) {
        Objects.requireNonNull(out, "out");
        out.println("Страна:          " + name);
        out.println("Континент:       " + continent);
        out.println("Жителей:         " + population);
        out.println("Телефонный код:  " + phoneCode);
        out.println("Столица:         " + capital);
        out.println("Города:          " + (cities.isEmpty() ? "нет данных" : String.join(", ", cities)));
    }

    // ---------- Доступ к полям через методы класса ----------

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = requireText(name, "Название страны");
    }

    public String getContinent() {
        return continent;
    }

    public void setContinent(String continent) {
        this.continent = requireText(continent, "Название континента");
    }

    public long getPopulation() {
        return population;
    }

    public void setPopulation(long population) {
        if (population < 0) {
            throw new IllegalArgumentException("Количество жителей не может быть отрицательным: " + population);
        }
        this.population = population;
    }

    public String getPhoneCode() {
        return phoneCode;
    }

    public void setPhoneCode(String phoneCode) {
        this.phoneCode = requireText(phoneCode, "Телефонный код страны");
    }

    public String getCapital() {
        return capital;
    }

    public void setCapital(String capital) {
        this.capital = requireText(capital, "Название столицы");
    }

    /** Возвращает список городов только для чтения. */
    public List<String> getCities() {
        return Collections.unmodifiableList(cities);
    }

    /** Заменяет список городов (сохраняется копия переданного списка). */
    public void setCities(List<String> cities) {
        Objects.requireNonNull(cities, "Список городов не может быть null");
        List<String> copy = new ArrayList<String>();
        for (String city : cities) {
            copy.add(requireText(city, "Название города"));
        }
        this.cities = copy;
    }

    /** Добавляет город в список. */
    public void addCity(String city) {
        this.cities.add(requireText(city, "Название города"));
    }

    /** Количество городов в списке. */
    public int getCityCount() {
        return cities.size();
    }

    // ---------- Служебные методы ----------

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Поле «" + fieldName + "» не может быть пустым");
        }
        return value.trim();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Country)) {
            return false;
        }
        Country that = (Country) other;
        return population == that.population
                && Objects.equals(name, that.name)
                && Objects.equals(continent, that.continent)
                && Objects.equals(phoneCode, that.phoneCode)
                && Objects.equals(capital, that.capital)
                && Objects.equals(cities, that.cities);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, continent, population, phoneCode, capital, cities);
    }

    @Override
    public String toString() {
        return "Country{name='" + name + "', continent='" + continent + "', population=" + population
                + ", phoneCode='" + phoneCode + "', capital='" + capital + "', cities=" + cities + "}";
    }
}
