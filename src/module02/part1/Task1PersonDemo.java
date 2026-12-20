package module02.part1;

import common.ConsoleInput;

/** Демонстрация задания 1: класс «Человек». */
public final class Task1PersonDemo {

    private Task1PersonDemo() {
    }

    public static void main(String[] args) {
        run(ConsoleInput.forSystem());
    }

    public static void run(ConsoleInput in) {
        in.out().println("=== Задание 1. Класс «Человек» ===");
        Person person = Person.readFromConsole(in);
        in.out().println();
        in.out().println("Введённые данные:");
        person.print(in.out());
        in.out().println();
        in.out().println("Обращение к отдельным полям через геттеры:");
        in.out().println("  getFullName() = " + person.getFullName());
        in.out().println("  getBirthDate() = " + person.getBirthDate().format(ConsoleInput.DATE_FORMAT));
        in.out().println("  getPhone()    = " + person.getPhone());
        in.out().println("  getCity()     = " + person.getCity());
        in.out().println("  getCountry()  = " + person.getCountry());
        in.out().println("  getHomeAddress() = " + person.getHomeAddress());
    }
}
