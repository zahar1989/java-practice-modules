package module02.part1;

import common.ConsoleInput;
import java.io.PrintStream;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Класс «Человек» (задание 1).
 * Хранит ФИО, дату рождения, контактный телефон, город, страну и домашний адрес.
 */
public class Person {

    private String fullName;
    private LocalDate birthDate;
    private String phone;
    private String city;
    private String country;
    private String homeAddress;

    public Person() {
    }

    public Person(String fullName, LocalDate birthDate, String phone,
                  String city, String country, String homeAddress) {
        setFullName(fullName);
        setBirthDate(birthDate);
        setPhone(phone);
        setCity(city);
        setCountry(country);
        setHomeAddress(homeAddress);
    }

    // ---------- Ввод и вывод данных ----------

    /** Считывает все поля человека с клавиатуры. */
    public void read(ConsoleInput in) {
        setFullName(in.readNonEmptyLine("ФИО: "));
        while (true) {
            LocalDate date = in.readDate("Дата рождения (дд.мм.гггг): ");
            if (!date.isAfter(LocalDate.now())) {
                setBirthDate(date);
                break;
            }
            in.out().println("Ошибка: дата рождения не может быть в будущем. Повторите ввод.");
        }
        setPhone(in.readNonEmptyLine("Контактный телефон: "));
        setCity(in.readNonEmptyLine("Город: "));
        setCountry(in.readNonEmptyLine("Страна: "));
        setHomeAddress(in.readNonEmptyLine("Домашний адрес: "));
    }

    /** Создаёт человека, считав все поля с клавиатуры. */
    public static Person readFromConsole(ConsoleInput in) {
        Person person = new Person();
        person.read(in);
        return person;
    }

    /** Выводит данные человека в указанный поток. */
    public void print(PrintStream out) {
        Objects.requireNonNull(out, "out");
        out.println("ФИО:            " + fullName);
        out.println("Дата рождения:  " + birthDate.format(ConsoleInput.DATE_FORMAT));
        out.println("Телефон:        " + phone);
        out.println("Город:          " + city);
        out.println("Страна:         " + country);
        out.println("Домашний адрес: " + homeAddress);
    }

    // ---------- Доступ к полям через методы класса ----------

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = requireText(fullName, "ФИО");
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        Objects.requireNonNull(birthDate, "Дата рождения не может быть null");
        if (birthDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Дата рождения не может быть в будущем: " + birthDate);
        }
        this.birthDate = birthDate;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = requireText(phone, "Контактный телефон");
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = requireText(city, "Город");
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = requireText(country, "Страна");
    }

    public String getHomeAddress() {
        return homeAddress;
    }

    public void setHomeAddress(String homeAddress) {
        this.homeAddress = requireText(homeAddress, "Домашний адрес");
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
        if (!(other instanceof Person)) {
            return false;
        }
        Person that = (Person) other;
        return Objects.equals(fullName, that.fullName)
                && Objects.equals(birthDate, that.birthDate)
                && Objects.equals(phone, that.phone)
                && Objects.equals(city, that.city)
                && Objects.equals(country, that.country)
                && Objects.equals(homeAddress, that.homeAddress);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, birthDate, phone, city, country, homeAddress);
    }

    @Override
    public String toString() {
        return "Person{fullName='" + fullName + "', birthDate=" + birthDate + ", phone='" + phone
                + "', city='" + city + "', country='" + country + "', homeAddress='" + homeAddress + "'}";
    }
}
