package university.university;

public class Administration extends Person {
    protected String role;
    protected int id;
    protected String email;

    public static void describe() {
        System.out.println("Administration.describe() - адміністративний клас для управління документами");
    }

    public Administration(String role, String fullName, int id, String email) {
        super(fullName);
        this.role = role;
        this.id = id;
        this.email = email;
    }

    public void approveDocument(Document doc) {
        System.out.println(fullName + " затвердив документ: " + doc.getTitle());
    }

    @Override
    public String toString() {
        return "Administration{" + role + ", " + fullName + "}";
    }
}
