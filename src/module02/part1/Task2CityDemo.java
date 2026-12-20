package module02.part1;

import common.ConsoleInput;

/** Демонстрация задания 2: класс «Город». */
public final class Task2CityDemo {

    private Task2CityDemo() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        in.out().println("=== Задание 2. Класс «Город» ===");
        City city = City.readFromConsole(in);
        in.out().println();
        in.out().println("Введённые данные:");
        city.print(in.out());
        in.out().println();
        in.out().println("Обращение к отдельным полям через геттеры:");
        in.out().println("  getName()       = " + city.getName());
        in.out().println("  getRegion()     = " + city.getRegion());
        in.out().println("  getCountry()    = " + city.getCountry());
        in.out().println("  getPopulation() = " + city.getPopulation());
        in.out().println("  getPostalCode() = " + city.getPostalCode());
        in.out().println("  getPhoneCode()  = " + city.getPhoneCode());
    }
}
