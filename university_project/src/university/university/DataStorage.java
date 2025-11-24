package university.university;

import java.util.ArrayList;
import java.util.List;

public class DataStorage {
    public static List<University> universities = new ArrayList<>();
    public static List<Student> students = new ArrayList<>();
    public static List<Teacher> teachers = new ArrayList<>();
    public static List<Course> courses = new ArrayList<>();
    public static List<Dormitory> dormitories = new ArrayList<>();
    public static List<Library> libraries = new ArrayList<>();
    public static List<Menu> menus = new ArrayList<>();
    public static List<Portal> portals = new ArrayList<>();

    public static void saveUniversity(University u) {
        universities.add(u);
        System.out.println("[DataStorage] Збережено університет: " + u.name);
    }

    public static void saveStudent(Student s) {
        students.add(s);
        System.out.println("[DataStorage] Збережено студента: " + s.fullName);
    }

    public static void saveTeacher(Teacher t) {
        teachers.add(t);
        System.out.println("[DataStorage] Збережено викладача: " + t.fullName);
    }

    public static void saveCourse(Course c) {
        courses.add(c);
        System.out.println("[DataStorage] Збережено курс: " + c.name);
    }

    public static void saveDormitory(Dormitory d) {
        dormitories.add(d);
        System.out.println("[DataStorage] Збережено гуртожиток: " + d.number);
    }

    public static void saveLibrary(Library l) {
        libraries.add(l);
        System.out.println("[DataStorage] Збережено бібліотеку з " + l.totalBooks + " книгами");
    }

    public static void saveMenu(Menu m) {
        menus.add(m);
        System.out.println("[DataStorage] Збережено меню (" + m.dishes.size() + " страв)");
    }

    public static void savePortal(Portal p) {
        portals.add(p);
        System.out.println("[DataStorage] Збережено портал: " + p.username);
    }

    public static void showAll() {
        System.out.println("=== DataStorage summary ===");
        System.out.println("Universities: " + universities.size());
        System.out.println("Students: " + students.size());
        System.out.println("Teachers: " + teachers.size());
        System.out.println("Courses: " + courses.size());
        System.out.println("Dormitories: " + dormitories.size());
        System.out.println("Libraries: " + libraries.size());
        System.out.println("Menus: " + menus.size());
        System.out.println("Portals: " + portals.size());
    }
}

