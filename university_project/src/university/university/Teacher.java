package university.university;

public class Teacher extends Person {
    protected String department;
    protected int experience;

    public static void showProfession() {
        System.out.println("Teacher.showProfession() - професія: Викладач");
    }

    public Teacher(String fullName, String department, int experience) {
        super(fullName);
        this.department = department;
        this.experience = experience;
    }

    public void gradeStudent(Student s, int grade) {
        System.out.println(fullName + " поставив оцінку " + grade + " студенту " + s.getFullName());
    }

    @Override
    public void showInfo() {
        System.out.println("Викладач: " + fullName + " (" + department + ")");
    }

    @Override
    public String toString() {
        return "Teacher{" + fullName + ", кафедра: " + department + "}";
    }
}

