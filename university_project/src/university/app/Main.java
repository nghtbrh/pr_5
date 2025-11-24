package university.app;

import university.university.*;

public class Main {
    public static void main(String[] args) {
        University uni = ObjectFactory.createUniversity("KZI", "Odessa");

        Student s1 = ObjectFactory.createStudent("Дмитро Жиляєв", 101, "ІТ", "КБ-31");
        Teacher t1 = ObjectFactory.createTeacher("Куляк Андрій Анатолійович", "Програмування", 12);
        Staff st1 = ObjectFactory.createStaff("Таня Владова)", "Президент світу", 301);
        Administration admin = ObjectFactory.createAdministration("admin", "чувак", 1, "chuvak@uni.ua");

        Course course = ObjectFactory.createCourse("JavaProgramming", 1001, 60, "Exam", t1);
        uni.addCourse(course);
        uni.addStudent(s1);
        uni.hireTeacher(t1);

        Dormitory dorm = ObjectFactory.createDormitory(1, 50);
        uni.setDormitory(dorm);
        dorm.addStudent(s1);

        Library lib = ObjectFactory.createLibrary(2000);
        uni.setLibrary(lib);

        Menu menu = ObjectFactory.createMenu();
        menu.addDish("суп", 45.0);
        menu.addDish("котлет", 50.0);
        uni.setMenu(menu);

        Portal portal = ObjectFactory.createPortal("dimas", "wow", 1);
        portal.login();

        DataStorage.saveUniversity(uni);
        DataStorage.saveStudent(s1);
        DataStorage.saveTeacher(t1);
        DataStorage.saveCourse(course);

        System.out.println(uni);
        System.out.println(s1);
        System.out.println(t1);
        System.out.println(lib);
        System.out.println(dorm);
        System.out.println(menu);
        System.out.println(portal);

        System.out.println("\n=== Демонстрація перевизначених методів ===");
        Person person = s1;
        person.showInfo();

        System.out.println("\n=== Демонстрація статичних методів ===");
        University.showTotalUniversities();
        Student.showTotalStudents();
        Teacher.showProfession();


        System.out.println("\n=== Збережені об'єкти у DataStorage ===");
        DataStorage.showAll();

        uni.internalReport();
    }
}
