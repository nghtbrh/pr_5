package university.university;

public class ObjectFactory {

    public static University createUniversity(String name, String address) {
        System.out.println("[ObjectFactory] Створено університет: " + name);
        return new University(name, address);
    }

    public static Student createStudent(String fullName, int studentID, String faculty, String group) {
        System.out.println("[ObjectFactory] Створено студента: " + fullName);
        return new Student(fullName, studentID, faculty, group);
    }

    public static Teacher createTeacher(String fullName, String department, int experience) {
        System.out.println("[ObjectFactory] Створено викладача: " + fullName);
        return new Teacher(fullName, department, experience);
    }

    public static Staff createStaff(String fullName, String position, int id) {
        System.out.println("[ObjectFactory] Створено співробітника: " + fullName);
        return new Staff(fullName, position, id);
    }

    public static Administration createAdministration(String role, String fullName, int id, String email) {
        System.out.println("[ObjectFactory] Створено адміністратора: " + fullName);
        return new Administration(role, fullName, id, email);
    }

    public static Course createCourse(String name, int code, int hours, String examType, Teacher teacher) {
        System.out.println("[ObjectFactory] Створено курс: " + name);
        return new Course(name, code, hours, examType, teacher);
    }

    public static Dormitory createDormitory(int number, int rooms) {
        System.out.println("[ObjectFactory] Створено гуртожиток #" + number);
        return new Dormitory(number, rooms);
    }

    public static Library createLibrary(int totalBooks) {
        System.out.println("[ObjectFactory] Створено бібліотеку з книгами: " + totalBooks);
        return new Library(totalBooks);
    }

    public static Menu createMenu() {
        System.out.println("[ObjectFactory] Створено меню");
        return new Menu();
    }

    public static Portal createPortal(String username, String password, int accessLevel) {
        System.out.println("[ObjectFactory] Створено портал: " + username);
        return new Portal(username, password, accessLevel);
    }
}

