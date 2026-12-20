package module02.part1;

import common.ConsoleInput;
import java.io.PrintStream;
import java.util.Objects;

/**
 * Класс «Город» (задание 2).
 * Хранит название города, региона и страны, количество жителей,
 * почтовый индекс и телефонный код города.
 */
public class City {

    private String name;
    private String region;
    private String country;
    private long population;
    private String postalCode;
    private String phoneCode;

    public City() {
    }

    public City(String name, String region, String country, long population,
                String postalCode, String phoneCode) {
        setName(name);
        setRegion(region);
        setCountry(country);
        setPopulation(population);
        setPostalCode(postalCode);
        setPhoneCode(phoneCode);
    }

    // ---------- Ввод и вывод данных ----------

    /** Считывает все поля города с клавиатуры. */
    public void read(ConsoleInput in) {
        setName(in.readNonEmptyLine("Название города: "));
        setRegion(in.readNonEmptyLine("Название региона: "));
        setCountry(in.readNonEmptyLine("Название страны: "));
        while (true) {
            long value = in.readLong("Количество жителей: ");
            if (value >= 0) {
                setPopulation(value);
                break;
            }
            in.out().println("Ошибка: количество жителей не может быть отрицательным. Повторите ввод.");
        }
        setPostalCode(in.readNonEmptyLine("Почтовый индекс города: "));
        setPhoneCode(in.readNonEmptyLine("Телефонный код города: "));
    }

    /** Создаёт город, считав все поля с клавиатуры. */
    public static City readFromConsole(ConsoleInput in) {
        City city = new City();
        city.read(in);
        return city;
    }

    /** Выводит данные города в указанный поток. */
    public void print(PrintStream out) {
        Objects.requireNonNull(out, "out");
        out.println("Город:             " + name);
        out.println("Регион:            " + region);
        out.println("Страна:            " + country);
        out.println("Жителей:           " + population);
        out.println("Почтовый индекс:   " + postalCode);
        out.println("Телефонный код:    " + phoneCode);
    }

    // ---------- Доступ к полям через методы класса ----------

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = requireText(name, "Название города");
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = requireText(region, "Название региона");
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = requireText(country, "Название страны");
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

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = requireText(postalCode, "Почтовый индекс");
    }

    public String getPhoneCode() {
        return phoneCode;
    }

    public void setPhoneCode(String phoneCode) {
        this.phoneCode = requireText(phoneCode, "Телефонный код");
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
        if (!(other instanceof City)) {
            return false;
        }
        City that = (City) other;
        return population == that.population
                && Objects.equals(name, that.name)
                && Objects.equals(region, that.region)
                && Objects.equals(country, that.country)
                && Objects.equals(postalCode, that.postalCode)
                && Objects.equals(phoneCode, that.phoneCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, region, country, population, postalCode, phoneCode);
    }

    @Override
    public String toString() {
        return "City{name='" + name + "', region='" + region + "', country='" + country
                + "', population=" + population + ", postalCode='" + postalCode
                + "', phoneCode='" + phoneCode + "'}";
    }
}
