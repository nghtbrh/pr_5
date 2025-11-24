package university.university;

public class Course {
    protected String name;
    protected int code;
    protected int hours;
    protected String examType;
    protected Teacher teacher;

    public static void describeCourseClass() {
        System.out.println("Course.describeCourseClass() - базовий опис класу Course");
    }

    public Course(String name, int code, int hours, String examType, Teacher teacher) {
        this.name = name;
        this.code = code;
        this.hours = hours;
        this.examType = examType;
        this.teacher = teacher;
    }

    @Override
    public String toString() {
        return "Course{" + name + ", викладач: " + (teacher != null ? teacher.getFullName() : "none") + "}";
    }
}


