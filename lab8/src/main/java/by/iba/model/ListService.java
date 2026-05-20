package by.iba.model;

import java.util.ArrayList;
import java.util.List;

public class ListService {
    // Список студентов группы
    private static List<Person> groupList = new ArrayList<>();

    // Факультет с группами
    private static Faculty faculty = new Faculty("Факультет информатики");

    static {
        // Начальные студенты
        groupList.add(new Person("Anna", "+375291234567", "anna@gmail.com"));
        groupList.add(new Person("Ivan", "+375331114534", "ivan@gmail.com"));
        groupList.add(new Person("Nikolai", "+375299873453", "nik@gmail.com"));

        // Начальная группа на факультете
        Group group1 = new Group("ИВТ-101");
        group1.addStudent(new Person("Anna", "+375291234567", "anna@gmail.com"));
        group1.addStudent(new Person("Ivan", "+375331114534", "ivan@gmail.com"));
        faculty.addGroup(group1);
    }

    // Студенты
    public static List<Person> retrieveList() {
        return groupList;
    }

    public static void addPerson(Person person) {
        groupList.add(new Person(person));
    }

    // Факультет и группы
    public static Faculty getFaculty() {
        return faculty;
    }

    public static void addGroupToFaculty(Group group) {
        faculty.addGroup(group);
    }

    // Лабораторные работы студенту
    public static void assignLabsToStudent(String studentName, List<String> labs) {
        for (Person p : groupList) {
            if (p.getName().equals(studentName)) {
                p.setLabs(labs);
                break;
            }
        }
    }

    // Доступные лабораторные
    public static List<String> getAvailableLabs() {
        List<String> labs = new ArrayList<>();
        labs.add("Лаб. 1 — Введение в Java");
        labs.add("Лаб. 2 — ООП");
        labs.add("Лаб. 3 — Коллекции");
        labs.add("Лаб. 4 — Исключения");
        labs.add("Лаб. 5 — Потоки ввода/вывода");
        labs.add("Лаб. 6 — Многопоточность");
        labs.add("Лаб. 7 — JDBC");
        labs.add("Лаб. 8 — Сервлеты");
        return labs;
    }
}