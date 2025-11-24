package university.university;

public class Student extends Person {
    protected int studentID;
    protected String faculty;
    protected String group;

    private static int totalStudents = 0;

    public Student(String fullName, int studentID, String faculty, String group) {
        super(fullName);
        this.studentID = studentID;
        this.faculty = faculty;
        this.group = group;
        totalStudents++;
    }

    public static void showTotalStudents() {
        System.out.println("Загальна кількість студентів: " + totalStudents);
    }

    @Override
    public void showInfo() {
        System.out.println("Студент: " + fullName + " (" + faculty + ", група " + group + ")");
    }

    void updateGroup(String newGroup) { // package-private
        this.group = newGroup;
    }

    @Override
    public String toString() {
        return "Student{" + fullName + ", " + faculty + ", " + group + "}";
    }
}
