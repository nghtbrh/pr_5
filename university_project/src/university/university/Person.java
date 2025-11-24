package university.university;

public class Person {
    protected String fullName;

    public static void describePersonClass() {
        System.out.println("Person.describePersonClass() - базовий клас Person");
    }

    public Person(String fullName) {
        this.fullName = fullName;
    }

    public void showInfo() {
        System.out.println("Інформація про особу: " + fullName);
    }

    public String getFullName() {
        return fullName;
    }
}

