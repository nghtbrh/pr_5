package university.university;

public class Auditory {
    protected int number;
    protected int capacity;
    protected String equipment;

    public Auditory(int number, int capacity, String equipment) {
        this.number = number;
        this.capacity = capacity;
        this.equipment = equipment;
    }

    @Override
    public String toString() {
        return "Auditory{" + number + ", місць: " + capacity + "}";
    }
}

