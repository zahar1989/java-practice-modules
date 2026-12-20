package module02.part1;

import common.ConsoleInput;

/** Демонстрация задания 3: класс «Страна». */
public final class Task3CountryDemo {

    private Task3CountryDemo() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        in.out().println("=== Задание 3. Класс «Страна» ===");
        Country country = Country.readFromConsole(in);
        in.out().println();
        in.out().println("Введённые данные:");
        country.print(in.out());
        in.out().println();
        in.out().println("Обращение к отдельным полям через геттеры:");
        in.out().println("  getName()        = " + country.getName());
        in.out().println("  getContinent()   = " + country.getContinent());
        in.out().println("  getPopulation()  = " + country.getPopulation());
        in.out().println("  getPhoneCode()   = " + country.getPhoneCode());
        in.out().println("  getCapital()     = " + country.getCapital());
        in.out().println("  getCities()      = " + country.getCities());
        in.out().println("  getCityCount()   = " + country.getCityCount());
    }
}
