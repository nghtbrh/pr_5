package university.university;

import java.util.ArrayList;
import java.util.List;

public class Dormitory {
    protected int number;
    protected int rooms;
    protected List<Student> residents = new ArrayList<>();

    public Dormitory(int number, int rooms) {
        this.number = number;
        this.rooms = rooms;
    }

    public void addStudent(Student s) {
        residents.add(s);
    }

    @Override
    public String toString() {
        return "Dormitory{" + number + ", мешканців: " + residents.size() + "}";
    }
}
