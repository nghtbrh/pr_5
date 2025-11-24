package university.university;

import java.util.ArrayList;
import java.util.List;

public class Schedule {
    protected List<Course> courses = new ArrayList<>();

    public void addCourse(Course c) {
        courses.add(c);
    }

    @Override
    public String toString() {
        return "Schedule{" + courses.size() + " курсів}";
    }
}
