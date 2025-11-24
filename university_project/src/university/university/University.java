package university.university;

import java.util.ArrayList;
import java.util.List;

public class University {
    protected String name;
    protected String address;
    protected List<Student> students = new ArrayList<>();
    protected List<Teacher> teachers = new ArrayList<>();
    protected List<Course> courses = new ArrayList<>();
    protected Dormitory dormitory;
    protected Library library;
    protected Menu menu;

    private static int totalUniversities = 0;

    public University(String name, String address) {
        this.name = name;
        this.address = address;
        totalUniversities++;
    }

    public static void showTotalUniversities() {
        System.out.println("Загальна кількість університетів: " + totalUniversities);
    }

    public void addStudent(Student s) { students.add(s); }
    public void hireTeacher(Teacher t) { teachers.add(t); }
    public void addCourse(Course c) { courses.add(c); }

    public void setDormitory(Dormitory d) { dormitory = d; DataStorage.saveDormitory(d); }
    public void setLibrary(Library l) { library = l; DataStorage.saveLibrary(l); }
    public void setMenu(Menu m) { menu = m; DataStorage.saveMenu(m); }

    public void internalReport() { // package-private
        System.out.println("[Університетський звіт] Кількість студентів: " + students.size());
    }

    @Override
    public String toString() {
        return "University{" + name + ", " + address + "}";
    }
}

