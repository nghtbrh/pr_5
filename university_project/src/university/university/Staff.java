package university.university;

public class Staff extends Person {
    protected String position;
    protected int id;

    public Staff(String fullName, String position, int id) {
        super(fullName);
        this.position = position;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Staff{" + fullName + ", посада: " + position + "}";
    }
}
